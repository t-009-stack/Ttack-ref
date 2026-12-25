package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class r6 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.c0 f4342a = new k2.c0(new f.c(17));

    public static final void a(y2.r rVar, f3.o0 o0Var, long j7, long j9, float f10, float f11, s2.d dVar, k2.r rVar2, int i10, int i11) {
        long j10;
        float f12;
        float f13;
        if ((i11 & 8) != 0) {
            j10 = l0.a(j7, rVar2);
        } else {
            j10 = j9;
        }
        if ((i11 & 16) != 0) {
            f12 = 0;
        } else {
            f12 = f10;
        }
        if ((i11 & 32) != 0) {
            f13 = 0;
        } else {
            f13 = f11;
        }
        k2.c0 c0Var = f4342a;
        float f14 = ((u4.f) rVar2.k(c0Var)).P + f12;
        k2.s.b(new k2.s1[]{s0.f4347a.a(new f3.s(j10)), c0Var.a(new u4.f(f14))}, s2.i.c(421772006, new o6(rVar, o0Var, j7, f14, null, f13, dVar), rVar2), rVar2, 56);
    }

    public static final void b(boolean z3, r8.a aVar, y2.r rVar, boolean z10, f3.o0 o0Var, long j7, d1.u uVar, s2.d dVar, k2.r rVar2, int i10, int i11) {
        boolean z11;
        d1.u uVar2;
        if ((i11 & 8) != 0) {
            z11 = true;
        } else {
            z11 = z10;
        }
        long a10 = l0.a(j7, rVar2);
        float f10 = 0;
        float f11 = 0;
        if ((i11 & 512) != 0) {
            uVar2 = null;
        } else {
            uVar2 = uVar;
        }
        rVar2.c0(1528143336);
        Object Q = rVar2.Q();
        if (Q == k2.m.f5607a) {
            Q = new h1.k();
            rVar2.m0(Q);
        }
        h1.k kVar = (h1.k) Q;
        rVar2.q(false);
        k2.c0 c0Var = f4342a;
        float f12 = ((u4.f) rVar2.k(c0Var)).P + f10;
        k2.s.b(new k2.s1[]{s0.f4347a.a(new f3.s(a10)), c0Var.a(new u4.f(f12))}, s2.i.c(1508735219, new q6(rVar, o0Var, j7, f12, uVar2, z3, kVar, z11, aVar, f11, dVar), rVar2), rVar2, 56);
    }

    public static final y2.r c(y2.r rVar, f3.o0 o0Var, long j7, d1.u uVar, float f10) {
        f3.o0 o0Var2;
        y2.r rVar2;
        y2.r rVar3 = y2.o.f9663a;
        if (f10 > 0.0f) {
            o0Var2 = o0Var;
            rVar2 = f3.y.o(rVar3, 0.0f, 0.0f, 0.0f, f10, o0Var2, 124895);
        } else {
            o0Var2 = o0Var;
            rVar2 = rVar3;
        }
        y2.r e = rVar.e(rVar2);
        if (uVar != null) {
            rVar3 = new d1.t(uVar.f2601a, uVar.f2602b, o0Var2);
        }
        return c3.h.a(d1.n.f(e.e(rVar3), j7, o0Var2), o0Var2);
    }

    public static final long d(long j7, float f10, k2.r rVar) {
        k0 k0Var = (k0) rVar.k(l0.f4279a);
        boolean booleanValue = ((Boolean) rVar.k(l0.f4280b)).booleanValue();
        long j9 = k0Var.f4219p;
        if (f3.s.c(j7, j9) && booleanValue) {
            if (u4.f.b(f10, 0)) {
                return j9;
            }
            return f3.y.k(f3.s.b(((((float) Math.log(f10 + 1)) * 4.5f) + 2.0f) / 100.0f, k0Var.f4223t), j9);
        }
        return j7;
    }
}
