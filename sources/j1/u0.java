package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final e2 f5061a;

    public u0(e2 e2Var) {
        this.f5061a = e2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        return s8.j.b(((u0) obj).f5061a, this.f5061a);
    }

    @Override // x3.w0
    public final y2.q g() {
        return new v0(this.f5061a);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        v0 v0Var = (v0) qVar;
        e2 e2Var = v0Var.f5072f0;
        e2 e2Var2 = this.f5061a;
        if (!s8.j.b(e2Var2, e2Var)) {
            v0Var.f5072f0 = e2Var2;
            v0Var.P0();
        }
    }

    public final int hashCode() {
        return this.f5061a.hashCode();
    }
}
