package org.maplibre.geojson.utils;

import java.util.ArrayList;
import java.util.List;
import org.maplibre.geojson.Point;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class PolylineUtils {
    private static final boolean SIMPLIFY_DEFAULT_HIGHEST_QUALITY = false;
    private static final double SIMPLIFY_DEFAULT_TOLERANCE = 1.0d;

    private PolylineUtils() {
    }

    public static List<Point> decode(String str, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int length = str.length();
        double pow = Math.pow(10.0d, i10);
        ArrayList arrayList = new ArrayList();
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (i15 < length) {
            int i18 = 1;
            int i19 = 0;
            int i20 = 1;
            while (true) {
                i11 = i15 + 1;
                int charAt = str.charAt(i15) - '@';
                i20 += charAt << i19;
                i19 += 5;
                if (charAt < 31) {
                    break;
                }
                i15 = i11;
            }
            if ((i20 & 1) != 0) {
                i12 = ~(i20 >> 1);
            } else {
                i12 = i20 >> 1;
            }
            int i21 = i12 + i16;
            int i22 = 0;
            while (true) {
                i13 = i11 + 1;
                int charAt2 = str.charAt(i11) - '@';
                i18 += charAt2 << i22;
                i22 += 5;
                if (charAt2 < 31) {
                    break;
                }
                i11 = i13;
            }
            if ((i18 & 1) != 0) {
                i14 = ~(i18 >> 1);
            } else {
                i14 = i18 >> 1;
            }
            i17 += i14;
            arrayList.add(Point.fromLngLat(i17 / pow, i21 / pow));
            i16 = i21;
            i15 = i13;
        }
        return arrayList;
    }

    public static String encode(List<Point> list, int i10) {
        StringBuilder sb2 = new StringBuilder();
        double pow = Math.pow(10.0d, i10);
        long j7 = 0;
        long j9 = 0;
        for (Point point : list) {
            long round = Math.round(point.latitude() * pow);
            long round2 = Math.round(point.longitude() * pow);
            encode(round - j7, sb2);
            encode(round2 - j9, sb2);
            j7 = round;
            j9 = round2;
        }
        return sb2.toString();
    }

    private static double getSqDist(Point point, Point point2) {
        double longitude = point.longitude() - point2.longitude();
        double latitude = point.latitude() - point2.latitude();
        return (latitude * latitude) + (longitude * longitude);
    }

    private static double getSqSegDist(Point point, Point point2, Point point3) {
        double longitude = point2.longitude();
        double latitude = point2.latitude();
        double longitude2 = point3.longitude() - longitude;
        double latitude2 = point3.latitude() - latitude;
        if (longitude2 != 0.0d || latitude2 != 0.0d) {
            double latitude3 = (((point.latitude() - latitude) * latitude2) + ((point.longitude() - longitude) * longitude2)) / ((latitude2 * latitude2) + (longitude2 * longitude2));
            if (latitude3 > SIMPLIFY_DEFAULT_TOLERANCE) {
                longitude = point3.longitude();
                latitude = point3.latitude();
            } else if (latitude3 > 0.0d) {
                longitude += longitude2 * latitude3;
                latitude += latitude2 * latitude3;
            }
        }
        double longitude3 = point.longitude() - longitude;
        double latitude4 = point.latitude() - latitude;
        return (latitude4 * latitude4) + (longitude3 * longitude3);
    }

    public static List<Point> simplify(List<Point> list) {
        return simplify(list, SIMPLIFY_DEFAULT_TOLERANCE, false);
    }

    private static List<Point> simplifyDouglasPeucker(List<Point> list, double d10) {
        int size = list.size() - 1;
        ArrayList arrayList = new ArrayList();
        arrayList.add(list.get(0));
        arrayList.addAll(simplifyDpStep(list, 0, size, d10, arrayList));
        arrayList.add(list.get(size));
        return arrayList;
    }

    private static List<Point> simplifyDpStep(List<Point> list, int i10, int i11, double d10, List<Point> list2) {
        int i12;
        ArrayList arrayList = new ArrayList();
        int i13 = 0;
        double d11 = d10;
        for (int i14 = i10 + 1; i14 < i11; i14++) {
            double sqSegDist = getSqSegDist(list.get(i14), list.get(i10), list.get(i11));
            if (sqSegDist > d11) {
                i13 = i14;
                d11 = sqSegDist;
            }
        }
        if (d11 > d10) {
            if (i13 - i10 > 1) {
                List<Point> simplifyDpStep = simplifyDpStep(list, i10, i13, d10, list2);
                i12 = i13;
                arrayList.addAll(simplifyDpStep);
            } else {
                i12 = i13;
            }
            arrayList.add(list.get(i12));
            if (i11 - i12 > 1) {
                arrayList.addAll(simplifyDpStep(list, i12, i11, d10, list2));
            }
        }
        return arrayList;
    }

    private static List<Point> simplifyRadialDist(List<Point> list, double d10) {
        Point point = list.get(0);
        ArrayList arrayList = new ArrayList();
        arrayList.add(point);
        int size = list.size();
        Point point2 = null;
        for (int i10 = 1; i10 < size; i10++) {
            point2 = list.get(i10);
            if (getSqDist(point2, point) > d10) {
                arrayList.add(point2);
                point = point2;
            }
        }
        if (!point.equals(point2)) {
            arrayList.add(point2);
        }
        return arrayList;
    }

    public static List<Point> simplify(List<Point> list, double d10) {
        return simplify(list, d10, false);
    }

    public static List<Point> simplify(List<Point> list, boolean z3) {
        return simplify(list, SIMPLIFY_DEFAULT_TOLERANCE, z3);
    }

    public static List<Point> simplify(List<Point> list, double d10, boolean z3) {
        if (list.size() <= 2) {
            return list;
        }
        double d11 = d10 * d10;
        if (!z3) {
            list = simplifyRadialDist(list, d11);
        }
        return simplifyDouglasPeucker(list, d11);
    }

    private static void encode(long j7, StringBuilder sb2) {
        long j9 = j7 << 1;
        if (j7 < 0) {
            j9 = ~j9;
        }
        while (j9 >= 32) {
            sb2.append(Character.toChars((int) ((32 | (31 & j9)) + 63)));
            j9 >>= 5;
        }
        sb2.append(Character.toChars((int) (j9 + 63)));
    }
}
