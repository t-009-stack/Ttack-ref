package org.maplibre.geojson;

import h.a;
import java.io.IOException;
import java.util.List;
import z6.b;
import z6.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ListOfDoublesCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter<List<Double>> {
    @Override // r6.u
    public List<Double> read(b bVar) throws IOException {
        return readPointList(bVar);
    }

    @Override // r6.u
    public void write(c cVar, List<Double> list) throws IOException {
        writePointList(cVar, list);
    }
}
