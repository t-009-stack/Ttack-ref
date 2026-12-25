package h2;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n2 implements r8.g {
    public final /* synthetic */ x8.d P;
    public final /* synthetic */ i2.w Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ r8.c T;
    public final /* synthetic */ j5 U;
    public final /* synthetic */ a1 V;

    public n2(x8.d dVar, i2.w wVar, int i10, int i11, r8.c cVar, j5 j5Var, a1 a1Var) {
        this.P = dVar;
        this.Q = wVar;
        this.R = i10;
        this.S = i11;
        this.T = cVar;
        this.U = j5Var;
        this.V = a1Var;
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z3;
        boolean z10;
        boolean z11;
        int i10;
        int intValue = ((Number) obj2).intValue();
        k2.r rVar = (k2.r) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 48) == 0) {
            if (rVar.e(intValue)) {
                i10 = 32;
            } else {
                i10 = 16;
            }
            intValue2 |= i10;
        }
        if ((intValue2 & 145) != 144) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(intValue2 & 1, z3)) {
            int i11 = intValue + this.P.P;
            String a10 = d0.a(i11, this.Q.f4627a, 7);
            y2.r j7 = j1.u1.j(y2.o.f9663a, j2.g.f5307z, j2.g.f5306y);
            if (i11 == this.R) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (i11 == this.S) {
                z11 = true;
            } else {
                z11 = false;
            }
            r8.c cVar = this.T;
            boolean g5 = rVar.g(cVar) | rVar.e(i11);
            Object Q = rVar.Q();
            if (g5 || Q == k2.m.f5607a) {
                Q = new com.oxprobabillity.hardtack.o6(cVar, i11, 3);
                rVar.m0(Q);
            }
            this.U.getClass();
            q2.m(a10, j7, z10, z11, (r8.a) Q, String.format(i2.h.l(2131623995, rVar), Arrays.copyOf(new Object[]{a10}, 1)), this.V, rVar, 48);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
