package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements r8.e {
    public final /* synthetic */ r8.e P;
    public final /* synthetic */ r8.e Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ long S;
    public final /* synthetic */ long T;
    public final /* synthetic */ s2.d U;

    public e(r8.e eVar, r8.e eVar2, long j7, long j9, long j10, long j11, s2.d dVar) {
        this.P = eVar;
        this.Q = eVar2;
        this.R = j9;
        this.S = j10;
        this.T = j11;
        this.U = dVar;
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
            y2.r y5 = j1.d.y(y2.o.f9663a, i.e);
            j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar, 0);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, y5);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(a10, rVar, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar, eVar2);
            x3.e eVar3 = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar3);
            }
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar, eVar4);
            rVar.c0(346092326);
            rVar.q(false);
            r8.e eVar5 = this.P;
            if (eVar5 == null) {
                rVar.c0(346396529);
            } else {
                rVar.c0(346396530);
                i2.h.c(this.R, l8.a(j2.h.e, rVar), s2.i.c(71284337, new d(0, eVar5), rVar), rVar, 384);
            }
            rVar.q(false);
            r8.e eVar6 = this.Q;
            if (eVar6 == null) {
                rVar.c0(347174009);
            } else {
                rVar.c0(347174010);
                i2.h.c(this.S, l8.a(j2.h.f5313g, rVar), s2.i.c(705583346, new d(1, eVar6), rVar), rVar, 384);
            }
            rVar.q(false);
            j1.p0 p0Var = new j1.p0(y2.c.f9652d0);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode2 = Long.hashCode(rVar.T);
            k2.o1 m11 = rVar.m();
            y2.r c11 = y2.a.c(rVar, p0Var);
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, eVar);
            k2.s.D(m11, rVar, eVar2);
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode2))) {
                e2.a.s(hashCode2, rVar, hashCode2, eVar3);
            }
            k2.s.D(c11, rVar, eVar4);
            i2.h.c(this.T, l8.a(j2.h.f5309b, rVar), this.U, rVar, 0);
            rVar.q(true);
            rVar.q(true);
        } else {
            rVar.W();
        }
        return c8.a0.f1343a;
    }
}
