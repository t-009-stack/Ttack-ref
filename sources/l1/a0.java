package l1;

import k2.g1;
import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
final class a0 extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final g1 f5992a;

    public a0(g1 g1Var) {
        this.f5992a = g1Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if ((obj instanceof a0) && s8.j.b(this.f5992a, ((a0) obj).f5992a)) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, l1.b0] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f5994d0 = 1.0f;
        qVar.f5995e0 = this.f5992a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        b0 b0Var = (b0) qVar;
        b0Var.f5994d0 = 1.0f;
        b0Var.f5995e0 = this.f5992a;
    }

    public final int hashCode() {
        int i10;
        g1 g1Var = this.f5992a;
        if (g1Var != null) {
            i10 = g1Var.hashCode();
        } else {
            i10 = 0;
        }
        return Float.hashCode(1.0f) + (i10 * 961);
    }
}
