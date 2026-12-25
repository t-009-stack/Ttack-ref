package k3;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 implements Iterator, t8.a {
    public final /* synthetic */ int P = 0;
    public final Iterator Q;

    public e0(p2.e eVar) {
        p2.l[] lVarArr = new p2.l[8];
        for (int i10 = 0; i10 < 8; i10++) {
            lVarArr[i10] = new p2.n(this);
        }
        this.Q = new p2.f(eVar, lVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.P) {
            case 0:
                return this.Q.hasNext();
            default:
                return ((p2.f) this.Q).R;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.P) {
            case 0:
                return (h0) this.Q.next();
            default:
                return (Map.Entry) ((p2.f) this.Q).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.P) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                ((p2.f) this.Q).remove();
                return;
        }
    }

    public e0(f0 f0Var) {
        this.Q = f0Var.Y.iterator();
    }
}
