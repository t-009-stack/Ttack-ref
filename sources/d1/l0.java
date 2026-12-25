package d1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final h1.k f2541a;

    public l0(h1.k kVar) {
        this.f2541a = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        if (s8.j.b(this.f2541a, ((l0) obj).f2541a)) {
            return true;
        }
        return false;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new m0(this.f2541a, 1, null);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((m0) qVar).T0(this.f2541a);
    }

    public final int hashCode() {
        h1.k kVar = this.f2541a;
        if (kVar != null) {
            return kVar.hashCode();
        }
        return 0;
    }
}
