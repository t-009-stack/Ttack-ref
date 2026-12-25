package org.maplibre.geojson;

import h.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.maplibre.geojson.exception.GeoJsonException;
import org.maplibre.geojson.shifter.CoordinateShifterManager;
import org.maplibre.geojson.utils.GeoJsonUtils;
import r6.u;
import z6.b;
import z6.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class BaseCoordinatesTypeAdapter<T> extends u {
    public Point readPoint(b bVar) throws IOException {
        List<Double> readPointList = readPointList(bVar);
        if (readPointList != null && readPointList.size() > 1) {
            return new Point("Point", null, readPointList);
        }
        throw new GeoJsonException(" Point coordinates should be non-null double array");
    }

    public List<Double> readPointList(b bVar) throws IOException {
        if (bVar.O() != 9) {
            ArrayList arrayList = new ArrayList();
            bVar.c();
            while (bVar.v()) {
                arrayList.add(Double.valueOf(bVar.C()));
            }
            bVar.l();
            if (arrayList.size() > 2) {
                return CoordinateShifterManager.getCoordinateShifter().shiftLonLatAlt(((Double) arrayList.get(0)).doubleValue(), ((Double) arrayList.get(1)).doubleValue(), ((Double) arrayList.get(2)).doubleValue());
            }
            return CoordinateShifterManager.getCoordinateShifter().shiftLonLat(((Double) arrayList.get(0)).doubleValue(), ((Double) arrayList.get(1)).doubleValue());
        }
        throw null;
    }

    public void writePoint(c cVar, Point point) throws IOException {
        if (point == null) {
            return;
        }
        writePointList(cVar, point.coordinates());
    }

    public void writePointList(c cVar, List<Double> list) throws IOException {
        if (list == null) {
            return;
        }
        cVar.e();
        List<Double> unshiftPoint = CoordinateShifterManager.getCoordinateShifter().unshiftPoint(list);
        cVar.y(GeoJsonUtils.trim(unshiftPoint.get(0).doubleValue()));
        cVar.y(GeoJsonUtils.trim(unshiftPoint.get(1).doubleValue()));
        if (list.size() > 2) {
            cVar.C(unshiftPoint.get(2));
        }
        cVar.l();
    }
}
