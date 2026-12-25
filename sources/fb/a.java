package fb;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {
    public static void a(double d10, double d11, double d12, double d13) {
        if (!Double.isNaN(d10) && !Double.isNaN(d12)) {
            if (!Double.isNaN(d11) && !Double.isNaN(d13)) {
                if (!Double.isInfinite(d11) && !Double.isInfinite(d13)) {
                    if (d10 <= 90.0d && d10 >= -90.0d && d12 <= 90.0d && d12 >= -90.0d) {
                        if (d10 >= d12) {
                            if (d11 >= d13) {
                                return;
                            } else {
                                throw new IllegalArgumentException("lonEast cannot be less than lonWest");
                            }
                        }
                        throw new IllegalArgumentException("latNorth cannot be less than latSouth");
                    }
                    throw new IllegalArgumentException("latitude must be between -90 and 90");
                }
                throw new IllegalArgumentException("longitude must not be infinite");
            }
            throw new IllegalArgumentException("longitude must not be NaN");
        }
        throw new IllegalArgumentException("latitude must not be NaN");
    }

    public static double b(int i10, int i11) {
        double pow = 3.141592653589793d - ((i11 * 6.283185307179586d) / Math.pow(2.0d, i10));
        return Math.toDegrees(Math.atan((Math.exp(pow) - Math.exp(-pow)) * 0.5d));
    }
}
