package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
final class i2 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final c0 f5008a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.e f5009b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f5010c;

    public i2(c0 c0Var, r8.e eVar, Object obj) {
        this.f5008a = c0Var;
        this.f5009b = eVar;
        this.f5010c = obj;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i2.class == obj.getClass()) {
                i2 i2Var = (i2) obj;
                if (this.f5008a != i2Var.f5008a || !s8.j.b(this.f5010c, i2Var.f5010c)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.j2, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f5021d0 = this.f5008a;
        qVar.f5022e0 = this.f5009b;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        j2 j2Var = (j2) qVar;
        j2Var.f5021d0 = this.f5008a;
        j2Var.f5022e0 = this.f5009b;
    }

    public final int hashCode() {
        return this.f5010c.hashCode() + a1.a.f(this.f5008a.hashCode() * 31, 31, false);
    }
}
