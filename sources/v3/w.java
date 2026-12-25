package v3;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f9072a;

    public w(Object obj) {
        this.f9072a = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof w) && s8.j.b(this.f9072a, ((w) obj).f9072a)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, v3.y] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f9088d0 = this.f9072a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((y) qVar).f9088d0 = this.f9072a;
    }

    public final int hashCode() {
        return this.f9072a.hashCode();
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f9072a + ')';
    }
}
