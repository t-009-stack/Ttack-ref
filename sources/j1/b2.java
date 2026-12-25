package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
final class b2 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f4938a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4939b;

    public b2(float f10, float f11) {
        this.f4938a = f10;
        this.f4939b = f11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b2) {
            b2 b2Var = (b2) obj;
            if (u4.f.b(this.f4938a, b2Var.f4938a) && u4.f.b(this.f4939b, b2Var.f4939b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.c2, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f4942d0 = this.f4938a;
        qVar.f4943e0 = this.f4939b;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        c2 c2Var = (c2) qVar;
        c2Var.f4942d0 = this.f4938a;
        c2Var.f4943e0 = this.f4939b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4939b) + (Float.hashCode(this.f4938a) * 31);
    }
}
