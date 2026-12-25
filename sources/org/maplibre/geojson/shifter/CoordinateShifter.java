package org.maplibre.geojson.shifter;

import java.util.List;
import org.maplibre.geojson.Point;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public interface CoordinateShifter {
    List<Double> shiftLonLat(double d10, double d11);

    List<Double> shiftLonLatAlt(double d10, double d11, double d12);

    List<Double> unshiftPoint(List<Double> list);

    List<Double> unshiftPoint(Point point);
}
