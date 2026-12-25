package k2;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 implements Iterator, t8.a {
    public final g2 P;
    public final int Q;
    public int R;
    public final int S;

    public m0(g2 g2Var, int i10, int i11) {
        this.P = g2Var;
        this.Q = i11;
        this.R = i10;
        this.S = g2Var.W;
        if (g2Var.V) {
            i2.f();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.R < this.Q) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        g2 g2Var = this.P;
        int i10 = g2Var.W;
        int i11 = this.S;
        if (i10 != i11) {
            i2.f();
        }
        int i12 = this.R;
        this.R = i2.a(i12, g2Var.P) + i12;
        return new h2(g2Var, i12, i11);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
