package i2;

import com.oxprobabillity.hardtack.q2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final q2 f4623a;

    public t0(q2 q2Var) {
        this.f4623a = q2Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof t0) {
                if (this.f4623a == ((t0) obj).f4623a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, i2.s0] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f4621d0 = this.f4623a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        s0 s0Var = (s0) qVar;
        s0Var.f4621d0 = this.f4623a;
        x3.l.m(s0Var);
    }

    public final int hashCode() {
        return this.f4623a.hashCode();
    }
}
