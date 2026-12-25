package y3;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f2 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f9717a;

    public f2(String str) {
        this.f9717a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f2)) {
            return false;
        }
        return s8.j.b(this.f9717a, ((f2) obj).f9717a);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, y3.g2] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f9740d0 = this.f9717a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((g2) qVar).f9740d0 = this.f9717a;
    }

    public final int hashCode() {
        return this.f9717a.hashCode();
    }
}
