package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final j1 f5007a;

    public i1(j1 j1Var) {
        this.f5007a = j1Var;
    }

    public final boolean equals(Object obj) {
        i1 i1Var;
        if (obj instanceof i1) {
            i1Var = (i1) obj;
        } else {
            i1Var = null;
        }
        if (i1Var == null) {
            return false;
        }
        return s8.j.b(this.f5007a, i1Var.f5007a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.k1, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f5024d0 = this.f5007a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((k1) qVar).f5024d0 = this.f5007a;
    }

    public final int hashCode() {
        return this.f5007a.hashCode();
    }
}
