package o;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends e implements Iterator {
    public c P;
    public boolean Q = true;
    public final /* synthetic */ f R;

    public d(f fVar) {
        this.R = fVar;
    }

    @Override // o.e
    public final void a(c cVar) {
        boolean z3;
        c cVar2 = this.P;
        if (cVar == cVar2) {
            c cVar3 = cVar2.S;
            this.P = cVar3;
            if (cVar3 == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.Q = z3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.Q) {
            if (this.R.P == null) {
                return false;
            }
            return true;
        }
        c cVar = this.P;
        if (cVar == null || cVar.R == null) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        if (this.Q) {
            this.Q = false;
            this.P = this.R.P;
        } else {
            c cVar2 = this.P;
            if (cVar2 != null) {
                cVar = cVar2.R;
            } else {
                cVar = null;
            }
            this.P = cVar;
        }
        return this.P;
    }
}
