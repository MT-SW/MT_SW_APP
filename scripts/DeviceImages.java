// MT_SW: przygotowuje dla aplikacji nasze obrazki urządzeń z grafika-urzadzen/ (źródło prawdy).
//
//     java scripts/DeviceImages.java      (z głównego folderu repozytorium)
//
// Napisy (<text>) są zamieniane na kształty: czytniki SVG na komputerze, iPhone i w przeglądarce nie mają czcionek
// i pomijają tekst, a na Androidzie podstawiają inną. Kształty liter: Roboto (Apache-2.0, z screenshot-tests),
// ściśnięte lub rozciągnięte do szerokości napisu w Arialu, żeby układ był jak w pliku. Powstaje też spis nazw w
// core/ui (DeviceImageNames.kt).

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Shape;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

public class DeviceImages {
    private static final Path SOURCE = Path.of("grafika-urzadzen");
    private static final Path TARGET = Path.of("core/resources/composeResources/files/devices");
    private static final Path NAMES =
        Path.of("core/ui/src/org/meshtastic/core/ui/component/DeviceImageNames.kt");
    private static final float EM = 1000f;
    private static final FontRenderContext CONTEXT = new FontRenderContext(null, true, true);

    private static Font bold;
    private static Font regular;

    record Run(String text, String fill) {}

