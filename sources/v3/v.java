package v3;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.f f9068a;

    public v(r8.f fVar) {
        this.f9068a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        if (this.f9068a == ((v) obj).f9068a) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [v3.a0, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f8999d0 = this.f9068a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((a0) qVar).f8999d0 = this.f9068a;
    }

    public final int hashCode() {
        return this.f9068a.hashCode();
    }
}
