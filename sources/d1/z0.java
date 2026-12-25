package d1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final h1.k f2639a;

    /* renamed from: b, reason: collision with root package name */
    public final b1 f2640b;

    public z0(h1.k kVar, b1 b1Var) {
        this.f2639a = kVar;
        this.f2640b = b1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (s8.j.b(this.f2639a, z0Var.f2639a) && s8.j.b(this.f2640b, z0Var.f2640b)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d1.a1, y2.q, x3.k] */
    @Override // x3.w0
    public final y2.q g() {
        x3.j a10 = this.f2640b.a(this.f2639a);
        ?? kVar = new x3.k();
        kVar.f2462f0 = a10;
        kVar.O0(a10);
        return kVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        a1 a1Var = (a1) qVar;
        x3.j a10 = this.f2640b.a(this.f2639a);
        a1Var.P0(a1Var.f2462f0);
        a1Var.f2462f0 = a10;
        a1Var.O0(a10);
    }

    public final int hashCode() {
        return this.f2640b.hashCode() + (this.f2639a.hashCode() * 31);
    }
}
