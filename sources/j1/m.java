package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final y2.j f5026a;

    public m(y2.j jVar) {
        this.f5026a = jVar;
    }

    public final boolean equals(Object obj) {
        m mVar;
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            mVar = (m) obj;
        } else {
            mVar = null;
        }
        if (mVar != null && this.f5026a.equals(mVar.f5026a)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.n, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f5035d0 = this.f5026a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((n) qVar).f5035d0 = this.f5026a;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f5026a.hashCode() * 31);
    }
}
