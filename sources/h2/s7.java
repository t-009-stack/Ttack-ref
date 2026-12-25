package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s7 implements r8.e {
    public final /* synthetic */ y0.v P;
    public final /* synthetic */ l Q;
    public final /* synthetic */ boolean R;

    public s7(y0.v vVar, l lVar, boolean z3) {
        this.P = vVar;
        this.Q = lVar;
        this.R = z3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        y2.o oVar;
        l lVar;
        int c10;
        k2.r rVar = (k2.r) obj;
        int intValue = ((Number) obj2).intValue();
        if ((intValue & 3) != 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue & 1, z3)) {
            rVar.c0(1866272144);
            y0.v vVar = this.P;
            int i10 = vVar.f9613b;
            int i11 = 0;
            while (true) {
                oVar = y2.o.f9663a;
                lVar = this.Q;
                if (i11 >= i10) {
                    break;
                }
                if (lVar.f4273a.c() && lVar.f4273a.b() != 1) {
                    c10 = vVar.c(i11) % 12;
                } else {
                    c10 = vVar.c(i11);
                }
                boolean e = rVar.e(i11);
                Object Q = rVar.Q();
                if (e || Q == k2.m.f5607a) {
                    Q = new com.oxprobabillity.hardtack.c(i11, 6);
                    rVar.m0(Q);
                }
                y7.d(f4.p.b(oVar, false, (r8.c) Q), lVar, c10, this.R, rVar, 0);
                i11++;
            }
            rVar.q(false);
            if (lVar.f4273a.b() == 0 && lVar.f4273a.c()) {
                rVar.c0(2020585964);
                y7.a(d1.n.f(j1.u1.m(v3.x.l(oVar, h3.Q), j2.a0.f5098b), f3.s.f3585f, r1.e.f7867a), y7.f4467b, s2.i.c(-1385767514, new r7(lVar, this.R), rVar), rVar, 432);
                rVar.q(false);
            } else {
                rVar.c0(2021505641);
                rVar.q(false);
            }
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
