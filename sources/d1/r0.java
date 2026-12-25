package d1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final h1.k f2581a;

    public r0(h1.k kVar) {
        this.f2581a = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof r0) && s8.j.b(((r0) obj).f2581a, this.f2581a)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d1.v0, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f2617d0 = this.f2581a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        v0 v0Var = (v0) qVar;
        h1.k kVar = v0Var.f2617d0;
        h1.k kVar2 = this.f2581a;
        if (!s8.j.b(kVar, kVar2)) {
            v0Var.Q0();
            v0Var.f2617d0 = kVar2;
        }
    }

    public final int hashCode() {
        return this.f2581a.hashCode() * 31;
    }
}
