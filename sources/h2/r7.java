package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r7 implements r8.e {
    public final /* synthetic */ l P;
    public final /* synthetic */ boolean Q;

    public r7(l lVar, boolean z3) {
        this.P = lVar;
        this.Q = z3;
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
            int i10 = y7.f4474j.f9613b;
            for (int i11 = 0; i11 < i10; i11++) {
                int c10 = y7.f4474j.c(i11);
                boolean e = rVar.e(i11);
                Object Q = rVar.Q();
                if (e || Q == k2.m.f5607a) {
                    Q = new com.oxprobabillity.hardtack.c(i11, 7);
                    rVar.m0(Q);
                }
                y7.d(f4.p.b(y2.o.f9663a, false, (r8.c) Q), this.P, c10, this.Q, rVar, 0);
            }
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