    public static void main(String[] args) throws Exception {
        bold = font("screenshot-tests/testResources/fonts/Roboto-Bold.ttf");
        regular = font("screenshot-tests/testResources/fonts/Roboto-Regular.ttf");
        Files.createDirectories(TARGET);
        File[] old = TARGET.toFile().listFiles((dir, name) -> name.endsWith(".svg"));
        for (File file : old) Files.delete(file.toPath());

        File[] sources = SOURCE.toFile().listFiles((dir, name) -> name.endsWith(".svg"));
        Arrays.sort(sources);
        List<String> names = new ArrayList<>();
        for (File source : sources) {
            Document document = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(source);
            NodeList texts = document.getElementsByTagName("text");
            while (texts.getLength() > 0) outline(document, (Element) texts.item(0));
            var transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "yes");
            StringWriter out = new StringWriter();
            transformer.transform(new DOMSource(document), new StreamResult(out));
            Files.writeString(TARGET.resolve(source.getName()), out.toString() + "\n", StandardCharsets.UTF_8);
            names.add(source.getName().replace(".svg", ""));
        }
        Files.copy(SOURCE.resolve("LICENSE-M5Stack.txt"), TARGET.resolve("LICENSE-M5Stack.txt"),
            java.nio.file.StandardCopyOption.REPLACE_EXISTING);
        writeNames(names);
        System.out.println("Obrazki: " + names.size());
    }

    private static Font font(String path) throws IOException, FontFormatException {
        return Font.createFont(Font.TRUETYPE_FONT, new File(path)).deriveFont(EM);
    }

    private static void outline(Document document, Element text) {
        List<Run> runs = new ArrayList<>();
        NodeList children = text.getChildNodes();
        for (int i = 0; i < children.getLength(); i++) {
            Node child = children.item(i);
            String fill = child instanceof Element span ? span.getAttribute("fill") : "";
            runs.add(new Run(child.getTextContent(), fill));
        }
        boolean isBold = !text.getAttribute("font-weight").equals("normal");
        Font main = isBold ? bold : regular;
        Font measure = new Font("Arial", isBold ? Font.BOLD : Font.PLAIN, 1).deriveFont(EM);
        double scale = Double.parseDouble(text.getAttribute("font-size")) / EM;

        double total = 0;
        for (Run run : runs) total += width(measure, main, run.text());
        double x = Double.parseDouble(text.getAttribute("x"));
        double y = Double.parseDouble(text.getAttribute("y"));
        String anchor = text.getAttribute("text-anchor");
        if (anchor.equals("middle")) x -= total * scale / 2;
        if (anchor.equals("end")) x -= total * scale;
        int decimals = Math.max(1, (int) Math.ceil(-Math.log10(scale * EM / 200)));

        Element group = document.createElement("g");
        for (String name : new String[] {"transform", "fill", "stroke", "stroke-width", "opacity", "fill-opacity"}) {
            if (text.hasAttribute(name)) group.setAttribute(name, text.getAttribute(name));
        }
        for (Run run : runs) {
            double advance = width(measure, main, run.text());
            double natural = width(main, main, run.text());
            if (natural == 0) continue;
            StringBuilder data = new StringBuilder();
            double pen = 0;
            for (int[] part : parts(main, run.text())) {
                String piece = run.text().substring(part[0], part[1]);
                Font used = part[2] == 1 ? main : fallback(isBold);
                var glyphs = used.createGlyphVector(CONTEXT, piece);
                AffineTransform place = new AffineTransform();
                place.translate(x, y);
                place.scale(scale * advance / natural, scale);
                place.translate(pen, 0);
                append(data, place.createTransformedShape(glyphs.getOutline()), decimals);
                pen += used.getStringBounds(piece, CONTEXT).getWidth();
            }
            x += advance * scale;
            if (data.length() == 0) continue;
            Element path = document.createElement("path");
            path.setAttribute("d", data.toString());
            if (!run.fill().isEmpty()) path.setAttribute("fill", run.fill());
            group.appendChild(path);
        }
        text.getParentNode().replaceChild(group, text);
    }

    private static Font fallback(boolean isBold) {
        return new Font(Font.DIALOG, isBold ? Font.BOLD : Font.PLAIN, 1).deriveFont(EM);
    }

    /** Pieces of the text as {start, end, 1 when the main font has the signs}. */
    private static List<int[]> parts(Font main, String text) {
        List<int[]> parts = new ArrayList<>();
        int i = 0;
        while (i < text.length()) {
            int code = text.codePointAt(i);
            int has = main.canDisplay(code) ? 1 : 0;
            int next = i + Character.charCount(code);
            if (!parts.isEmpty() && parts.get(parts.size() - 1)[2] == has) {
                parts.get(parts.size() - 1)[1] = next;
            } else {
                parts.add(new int[] {i, next, has});
            }
            i = next;
        }
        return parts;
    }

    private static double width(Font wanted, Font main, String text) {
        double width = 0;
        for (int[] part : parts(main, text)) {
            Font used = part[2] == 1 ? wanted : fallback(main == bold);
            width += used.getStringBounds(text.substring(part[0], part[1]), CONTEXT).getWidth();
        }
        return width;
    }

    private static void append(StringBuilder data, Shape shape, int decimals) {
        double[] c = new double[6];
        for (PathIterator it = shape.getPathIterator(null); !it.isDone(); it.next()) {
            int type = it.currentSegment(c);
            int count = switch (type) {
                case PathIterator.SEG_MOVETO, PathIterator.SEG_LINETO -> 2;
                case PathIterator.SEG_QUADTO -> 4;
                case PathIterator.SEG_CUBICTO -> 6;
                default -> 0;
            };
            data.append("MLQCZ".charAt(type));
            for (int i = 0; i < count; i++) {
                if (i > 0) data.append(' ');
                data.append(
                    BigDecimal.valueOf(c[i]).setScale(decimals, RoundingMode.HALF_UP).stripTrailingZeros()
                        .toPlainString());
            }
        }
    }

    private static void writeNames(List<String> names) throws IOException {
        String header = """
            /*
             * Copyright (c) 2026 MT_SW
             *
             * This program is free software: you can redistribute it and/or modify
             * it under the terms of the GNU General Public License as published by
             * the Free Software Foundation, either version 3 of the License, or
             * (at your option) any later version.
             *
             * This program is distributed in the hope that it will be useful,
             * but WITHOUT ANY WARRANTY; without even the implied warranty of
             * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
             * GNU General Public License for more details.
             *
             * You should have received a copy of the GNU General Public License
             * along with this program.  If not, see <https://www.gnu.org/licenses/>.
             */
            """.stripTrailing();
        StringBuilder out = new StringBuilder(header);
        out.append("\npackage org.meshtastic.core.ui.component\n\n");
        out.append("// Plik tworzy `java scripts/DeviceImages.java`; nie zmieniaj ręcznie.\n\n");
        out.append("/** MT_SW: names of our device pictures bundled in `files/devices/`, without `.svg`. */\n");
        out.append("internal val DEVICE_IMAGE_NAMES: Set<String> =\n    setOf(\n");
        for (String name : names) out.append("        \"").append(name).append("\",\n");
        out.append("    )\n");
        Files.writeString(NAMES, out.toString(), StandardCharsets.UTF_8);
    }
}
