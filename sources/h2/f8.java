package h2;

import com.oxprobabillity.hardtack.zn;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class f8 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4137a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4138b = 24;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4139c = 40;

    /* renamed from: d, reason: collision with root package name */
    public static final j1.j1 f4140d;

    static {
        float f10 = 4;
        f4137a = f10;
        float f11 = 8;
        f4140d = new j1.j1(f11, f10, f11, f10);
    }

    public static final void a(final h8 h8Var, y2.r rVar, float f10, f3.o0 o0Var, long j7, long j9, float f11, float f12, final s2.d dVar, k2.r rVar2, final int i10) {
        int i11;
        boolean z3;
        y2.r rVar3;
        final float f13;
        final f3.o0 o0Var2;
        final long j10;
        final long j11;
        final float f14;
        final float f15;
        float f16;
        long c10;
        int i12;
        long j12;
        float f17;
        f3.o0 o0Var3;
        float f18;
        int i13;
        boolean i14;
        int i15;
        rVar2.d0(-343758958);
        if ((i10 & 6) == 0) {
            if ((i10 & 8) == 0) {
                i14 = rVar2.g(h8Var);
            } else {
                i14 = rVar2.i(h8Var);
            }
            if (i14) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        int i16 = i11 | 3504;
        if ((i10 & 24576) == 0) {
            i16 = i11 | 11696;
        }
        if ((196608 & i10) == 0) {
            i16 |= 65536;
        }
        if ((1572864 & i10) == 0) {
            i16 |= 524288;
        }
        int i17 = 113246208 | i16;
        if ((805306368 & i10) == 0) {
            if (rVar2.i(dVar)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i17 |= i13;
        }
        if ((306783379 & i17) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i17 & 1, z3)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i12 = i17 & (-4186113);
                rVar3 = rVar;
                f16 = f10;
                o0Var3 = o0Var;
                c10 = j7;
                j12 = j9;
                f17 = f11;
                f18 = f12;
            } else {
                f16 = c8.f4110a;
                f3.o0 a10 = m5.a(j2.q.f5383b, rVar2);
                c10 = l0.c(j2.q.f5384c, rVar2);
                long c11 = l0.c(j2.q.f5382a, rVar2);
                i12 = i17 & (-4186113);
                rVar3 = y2.o.f9663a;
                j12 = c11;
                f17 = 0;
                o0Var3 = a10;
                f18 = 0;
            }
            rVar2.r();
            rVar2.c0(-1719831991);
            rVar2.q(false);
            int i18 = i12 >> 9;
            r6.a(rVar3, o0Var3, j12, 0L, f17, f18, s2.i.c(-1573998995, new e8(f16, c10, dVar), rVar2), rVar2, (57344 & i18) | 12582912 | (i18 & 458752), 72);
            f13 = f16;
            j10 = c10;
            o0Var2 = o0Var3;
            j11 = j12;
            f14 = f17;
            f15 = f18;
        } else {
            rVar2.W();
            rVar3 = rVar;
            f13 = f10;
            o0Var2 = o0Var;
            j10 = j7;
            j11 = j9;
            f14 = f11;
            f15 = f12;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            final y2.r rVar4 = rVar3;
            u10.f5679d = new r8.e() { // from class: h2.d8
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    f8.a(h8.this, rVar4, f13, o0Var2, j10, j11, f14, f15, dVar, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(y4.y yVar, s2.d dVar, j8 j8Var, y2.r rVar, boolean z3, s2.d dVar2, k2.r rVar2, int i10) {
        int i11;
        boolean z10;
        y2.r rVar3;
        boolean z11;
        int i12;
        boolean i13;
        int i14;
        int i15;
        int i16;
        rVar2.d0(-293753984);
        if ((i10 & 6) == 0) {
            if (rVar2.g(yVar)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i11 = i16 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(dVar)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i11 |= i15;
        }
        if ((i10 & 384) == 0) {
            if ((i10 & 512) == 0) {
                i13 = rVar2.g(j8Var);
            } else {
                i13 = rVar2.i(j8Var);
            }
            if (i13) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i11 |= i14;
        }
        int i17 = i11 | 14380032;
        if ((100663296 & i10) == 0) {
            if (rVar2.i(dVar2)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i17 |= i12;
        }
        if ((38347923 & i17) != 38347922) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i17 & 1, z10)) {
            b1.s1 d10 = b1.x1.d(j8Var.f4199b, "tooltip transition", rVar2, 48);
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = k2.s.x(null);
                rVar2.m0(Q);
            }
            k2.z0 z0Var = (k2.z0) Q;
            Object Q2 = rVar2.Q();
            if (Q2 == fVar) {
                new zn(z0Var, 4);
                Q2 = new Object();
                rVar2.m0(Q2);
            }
            i2.h.a(yVar, s2.i.c(-527401546, new e1(d10, dVar, (h8) Q2), rVar2), j8Var, s2.i.c(-23901870, new b0(6, z0Var, dVar2), rVar2), rVar2, (i17 & 14) | 100663344 | (i17 & 896) | (i17 & 7168) | (57344 & i17) | (458752 & i17) | (3670016 & i17) | (i17 & 29360128));
            rVar3 = y2.o.f9663a;
            z11 = true;
        } else {
            rVar2.W();
            rVar3 = rVar;
            z11 = z3;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new e1.f(yVar, dVar, j8Var, rVar3, z11, dVar2, i10);
        }
    }

    public static final j8 c(k2.r rVar) {
        d1.k1 k1Var = i2.q.f4620a;
        boolean h6 = rVar.h(false) | rVar.g(k1Var);
        Object Q = rVar.Q();
        if (h6 || Q == k2.m.f5607a) {
            Q = new j8(k1Var);
            rVar.m0(Q);
        }
        return (j8) Q;
    }
}
