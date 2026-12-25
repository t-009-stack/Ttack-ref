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
class ListofListofListOfPointCoordinatesTypeAdapter extends BaseCoordinatesTypeAdapter<List<List<List<Point>>>> {
    @Override // r6.u
    public List<List<List<Point>>> read(b bVar) throws IOException {
        if (bVar.O() != 9) {
            if (bVar.O() == 1) {
                bVar.c();
                ArrayList arrayList = new ArrayList();
                while (bVar.O() == 1) {
                    bVar.c();
                    ArrayList arrayList2 = new ArrayList();
                    while (bVar.O() == 1) {
                        bVar.c();
                        ArrayList arrayList3 = new ArrayList();
                        while (bVar.O() == 1) {
                            arrayList3.add(readPoint(bVar));
                        }
                        bVar.l();
                        arrayList2.add(arrayList3);
                    }
                    bVar.l();
                    arrayList.add(arrayList2);
                }
                bVar.l();
                return arrayList;
            }
            throw new GeoJsonException("coordinates should be array of array of array of double");
        }
        throw null;
    }

    @Override // r6.u
    public void write(c cVar, List<List<List<Point>>> list) throws IOException {
        if (list == null) {
            cVar.p();
            return;
        }
        cVar.e();
        for (List<List<Point>> list2 : list) {
            cVar.e();
            for (List<Point> list3 : list2) {
                cVar.e();
                Iterator<Point> it = list3.iterator();
                while (it.hasNext()) {
                    writePoint(cVar, it.next());
                }
                cVar.l();
            }
            cVar.l();
        }
        cVar.l();
    }
}
