package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final t1 f2633a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2634b;

    public w1(t1 t1Var, boolean z3) {
        this.f2633a = t1Var;
        this.f2634b = z3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof w1) {
            w1 w1Var = (w1) obj;
            if (s8.j.b(this.f2633a, w1Var.f2633a) && this.f2634b == w1Var.f2634b) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d1.s1, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f2587d0 = this.f2633a;
        qVar.f2588e0 = this.f2634b;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        s1 s1Var = (s1) qVar;
        s1Var.f2587d0 = this.f2633a;
        s1Var.f2588e0 = this.f2634b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2634b) + a1.a.f(this.f2633a.hashCode() * 31, 31, false);
    }
}
