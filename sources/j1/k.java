package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f5023a;

    public k(float f10) {
        this.f5023a = f10;
        if (f10 > 0.0f) {
            return;
        }
        k1.a.a("aspectRatio " + f10 + " must be > 0");
    }

    public final boolean equals(Object obj) {
        k kVar;
        if (this == obj) {
            return true;
        }
        if (obj instanceof k) {
            kVar = (k) obj;
        } else {
            kVar = null;
        }
        if (kVar != null && this.f5023a == kVar.f5023a) {
            ((k) obj).getClass();
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.l, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f5025d0 = this.f5023a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        ((l) qVar).f5025d0 = this.f5023a;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Float.hashCode(this.f5023a) * 31);
    }
}
