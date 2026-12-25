package g0;

import android.graphics.RectF;
import android.util.Rational;
import java.util.Comparator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements Comparator {
    public final RectF P;
    public final Rational Q;

    public a(Rational rational, Rational rational2) {
        this.Q = rational2 == null ? new Rational(4, 3) : rational2;
        this.P = b(rational);
    }

    public static float a(RectF rectF, RectF rectF2) {
        float width;
        float height;
        if (rectF.width() < rectF2.width()) {
            width = rectF.width();
        } else {
            width = rectF2.width();
        }
        if (rectF.height() < rectF2.height()) {
            height = rectF.height();
        } else {
            height = rectF2.height();
        }
        return width * height;
    }

    public final RectF b(Rational rational) {
        float floatValue = rational.floatValue();
        Rational rational2 = this.Q;
        if (floatValue == rational2.floatValue()) {
            return new RectF(0.0f, 0.0f, rational2.getNumerator(), rational2.getDenominator());
        }
        if (rational.floatValue() > rational2.floatValue()) {
            return new RectF(0.0f, 0.0f, rational2.getNumerator(), (rational.getDenominator() * rational2.getNumerator()) / rational.getNumerator());
        }
        return new RectF(0.0f, 0.0f, (rational.getNumerator() * rational2.getDenominator()) / rational.getDenominator(), rational2.getDenominator());
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        boolean z3;
        Rational rational = (Rational) obj;
        Rational rational2 = (Rational) obj2;
        boolean z10 = false;
        if (rational.equals(rational2)) {
            return 0;
        }
        RectF b10 = b(rational);
        RectF b11 = b(rational2);
        float width = b10.width();
        RectF rectF = this.P;
        if (width >= rectF.width() && b10.height() >= rectF.height()) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (b11.width() >= rectF.width() && b11.height() >= rectF.height()) {
            z10 = true;
        }
        if (z3 && z10) {
            return (int) Math.signum((b10.height() * b10.width()) - (b11.height() * b11.width()));
        }
        if (z3) {
            return -1;
        }
        if (z10) {
            return 1;
        }
        return -((int) Math.signum(a(b10, rectF) - a(b11, rectF)));
    }
}
