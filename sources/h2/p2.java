package h2;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p2 implements r8.f {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    public p2(s2.d dVar, boolean z3) {
        this.R = dVar;
        this.Q = z3;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        String l10;
        float f10;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj4 = this.R;
        switch (i10) {
            case 0:
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 17) != 16) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    ((s2.d) obj4).e(rVar, 0);
                    float f11 = v.f4400d;
                    y2.o oVar = y2.o.f9663a;
                    j1.d.g(rVar, j1.u1.m(oVar, f11));
                    k3.e eVar = i2.h.f4594g;
                    if (eVar == null) {
                        k3.d dVar = new k3.d("Filled.ArrowDropDown", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                        int i11 = k3.g0.f5813a;
                        f3.q0 q0Var = new f3.q0(f3.s.f3582b);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new k3.m(7.0f, 10.0f));
                        arrayList.add(new k3.t(5.0f, 5.0f));
                        arrayList.add(new k3.t(5.0f, -5.0f));
                        arrayList.add(k3.i.f5820c);
                        k3.d.a(dVar, arrayList, q0Var);
                        eVar = dVar.b();
                        i2.h.f4594g = eVar;
                    }
                    k3.e eVar2 = eVar;
                    boolean z10 = this.Q;
                    if (z10) {
                        rVar.c0(1509384391);
                        l10 = i2.h.l(2131624000, rVar);
                        rVar.q(false);
                    } else {
                        rVar.c0(1509478662);
                        l10 = i2.h.l(2131624004, rVar);
                        rVar.q(false);
                    }
                    String str = l10;
                    if (z10) {
                        f10 = 180.0f;
                    } else {
                        f10 = 0.0f;
                    }
                    d3.b(eVar2, str, c3.h.g(oVar, f10), 0L, rVar, 0, 8);
                } else {
                    rVar.W();
                }
                return a0Var;
            default:
                int intValue2 = ((Number) obj3).intValue();
                a6.f4078a.b((m6) obj, null, this.Q, (u5) obj4, null, null, 0.0f, 0.0f, (k2.r) obj2, (intValue2 & 14) | 100663296);
                return a0Var;
        }
    }

    public p2(boolean z3, u5 u5Var) {
        this.Q = z3;
        this.R = u5Var;
    }
}
