package org.maplibre.geojson;

import h.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.maplibre.geojson.exception.GeoJsonException;
import z6.b;
import z6.c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
class ListOfPointCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter<List<Point>> {
    @Override // r6.u
    public List<Point> read(b bVar) throws IOException {
        if (bVar.O() != 9) {
            if (bVar.O() == 1) {
                ArrayList arrayList = new ArrayList();
                bVar.c();
                while (bVar.O() == 1) {
                    arrayList.add(readPoint(bVar));
                }
                bVar.l();
                return arrayList;
            }
            throw new GeoJsonException("coordinates should be non-null array of array of double");
        }
        throw null;
    }

    @Override // r6.u
    public void write(c cVar, List<Point> list) throws IOException {
        if (list == null) {
            cVar.p();
            return;
        }
        cVar.e();
        Iterator<Point> it = list.iterator();
        while (it.hasNext()) {
            writePoint(cVar, it.next());
        }
        cVar.l();
    }
}
