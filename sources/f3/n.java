package f3;

import x3.c1;
import x3.w0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f3558a;

    public n(r8.c cVar) {
        this.f3558a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        if (this.f3558a == ((n) obj).f3558a) {
            return true;
        }
        return false;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new o(this.f3558a);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        c1 c1Var;
        o oVar = (o) qVar;
        r8.c cVar = this.f3558a;
        oVar.f3563d0 = cVar;
        if (oVar.P.f9666c0 && (c1Var = x3.l.t(oVar, 2).f9265e0) != null) {
            c1Var.v1(cVar, true);
        }
    }

    public final int hashCode() {
        return this.f3558a.hashCode();
    }
}
