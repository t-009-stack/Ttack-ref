package j1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f4960a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4961b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4962c;

    public e1(float f10, float f11, boolean z3) {
        this.f4960a = f10;
        this.f4961b = f11;
        this.f4962c = z3;
    }

    public final boolean equals(Object obj) {
        e1 e1Var;
        if (this != obj) {
            if (obj instanceof e1) {
                e1Var = (e1) obj;
            } else {
                e1Var = null;
            }
            if (e1Var != null && u4.f.b(this.f4960a, e1Var.f4960a) && u4.f.b(this.f4961b, e1Var.f4961b) && this.f4962c == e1Var.f4962c) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.q, j1.f1] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f4966d0 = this.f4960a;
        qVar.f4967e0 = this.f4961b;
        qVar.f4968f0 = this.f4962c;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        f1 f1Var = (f1) qVar;
        float f10 = f1Var.f4966d0;
        float f11 = this.f4960a;
        boolean b10 = u4.f.b(f10, f11);
        float f12 = this.f4961b;
        boolean z3 = this.f4962c;
        if (!b10 || !u4.f.b(f1Var.f4967e0, f12) || f1Var.f4968f0 != z3) {
            x3.l.v(f1Var).W(false);
        }
        f1Var.f4966d0 = f11;
        f1Var.f4967e0 = f12;
        f1Var.f4968f0 = z3;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4962c) + a1.a.b(this.f4961b, Float.hashCode(this.f4960a) * 31, 31);
    }

    public final String toString() {
        return "OffsetModifierElement(x=" + ((Object) u4.f.c(this.f4960a)) + ", y=" + ((Object) u4.f.c(this.f4961b)) + ", rtlAware=" + this.f4962c + ')';
    }
}
