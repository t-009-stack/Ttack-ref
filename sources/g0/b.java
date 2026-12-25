package g0;

import android.util.Rational;
import android.util.Size;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Rational f3745a = new Rational(4, 3);

    /* renamed from: b, reason: collision with root package name */
    public static final Rational f3746b = new Rational(3, 4);

    /* renamed from: c, reason: collision with root package name */
    public static final Rational f3747c = new Rational(16, 9);

    /* renamed from: d, reason: collision with root package name */
    public static final Rational f3748d = new Rational(9, 16);

    public static boolean a(Rational rational, Size size) {
        Size size2 = m0.a.f6458b;
        if (rational != null) {
            if (!rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
                if (size.getHeight() * size.getWidth() >= m0.a.a(size2)) {
                    int width = size.getWidth();
                    int height = size.getHeight();
                    Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
                    int i10 = width % 16;
                    if (i10 == 0 && height % 16 == 0) {
                        if (b(Math.max(0, height - 16), width, rational) || b(Math.max(0, width - 16), height, rational2)) {
                            return true;
                        }
                    } else {
                        if (i10 == 0) {
                            return b(height, width, rational);
                        }
                        if (height % 16 == 0) {
                            return b(width, height, rational2);
                        }
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static boolean b(int i10, int i11, Rational rational) {
        boolean z3;
        if (i11 % 16 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.e(z3);
        double numerator = (rational.getNumerator() * i10) / rational.getDenominator();
        if (numerator > Math.max(0, i11 - 16) && numerator < i11 + 16) {
            return true;
        }
        return false;
    }
}
