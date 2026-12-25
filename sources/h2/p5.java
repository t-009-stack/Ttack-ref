package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class p5 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4320a = 22;

    /* renamed from: b, reason: collision with root package name */
    public static final b1.y1 f4321b = b1.e.p(300, 2, b1.a0.f561a);

    public static final void a(s2.d dVar, k2.r rVar, int i10) {
        boolean z3;
        s2.d dVar2;
        k2.r rVar2;
        rVar.d0(1033612924);
        if ((i10 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            String l10 = i2.h.l(2131623982, rVar);
            j1.p0 p0Var = new j1.p0(y2.c.f9651c0);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, p0Var);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar);
            }
            k2.s.D(c10, rVar, x3.g.f9319d);
            dVar2 = dVar;
            rVar2 = rVar;
            f8.b(c8.a(rVar), s2.i.c(2059851063, new i2(l10, 1), rVar), f8.c(rVar), null, false, dVar2, rVar2, 100663344);
            rVar2.q(true);
        } else {
            dVar2 = dVar;
            rVar2 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.u4(dVar2, i10, 4);
        }
    }
}
