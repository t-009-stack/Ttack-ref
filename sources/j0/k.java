package j0;

import android.util.Rational;
import android.util.Size;
import f0.a0;
import f0.e1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f4925a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4926b;

    /* renamed from: c, reason: collision with root package name */
    public final Rational f4927c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f4928d;

    public k(a0 a0Var, Rational rational) {
        this.f4925a = a0Var.e();
        this.f4926b = a0Var.f();
        this.f4927c = rational;
        boolean z3 = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z3 = false;
        }
        this.f4928d = z3;
    }

    public final Size a(e1 e1Var) {
        int l10 = e1Var.l();
        Size size = (Size) e1Var.i(e1.f3157n, null);
        if (size != null) {
            int J = f2.f.J(l10);
            boolean z3 = true;
            if (1 != this.f4926b) {
                z3 = false;
            }
            int t3 = f2.f.t(J, this.f4925a, z3);
            if (t3 == 90 || t3 == 270) {
                return new Size(size.getHeight(), size.getWidth());
            }
        }
        return size;
    }
}
