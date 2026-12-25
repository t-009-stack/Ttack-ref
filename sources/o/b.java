package o;

import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends e implements Iterator {
    public c P;
    public c Q;
    public final /* synthetic */ int R;

    public b(c cVar, c cVar2, int i10) {
        this.R = i10;
        this.P = cVar2;
        this.Q = cVar;
    }

    @Override // o.e
    public final void a(c cVar) {
        c cVar2;
        c cVar3 = null;
        if (this.P == cVar && cVar == this.Q) {
            this.Q = null;
            this.P = null;
        }
        c cVar4 = this.P;
        if (cVar4 == cVar) {
            switch (this.R) {
                case 0:
                    cVar2 = cVar4.S;
                    break;
                default:
                    cVar2 = cVar4.R;
                    break;
            }
            this.P = cVar2;
        }
        c cVar5 = this.Q;
        if (cVar5 == cVar) {
            c cVar6 = this.P;
            if (cVar5 != cVar6 && cVar6 != null) {
                cVar3 = b(cVar5);
            }
            this.Q = cVar3;
        }
    }

    public final c b(c cVar) {
        switch (this.R) {
            case 0:
                return cVar.R;
            default:
                return cVar.S;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.Q != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        c cVar;
        c cVar2 = this.Q;
        c cVar3 = this.P;
        if (cVar2 != cVar3 && cVar3 != null) {
            cVar = b(cVar2);
        } else {
            cVar = null;
        }
        this.Q = cVar;
        return cVar2;
    }
}
