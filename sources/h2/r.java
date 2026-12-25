package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r implements r8.e {
    public final /* synthetic */ float P;
    public final /* synthetic */ float Q;

    public r(float f10, float f11) {
        this.P = f10;
        this.Q = f11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            j1.q.a(j1.u1.n(y2.o.f9663a, this.P, this.Q), rVar, 0);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
