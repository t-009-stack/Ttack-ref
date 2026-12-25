package org.maplibre.geojson.utils;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class GeoJsonUtils {
    private static long MAX_DOUBLE_TO_ROUND = (long) (9.223372036854776E18d / 1.0E7d);
    private static double ROUND_PRECISION = 1.0E7d;

    public static double trim(double d10) {
        if (d10 <= MAX_DOUBLE_TO_ROUND && d10 >= (-r0)) {
            return Math.round(d10 * ROUND_PRECISION) / ROUND_PRECISION;
        }
        return d10;
    }
}
