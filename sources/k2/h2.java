package k2;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h2 implements x2.c, Iterable, t8.a {
    public final g2 P;
    public final int Q;
    public final int R;

    public h2(g2 g2Var, int i10, int i11) {
        this.P = g2Var;
        this.Q = i10;
        this.R = i11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h2) {
            h2 h2Var = (h2) obj;
            if (h2Var.Q == this.Q && h2Var.R == this.R && s8.j.b(h2Var.P, this.P)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return (this.P.hashCode() * 31) + this.Q;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        g2 g2Var = this.P;
        if (g2Var.W != this.R) {
            i2.f();
        }
        int i10 = this.Q;
        g2Var.f(i10);
        return new m0(g2Var, i10 + 1, g2Var.P[(i10 * 5) + 3] + i10);
    }
}
