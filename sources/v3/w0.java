package v3;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w0 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f9073a;

    public w0(r8.c cVar) {
        this.f9073a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        if (this.f9073a == ((w0) obj).f9073a) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, v3.x0] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f9086d0 = this.f9073a;
        long j7 = Integer.MIN_VALUE;
        qVar.f9087e0 = (j7 & 4294967295L) | (j7 << 32);
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        x0 x0Var = (x0) qVar;
        x0Var.f9086d0 = this.f9073a;
        long j7 = Integer.MIN_VALUE;
        x0Var.f9087e0 = (j7 & 4294967295L) | (j7 << 32);
    }

    public final int hashCode() {
        return this.f9073a.hashCode();
    }
}
