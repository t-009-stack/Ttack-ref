package h2;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k2 implements r8.e {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public k2(String str, a1 a1Var, boolean z3, boolean z10) {
        this.S = str;
        this.T = a1Var;
        this.Q = z3;
        this.R = z10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        long j7;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj3 = this.T;
        Object obj4 = this.S;
        y2.o oVar = y2.o.f9663a;
        switch (i10) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    r8.a aVar = (r8.a) obj4;
                    r8.a aVar2 = (r8.a) obj3;
                    j1.p1 a10 = j1.n1.a(j1.j.f5011a, y2.c.Y, rVar, 0);
                    int hashCode = Long.hashCode(rVar.T);
                    k2.o1 m10 = rVar.m();
                    y2.r c10 = y2.a.c(rVar, oVar);
                    x3.h.O.getClass();
                    x3.f fVar = x3.g.f9317b;
                    rVar.f0();
                    if (rVar.S) {
                        rVar.l(fVar);
                    } else {
                        rVar.p0();
                    }
                    k2.s.D(a10, rVar, x3.g.f9320f);
                    k2.s.D(m10, rVar, x3.g.e);
                    x3.e eVar = x3.g.f9321g;
                    if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                        e2.a.s(hashCode, rVar, hashCode, eVar);
                    }
                    k2.s.D(c10, rVar, x3.g.f9319d);
                    k3.e eVar2 = i2.h.f4591c;
                    if (eVar2 == null) {
                        k3.d dVar = new k3.d("AutoMirrored.Filled.KeyboardArrowLeft", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        int i11 = k3.g0.f5813a;
                        f3.q0 q0Var = new f3.q0(f3.s.f3582b);
                        ArrayList arrayList = new ArrayList(32);
                        arrayList.add(new k3.m(15.41f, 16.59f));
                        arrayList.add(new k3.l(10.83f, 12.0f));
                        arrayList.add(new k3.t(4.58f, -4.59f));
                        arrayList.add(new k3.l(14.0f, 6.0f));
                        arrayList.add(new k3.t(-6.0f, 6.0f));
                        arrayList.add(new k3.t(6.0f, 6.0f));
                        arrayList.add(new k3.t(1.41f, -1.41f));
                        arrayList.add(k3.i.f5820c);
                        k3.d.a(dVar, arrayList, q0Var);
                        eVar2 = dVar.b();
                        i2.h.f4591c = eVar2;
                    }
                    q2.h(aVar, eVar2, i2.h.l(2131624003, rVar), null, this.Q, rVar, 0, 8);
                    k3.e eVar3 = i2.h.f4592d;
                    if (eVar3 == null) {
                        k3.d dVar2 = new k3.d("AutoMirrored.Filled.KeyboardArrowRight", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        int i12 = k3.g0.f5813a;
                        f3.q0 q0Var2 = new f3.q0(f3.s.f3582b);
                        ArrayList arrayList2 = new ArrayList(32);
                        arrayList2.add(new k3.m(8.59f, 16.59f));
                        arrayList2.add(new k3.l(13.17f, 12.0f));
                        arrayList2.add(new k3.l(8.59f, 7.41f));
                        arrayList2.add(new k3.l(10.0f, 6.0f));
                        arrayList2.add(new k3.t(6.0f, 6.0f));
                        arrayList2.add(new k3.t(-6.0f, 6.0f));
                        arrayList2.add(new k3.t(-1.41f, -1.41f));
                        arrayList2.add(k3.i.f5820c);
                        k3.d.a(dVar2, arrayList2, q0Var2);
                        eVar3 = dVar2.b();
                        i2.h.f4592d = eVar3;
                    }
                    q2.h(aVar2, eVar3, i2.h.l(2131624002, rVar), null, this.R, rVar, 0, 8);
                    rVar.q(true);
                } else {
                    rVar.W();
                }
                return a0Var;
            default:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    j1.d0 d0Var = j1.u1.f5062a;
                    String str = (String) obj4;
                    a1 a1Var = (a1) obj3;
                    v3.n0 d10 = j1.q.d(y2.c.T, false);
                    int hashCode2 = Long.hashCode(rVar2.T);
                    k2.o1 m11 = rVar2.m();
                    y2.r c11 = y2.a.c(rVar2, d0Var);
                    x3.h.O.getClass();
                    x3.f fVar2 = x3.g.f9317b;
                    rVar2.f0();
                    if (rVar2.S) {
                        rVar2.l(fVar2);
                    } else {
                        rVar2.p0();
                    }
                    k2.s.D(d10, rVar2, x3.g.f9320f);
                    k2.s.D(m11, rVar2, x3.g.e);
                    x3.e eVar4 = x3.g.f9321g;
                    if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode2))) {
                        e2.a.s(hashCode2, rVar2, hashCode2, eVar4);
                    }
                    k2.s.D(c11, rVar2, x3.g.f9319d);
                    Object Q = rVar2.Q();
                    if (Q == k2.m.f5607a) {
                        Q = new z(1);
                        rVar2.m0(Q);
                    }
                    y2.r a11 = f4.p.a(oVar, (r8.c) Q);
                    if (this.R) {
                        j7 = a1Var.f4053j;
                    } else if (this.Q) {
                        j7 = a1Var.f4052i;
                    } else {
                        j7 = a1Var.f4050g;
                    }
                    c7.b(str, a11, ((f3.s) a1.m1.a(j7, g5.i(j2.m.R, rVar2), null, rVar2, 0, 12).getValue()).f3588a, 0L, 0L, new t4.k(3), 0L, 0, false, 0, 0, null, rVar2, 0, 0, 261112);
                    rVar2.q(true);
                } else {
                    rVar2.W();
                }
                return a0Var;
        }
    }

    public k2(r8.a aVar, boolean z3, r8.a aVar2, boolean z10) {
        this.S = aVar;
        this.Q = z3;
        this.T = aVar2;
        this.R = z10;
    }
}
