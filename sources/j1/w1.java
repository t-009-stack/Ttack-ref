package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f5083a;

    public w1(r8.c cVar) {
        this.f5083a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return false;
        }
        if (this.f5083a == ((w1) obj).f5083a) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, j1.x1, j1.v0] */
    @Override // x3.w0
    public final y2.q g() {
        ?? v0Var = new v0(d.f4946c);
        v0Var.f5086g0 = this.f5083a;
        return v0Var;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        x1 x1Var = (x1) qVar;
        r8.c cVar = x1Var.f5086g0;
        r8.c cVar2 = this.f5083a;
        if (cVar != cVar2) {
            x1Var.f5086g0 = cVar2;
            f2 f2Var = x1Var.f5087h0;
            if (f2Var != null) {
                e2 e2Var = (e2) cVar2.g(f2Var);
                if (!s8.j.b(e2Var, x1Var.f5072f0)) {
                    x1Var.f5072f0 = e2Var;
                    x1Var.P0();
                }
            }
        }
    }

    public final int hashCode() {
        return this.f5083a.hashCode();
    }
}
