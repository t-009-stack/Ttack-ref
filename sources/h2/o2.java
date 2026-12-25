package h2;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o2 implements r8.e {
    public final /* synthetic */ i2.w P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ x8.d R;
    public final /* synthetic */ y2.r S;
    public final /* synthetic */ a1 T;
    public final /* synthetic */ r8.c U;
    public final /* synthetic */ j5 V;

    public o2(i2.w wVar, long j7, x8.d dVar, y2.r rVar, a1 a1Var, r8.c cVar, j5 j5Var) {
        this.P = wVar;
        this.Q = j7;
        this.R = dVar;
        this.S = rVar;
        this.T = a1Var;
        this.U = cVar;
        this.V = j5Var;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [m1.a, java.lang.Object] */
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
            i2.w wVar = this.P;
            i2.v b10 = wVar.b();
            final int i10 = ((i2.y) wVar).e(LocalDate.of(b10.P, b10.Q, 1)).f4636a;
            final int i11 = wVar.a(this.Q).f4636a;
            x8.d dVar = this.R;
            m1.v a10 = m1.x.a(Math.max(0, (i11 - dVar.P) - 3), 2, rVar);
            ?? obj3 = new Object();
            final a1 a1Var = this.T;
            y2.r f10 = d1.n.f(this.S, a1Var.f4045a, f3.y.f3602b);
            j1.f fVar = j1.j.f5015f;
            j1.h g5 = j1.j.g(q2.f4329g);
            boolean i12 = rVar.i(wVar) | rVar.i(dVar) | rVar.e(i11) | rVar.e(i10) | rVar.g(this.U) | rVar.g(this.V) | rVar.g(a1Var);
            Object Q = rVar.Q();
            if (i12 || Q == k2.m.f5607a) {
                final x8.d dVar2 = this.R;
                final i2.w wVar2 = this.P;
                final r8.c cVar = this.U;
                final j5 j5Var = this.V;
                r8.c cVar2 = new r8.c() { // from class: h2.m2
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // r8.c
                    public final Object g(Object obj4) {
                        int i13;
                        m1.g gVar = (m1.g) obj4;
                        x8.d dVar3 = x8.d.this;
                        s8.j.f("<this>", dVar3);
                        if (dVar3 instanceof Collection) {
                            i13 = ((Collection) dVar3).size();
                        } else {
                            Iterator it = dVar3.iterator();
                            int i14 = 0;
                            do {
                                x8.c cVar3 = (x8.c) it;
                                if (cVar3.R) {
                                    cVar3.next();
                                    i14++;
                                } else {
                                    i13 = i14;
                                }
                            } while (i14 >= 0);
                            z.c.O();
                            throw null;
                        }
                        gVar.f6473c.a(i13, new m1.f(m1.g.f6471d, m1.q.P, new s2.d(new n2(dVar3, wVar2, i11, i10, cVar, j5Var, a1Var), true, 674613074)));
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(cVar2);
                Q = cVar2;
            }
            f2.b.a(obj3, f10, a10, null, g5, fVar, null, false, null, (r8.c) Q, rVar, 1769472);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
