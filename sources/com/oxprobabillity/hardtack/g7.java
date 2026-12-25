package com.oxprobabillity.hardtack;

import android.content.SharedPreferences;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g7 implements r8.f {
    public final /* synthetic */ int P;

    public /* synthetic */ g7(int i10) {
        this.P = i10;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        int i10;
        switch (this.P) {
            case 0:
                SharedPreferences.Editor editor = (SharedPreferences.Editor) obj;
                String str = (String) obj2;
                long longValue = ((Long) obj3).longValue();
                s8.j.f("$this$Pref", editor);
                s8.j.f("k", str);
                editor.putLong(str, longValue);
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                rd rdVar = rd.f2111a;
                k2.r rVar = (k2.r) obj2;
                ((Integer) obj3).getClass();
                s8.j.f("$this$AnimatedVisibility", (a1.k0) obj);
                boolean i11 = rVar.i(rdVar);
                Object Q = rVar.Q();
                k2.f fVar = k2.m.f5607a;
                if (i11 || Q == fVar) {
                    Q = new pe(1);
                    rVar.m0(Q);
                }
                a.a.a(false, (r8.a) Q, rVar, 0, 1);
                k2.v2 v2Var = w5.f2323a;
                Object Q2 = rVar.Q();
                if (Q2 == fVar) {
                    Q2 = new ag(new vc(7), new pe(2));
                    rVar.m0(Q2);
                }
                k2.s.a(v2Var.a((ag) Q2), s2.i.c(2050511155, new re(), rVar), rVar, 56);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                e1.c cVar = (e1.c) obj;
                k2.r rVar2 = (k2.r) obj2;
                int intValue = ((Integer) obj3).intValue();
                if ((intValue & 6) == 0) {
                    if (rVar2.g(cVar)) {
                        i10 = 4;
                    } else {
                        i10 = 2;
                    }
                    intValue |= i10;
                }
                if ((intValue & 19) != 18) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar2.T(intValue & 1, z3)) {
                    j1.q.a(d1.n.f(j1.u1.f(j1.d.B(y2.o.f9663a, 0.0f, e1.e.f3031l, 1).e(j1.u1.f5062a), e1.e.f3030k), cVar.f3018c, f3.y.f3602b), rVar2, 0);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                v3.p0 p0Var = (v3.p0) obj;
                int P = p0Var.P(i2.a.f4556a);
                long j7 = ((u4.a) obj3).f8670a;
                int i12 = P * 2;
                v3.c1 e = ((v3.m0) obj2).e(u4.b.i(j7, i12, 0));
                return p0Var.x0(e.P - i12, e.Q, d8.w.P, new v4(P, 2, e));
            case Logger.INFO /* 4 */:
                v3.p0 p0Var2 = (v3.p0) obj;
                int P2 = p0Var2.P(i2.a.f4557b);
                long j9 = ((u4.a) obj3).f8670a;
                int i13 = P2 * 2;
                v3.c1 e10 = ((v3.m0) obj2).e(u4.b.i(j9, 0, i13));
                return p0Var2.x0(e10.P, e10.Q - i13, d8.w.P, new v4(P2, 1, e10));
            default:
                y2.r rVar3 = (y2.r) obj;
                k2.r rVar4 = (k2.r) obj2;
                ((Integer) obj3).getClass();
                rVar4.c0(-2126899193);
                long j10 = ((d2.a2) rVar4.k(d2.b2.f2646a)).f2641a;
                boolean f10 = rVar4.f(j10);
                Object Q3 = rVar4.Q();
                if (f10 || Q3 == k2.m.f5607a) {
                    Q3 = new fl(j10, 2);
                    rVar4.m0(Q3);
                }
                y2.r e11 = rVar3.e(c3.h.d(y2.o.f9663a, (r8.c) Q3));
                rVar4.q(false);
                return e11;
        }
    }
}
