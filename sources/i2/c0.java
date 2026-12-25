package i2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final h2.z f4568a;

    public c0(h2.z zVar) {
        this.f4568a = zVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c0) {
                if (this.f4568a == ((c0) obj).f4568a) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, i2.b0] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f4563d0 = this.f4568a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        b0 b0Var = (b0) qVar;
        b0Var.f4563d0 = this.f4568a;
        x3.l.m(b0Var);
    }

    public final int hashCode() {
        return this.f4568a.hashCode();
    }
}
