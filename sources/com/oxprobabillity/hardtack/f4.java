package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f4 implements r8.e {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ f4(hl hlVar, pl plVar, boolean z3, y2.r rVar, int i10) {
        this.R = hlVar;
        this.S = plVar;
        this.Q = z3;
        this.T = rVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        switch (this.P) {
            case 0:
                r8.a aVar = (r8.a) this.R;
                r8.a aVar2 = (r8.a) this.S;
                String str = (String) this.T;
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    boolean g5 = rVar.g(aVar) | rVar.g(aVar2);
                    Object Q = rVar.Q();
                    if (g5 || Q == k2.m.f5607a) {
                        Q = new a8.u(15, aVar, aVar2);
                        rVar.m0(Q);
                    }
                    h2.g5.g((r8.a) Q, null, false, null, null, null, s2.i.c(1088874923, new l4(str, this.Q, 0), rVar), rVar, 805306368, 510);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                ((Integer) obj2).getClass();
                jm.i((hl) this.R, (pl) this.S, this.Q, (y2.r) this.T, (k2.r) obj, k2.s.G(1));
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ f4(r8.a aVar, r8.a aVar2, String str, boolean z3) {
        this.R = aVar;
        this.S = aVar2;
        this.T = str;
        this.Q = z3;
    }
}
