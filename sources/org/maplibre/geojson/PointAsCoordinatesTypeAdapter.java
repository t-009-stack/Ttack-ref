package org.maplibre.geojson;

import h.a;
import java.io.IOException;
import z6.b;
import z6.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class PointAsCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter<Point> {
    @Override // r6.u
    public Point read(b bVar) throws IOException {
        return readPoint(bVar);
    }

    @Override // r6.u
    public void write(c cVar, Point point) throws IOException {
        writePoint(cVar, point);
    }
}
