package h2;

import com.oxprobabillity.hardtack.cm;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e5 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4126a = j2.c.f5201a;

    /* renamed from: b, reason: collision with root package name */
    public static final b1.u f4127b = j2.n.f5331b;

    public static final void a(final y2.r rVar, final long j7, final float f10, long j9, int i10, float f11, k2.r rVar2, final int i11) {
        int i12;
        boolean z3;
        final long j10;
        final int i13;
        final float f12;
        long j11;
        int i14;
        float f13;
        int i15;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        final long j12;
        final float f14;
        int i16;
        int i17;
        int i18;
        rVar2.d0(333154241);
        if ((i11 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i12 = i18 | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            if (rVar2.f(j7)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i12 |= i17;
        }
        if ((i11 & 384) == 0) {
            if (rVar2.d(f10)) {
                i16 = 256;
            } else {
                i16 = 128;
            }
            i12 |= i16;
        }
        if ((i11 & 3072) == 0) {
            i12 |= 1024;
        }
        int i19 = i12 | 221184;
        if ((74899 & i19) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i19 & 1, z3)) {
            rVar2.Y();
            if ((i11 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i14 = i19 & (-7169);
                j11 = j9;
                i15 = i10;
                f13 = f11;
            } else {
                int i20 = b5.f4091a;
                j11 = f3.s.f3585f;
                i14 = i19 & (-7169);
                int i21 = b5.f4091a;
                f13 = b5.f4092b;
                i15 = i21;
            }
            rVar2.r();
            final h3.i iVar = new h3.i(((u4.c) rVar2.k(y3.e1.f9699h)).z(f10), 0.0f, i15, 0, null, 26);
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = new b1.j0();
                rVar2.m0(Q);
            }
            b1.j0 j0Var = (b1.j0) Q;
            j0Var.a(0, rVar2);
            final b1.h0 g5 = b1.e.g(j0Var, 0.0f, 1080.0f, b1.e.n(b1.e.p(6000, 2, b1.a0.f562b)), rVar2);
            z zVar = new z(9);
            b1.n0 n0Var = new b1.n0();
            zVar.g(n0Var);
            final b1.h0 g10 = b1.e.g(j0Var, 0.0f, 360.0f, b1.e.n(new b1.o0(n0Var)), rVar2);
            b1.n0 n0Var2 = new b1.n0();
            float f15 = f13;
            n0Var2.f644a = 6000;
            n0Var2.a(Float.valueOf(0.87f), 3000).f643b = f4127b;
            n0Var2.a(Float.valueOf(0.1f), 6000);
            final b1.h0 g11 = b1.e.g(j0Var, 0.1f, 0.87f, b1.e.n(new b1.o0(n0Var2)), rVar2);
            y2.r m10 = j1.u1.m(f4.p.b(rVar, true, new cm(19)), f4126a);
            boolean g12 = rVar2.g(g11);
            if ((57344 & i14) == 16384) {
                z10 = true;
            } else {
                z10 = false;
            }
            boolean z14 = g12 | z10;
            if ((458752 & i14) == 131072) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean z15 = z14 | z11;
            if ((i14 & 896) == 256) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean g13 = z15 | z12 | rVar2.g(g5) | rVar2.g(g10) | rVar2.f(j11) | rVar2.i(iVar);
            if ((((i14 & 112) ^ 48) > 32 && rVar2.f(j7)) || (i14 & 48) == 32) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z16 = g13 | z13;
            Object Q2 = rVar2.Q();
            if (!z16 && Q2 != obj) {
                f14 = f15;
                j12 = j11;
            } else {
                j12 = j11;
                f14 = f15;
                final int i22 = i15;
                Object obj2 = new r8.c() { // from class: h2.c5
                    @Override // r8.c
                    public final Object g(Object obj3) {
                        long j13 = j12;
                        h3.i iVar2 = iVar;
                        long j14 = j7;
                        h3.e eVar = (h3.e) obj3;
                        float floatValue = ((Number) g11.getValue()).floatValue() * 360.0f;
                        int i23 = i22;
                        float f16 = f14;
                        if (i23 != 0 && Float.intBitsToFloat((int) (eVar.c() & 4294967295L)) <= Float.intBitsToFloat((int) (eVar.c() >> 32))) {
                            f16 += f10;
                        }
                        float z02 = (f16 / ((float) (eVar.z0(Float.intBitsToFloat((int) (eVar.c() >> 32))) * 3.141592653589793d))) * 360.0f;
                        float floatValue2 = ((Number) g10.getValue()).floatValue() + ((Number) g5.getValue()).floatValue();
                        long V = eVar.V();
                        a8.u0 G = eVar.G();
                        long u10 = G.u();
                        G.n().m();
                        try {
                            ((h3.c) G.R).s(floatValue2, V);
                            e5.b(eVar, Math.min(floatValue, z02) + floatValue, (360.0f - floatValue) - (Math.min(floatValue, z02) * 2), j13, iVar2);
                            e5.b(eVar, 0.0f, floatValue, j14, iVar2);
                            a1.a.s(G, u10);
                            return c8.a0.f1343a;
                        } catch (Throwable th) {
                            a1.a.s(G, u10);
                            throw th;
                        }
                    }
                };
                rVar2.m0(obj2);
                Q2 = obj2;
            }
            d1.n.a(m10, (r8.c) Q2, rVar2, 0);
            f12 = f14;
            j10 = j12;
            i13 = i15;
        } else {
            rVar2.W();
            j10 = j9;
            i13 = i10;
            f12 = f11;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.d5
                @Override // r8.e
                public final Object e(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    e5.a(y2.r.this, j7, f10, j10, i13, f12, (k2.r) obj3, k2.s.G(i11 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(h3.e eVar, float f10, float f11, long j7, h3.i iVar) {
        float f12 = 2;
        float intBitsToFloat = Float.intBitsToFloat((int) (eVar.c() >> 32)) - (f12 * (iVar.f4496a / f12));
        eVar.n0(j7, f10, f11, (Float.floatToRawIntBits(r0) << 32) | (Float.floatToRawIntBits(r0) & 4294967295L), (Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L), iVar);
    }
}
