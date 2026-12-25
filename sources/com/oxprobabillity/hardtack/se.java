package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.Calendar;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class se implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ se(hf hfVar, r8.c cVar, r8.a aVar, r8.a aVar2, int i10) {
        this.P = 1;
        this.T = hfVar;
        this.Q = cVar;
        this.R = aVar;
        this.S = aVar2;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                e9.u0((ni) this.T, (r8.a) this.R, (r8.c) this.Q, (r8.a) this.S, (k2.r) obj, k2.s.G(49));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                e9.b0((hf) this.T, (r8.c) this.Q, (r8.a) this.R, (r8.a) this.S, (k2.r) obj, k2.s.G(433));
                break;
            case Logger.VERBOSE /* 2 */:
                Calendar calendar = (Calendar) this.T;
                h2.a8 a8Var = (h2.a8) this.S;
                r8.c cVar = (r8.c) this.Q;
                r8.a aVar = (r8.a) this.R;
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    boolean i10 = rVar.i(calendar) | rVar.i(a8Var) | rVar.g(cVar) | rVar.g(aVar);
                    Object Q = rVar.Q();
                    if (i10 || Q == k2.m.f5607a) {
                        Q = new a8.r(calendar, a8Var, cVar, aVar);
                        rVar.m0(Q);
                    }
                    h2.g5.g((r8.a) Q, null, false, null, null, null, x5.W, rVar, 805306368, 510);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                d9.x xVar = (d9.x) this.T;
                b1.d dVar = (b1.d) this.R;
                k2.z0 z0Var = (k2.z0) this.S;
                List list = (List) this.Q;
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    nn.o(s2.i.c(-1044830054, new ho(xVar, dVar, z0Var, list), rVar2), rVar2, 6);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                ((Integer) obj2).getClass();
                h2.i3.b((h2.k0) this.T, (h2.l5) this.R, (h2.k8) this.S, (s2.d) this.Q, (k2.r) obj, k2.s.G(3073));
                break;
            default:
                y2.r rVar3 = (y2.r) this.T;
                k2.z0 z0Var2 = (k2.z0) this.R;
                s2.d dVar2 = (s2.d) this.S;
                z1.c cVar2 = (z1.c) this.Q;
                k2.r rVar4 = (k2.r) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar4.T(intValue3 & 1, z11)) {
                    Object Q2 = rVar4.Q();
                    k2.f fVar = k2.m.f5607a;
                    if (Q2 == fVar) {
                        Q2 = new nj(z0Var2, 16);
                        rVar4.m0(Q2);
                    }
                    y2.r m10 = v3.x.m(rVar3, (r8.c) Q2);
                    v3.n0 d10 = j1.q.d(y2.c.P, true);
                    int hashCode = Long.hashCode(rVar4.T);
                    k2.o1 m11 = rVar4.m();
                    y2.r c10 = y2.a.c(rVar4, m10);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar4.f0();
                    if (rVar4.S) {
                        rVar4.l(fVar2);
                    } else {
                        rVar4.p0();
                    }
                    k2.s.D(d10, rVar4, x3.g.f9320f);
                    k2.s.D(m11, rVar4, x3.g.e);
                    k2.s.u(rVar4, Integer.valueOf(hashCode), x3.g.f9321g);
                    k2.s.z(rVar4, x3.g.f9322h);
                    k2.s.D(c10, rVar4, x3.g.f9319d);
                    dVar2.e(rVar4, 0);
                    Object Q3 = rVar4.Q();
                    if (Q3 == fVar) {
                        Q3 = new zn(z0Var2, 12);
                        rVar4.m0(Q3);
                    }
                    cVar2.b((r8.a) Q3, rVar4, 6);
                    rVar4.q(true);
                } else {
                    rVar4.W();
                }
                return c8.a0.f1343a;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ se(ni niVar, r8.a aVar, r8.c cVar, r8.a aVar2, int i10) {
        this.P = 0;
        this.T = niVar;
        this.R = aVar;
        this.Q = cVar;
        this.S = aVar2;
    }

    public /* synthetic */ se(h2.k0 k0Var, h2.l5 l5Var, h2.k8 k8Var, s2.d dVar, int i10) {
        this.P = 4;
        this.T = k0Var;
        this.R = l5Var;
        this.S = k8Var;
        this.Q = dVar;
    }

    public /* synthetic */ se(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.P = i10;
        this.T = obj;
        this.R = obj2;
        this.S = obj3;
        this.Q = obj4;
    }

    public /* synthetic */ se(Calendar calendar, h2.b8 b8Var, r8.c cVar, r8.a aVar) {
        this.P = 2;
        this.T = calendar;
        this.S = b8Var;
        this.Q = cVar;
        this.R = aVar;
    }
}
