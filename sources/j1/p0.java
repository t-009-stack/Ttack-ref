package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final y2.h f5042a;

    public p0(y2.h hVar) {
        this.f5042a = hVar;
    }

    public final boolean equals(Object obj) {
        p0 p0Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof p0) {
            p0Var = (p0) obj;
        } else {
            p0Var = null;
        }
        if (p0Var == null) {
            return false;
        }
        return this.f5042a.equals(p0Var.f5042a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.q0, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f5048d0 = this.f5042a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((q0) qVar).f5048d0 = this.f5042a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5042a.f9656a);
    }
}
