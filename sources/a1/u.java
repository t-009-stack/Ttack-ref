package a1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u<S> extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final b1.l1 f87a;

    /* renamed from: b, reason: collision with root package name */
    public final k2.z0 f88b;

    /* renamed from: c, reason: collision with root package name */
    public final y f89c;

    public u(b1.l1 l1Var, k2.z0 z0Var, y yVar) {
        this.f87a = l1Var;
        this.f88b = z0Var;
        this.f89c = yVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u) {
            u uVar = (u) obj;
            if (s8.j.b(uVar.f87a, this.f87a) && uVar.f88b.equals(this.f88b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [a1.x, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f95d0 = this.f87a;
        qVar.f96e0 = this.f88b;
        qVar.f97f0 = this.f89c;
        qVar.f98g0 = p.f70a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        x xVar = (x) qVar;
        xVar.f95d0 = this.f87a;
        xVar.f96e0 = this.f88b;
        xVar.f97f0 = this.f89c;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f89c.hashCode() * 31;
        b1.l1 l1Var = this.f87a;
        if (l1Var != null) {
            i10 = l1Var.hashCode();
        } else {
            i10 = 0;
        }
        return this.f88b.hashCode() + ((hashCode + i10) * 31);
    }
}
