package v3;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f9064a;

    public u0(r8.c cVar) {
        this.f9064a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        if (this.f9064a == ((u0) obj).f9064a) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, v3.v0] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f9069d0 = this.f9064a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((v0) qVar).f9069d0 = this.f9064a;
    }

    public final int hashCode() {
        return this.f9064a.hashCode();
    }
}
