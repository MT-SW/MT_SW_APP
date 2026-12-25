/*
 * Copyright (c) 2026 Meshtastic LLC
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
package org.meshtastic.feature.node.component

import org.meshtastic.feature.node.model.ScreenGlb

/**
 * Page script for the `model-viewer` element (iPhone, iPad and browser): `mtswScreen(viewer, width, height, base64)`
 * draws a frame of R, G, B, A bytes on the [ScreenGlb] quad of the viewer's model. It keeps the last frame and draws it
 * again when a model loads. The canvas is filled bottom row first, because the library flips a canvas texture.
 */
internal val MODEL_VIEWER_SCREEN_SCRIPT =
    """
    window.mtswScreen = function (viewer, width, height, data) {
      viewer.mtswFrame = { width: width, height: height, data: data };
      const draw = function () {
        const frame = viewer.mtswFrame;
        if (!viewer.loaded || !viewer.model) return;
        const material = viewer.model.materials.find(function (m) { return m.name === '${ScreenGlb.MATERIAL}'; });
        if (!material) return;
        const fresh = viewer.mtswModel !== viewer.model;
        const texture = fresh ? viewer.createCanvasTexture() : viewer.mtswTexture;
        const canvas = texture.source.element;
        if (canvas.width !== frame.width || canvas.height !== frame.height) {
          canvas.width = frame.width;
          canvas.height = frame.height;
        }
        const bytes = atob(frame.data);
        const context = canvas.getContext('2d');
        const image = context.createImageData(frame.width, frame.height);
        const row = frame.width * 4;
        for (let y = 0; y < frame.height; y++) {
          const from = (frame.height - 1 - y) * row;
          for (let x = 0; x < row; x++) image.data[y * row + x] = bytes.charCodeAt(from + x);
        }
        context.putImageData(image, 0, 0);
        if (fresh) {
          material.pbrMetallicRoughness.baseColorTexture.setTexture(texture);
          viewer.mtswTexture = texture;
          viewer.mtswModel = viewer.model;
        }
        texture.source.update();
      };
      if (!viewer.mtswHooked) {
        viewer.mtswHooked = true;
        viewer.addEventListener('load', draw);
      }
      draw();
    };
    """
        .trimIndent()
