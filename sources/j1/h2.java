package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h2 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final v3.a f5006a;

    public h2(v3.a aVar) {
        this.f5006a = aVar;
    }

    public final boolean equals(Object obj) {
        h2 h2Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof h2) {
            h2Var = (h2) obj;
        } else {
            h2Var = null;
        }
        if (h2Var == null) {
            return false;
        }
        return s8.j.b(this.f5006a, h2Var.f5006a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.s1, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f5052d0 = this.f5006a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((s1) qVar).f5052d0 = this.f5006a;
    }

    public final int hashCode() {
        return this.f5006a.hashCode();
    }
}
