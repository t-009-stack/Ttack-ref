package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f4936a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f4937b;

    public b1(float f10, boolean z3) {
        this.f4936a = f10;
        this.f4937b = z3;
    }

    public final boolean equals(Object obj) {
        b1 b1Var;
        if (this == obj) {
            return true;
        }
        if (obj instanceof b1) {
            b1Var = (b1) obj;
        } else {
            b1Var = null;
        }
        if (b1Var != null && this.f4936a == b1Var.f4936a && this.f4937b == b1Var.f4937b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [j1.c1, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f4940d0 = this.f4936a;
        qVar.f4941e0 = this.f4937b;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        c1 c1Var = (c1) qVar;
        c1Var.f4940d0 = this.f4936a;
        c1Var.f4941e0 = this.f4937b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4937b) + (Float.hashCode(this.f4936a) * 31);
    }
}
