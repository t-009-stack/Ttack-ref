package k2;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t2 implements x2.c, Iterable, t8.a {
    public final g2 P;
    public final int Q;
    public final z1 R;

    public t2(g2 g2Var, int i10, n0 n0Var, z1 z1Var) {
        this.P = g2Var;
        this.Q = i10;
        this.R = z1Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t2) {
            t2 t2Var = (t2) obj;
            if (t2Var.Q == this.Q && t2Var.P.equals(this.P) && t2Var.R.equals(this.R)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.R.hashCode() + ((this.P.hashCode() + (this.Q * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new s2(this.P, this.Q, null, this.R);
    }
}
