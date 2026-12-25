package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f5094a;

    public z1(f0 f0Var) {
        this.f5094a = f0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        return ((z1) obj).f5094a.equals(this.f5094a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.a2, j1.s0, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? s0Var = new s0();
        s0Var.f4931f0 = this.f5094a;
        return s0Var;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        a2 a2Var = (a2) qVar;
        f0 f0Var = a2Var.f4931f0;
        f0 f0Var2 = this.f5094a;
        if (!f0Var2.equals(f0Var)) {
            a2Var.f4931f0 = f0Var2;
            a2Var.P0();
        }
    }

    public final int hashCode() {
        return this.f5094a.hashCode();
    }
}
