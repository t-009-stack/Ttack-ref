package h2;

import com.oxprobabillity.hardtack.cc;
import com.oxprobabillity.hardtack.jc;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4169a = 280;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4170b = 560;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4171c = 8;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4172d = 12;
    public static final j1.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public static final j1.j1 f4173f;

    /* renamed from: g, reason: collision with root package name */
    public static final j1.j1 f4174g;

    /* renamed from: h, reason: collision with root package name */
    public static final k2.c0 f4175h;

    static {
        float f10 = 24;
        e = new j1.j1(f10, f10, f10, f10);
        float f11 = 16;
        j1.d.f(0.0f, 0.0f, 0.0f, f11, 7);
        f4173f = j1.d.f(0.0f, 0.0f, 0.0f, f11, 7);
        f4174g = j1.d.f(0.0f, 0.0f, 0.0f, f10, 7);
        f4175h = new k2.c0(new f.c(4));
    }

    public static final void a(final s2.d dVar, y2.r rVar, final r8.e eVar, final r8.e eVar2, final f3.o0 o0Var, final long j7, final float f10, final long j9, final long j10, final long j11, final long j12, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        char c10;
        char c11;
        boolean z3;
        final y2.r rVar3;
        rVar2.d0(1378716401);
        int i19 = i10 | 48;
        if (rVar2.i(null)) {
            i11 = 256;
        } else {
            i11 = 128;
        }
        int i20 = i19 | i11;
        if (rVar2.i(eVar)) {
            i12 = 2048;
        } else {
            i12 = 1024;
        }
        int i21 = i20 | i12;
        if (rVar2.i(eVar2)) {
            i13 = 16384;
        } else {
            i13 = 8192;
        }
        int i22 = i21 | i13;
        if (rVar2.g(o0Var)) {
            i14 = 131072;
        } else {
            i14 = 65536;
        }
        int i23 = i22 | i14;
        if (rVar2.f(j7)) {
            i15 = 1048576;
        } else {
            i15 = 524288;
        }
        int i24 = i23 | i15;
        if (rVar2.d(f10)) {
            i16 = 8388608;
        } else {
            i16 = 4194304;
        }
        int i25 = i24 | i16;
        if (rVar2.f(j9)) {
            i17 = 67108864;
        } else {
            i17 = 33554432;
        }
        int i26 = i25 | i17;
        if (rVar2.f(j10)) {
            i18 = 536870912;
        } else {
            i18 = 268435456;
        }
        int i27 = i26 | i18;
        if (rVar2.f(j11)) {
            c10 = 4;
        } else {
            c10 = 2;
        }
        if (rVar2.f(j12)) {
            c11 = ' ';
        } else {
            c11 = 16;
        }
        int i28 = c10 | c11;
        if ((i27 & 306783379) == 306783378 && (i28 & 19) == 18) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (rVar2.T(i27 & 1, z3)) {
            s2.d c12 = s2.i.c(-652798794, new e(eVar, eVar2, j10, j11, j12, j9, dVar), rVar2);
            int i29 = i27 >> 12;
            int i30 = (i29 & 896) | (i29 & 112) | 12582918 | ((i27 >> 9) & 57344);
            y2.o oVar = y2.o.f9663a;
            r6.a(oVar, o0Var, j7, 0L, f10, 0.0f, c12, rVar2, i30, 104);
            rVar3 = oVar;
        } else {
            rVar2.W();
            rVar3 = rVar;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(rVar3, eVar, eVar2, o0Var, j7, f10, j9, j10, j11, j12, i10) { // from class: h2.c
                public final /* synthetic */ y2.r Q;
                public final /* synthetic */ r8.e R;
                public final /* synthetic */ r8.e S;
                public final /* synthetic */ f3.o0 T;
                public final /* synthetic */ long U;
                public final /* synthetic */ float V;
                public final /* synthetic */ long W;
                public final /* synthetic */ long X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ long Z;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(7);
                    i.a(s2.d.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(float f10, float f11, s2.d dVar, k2.r rVar, int i10) {
        boolean z3;
        rVar.d0(-917637668);
        if ((i10 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i10 & 1, z3)) {
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new jc(f10, f11, 1);
                rVar.m0(Q);
            }
            v3.n0 n0Var = (v3.n0) Q;
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, y2.o.f9663a);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(n0Var, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar);
            }
            k2.s.D(c10, rVar, x3.g.f9319d);
            dVar.e(rVar, 6);
            rVar.q(true);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new cc(f10, f11, dVar, i10, 1);
        }
    }

    public static final void c(r8.a aVar, s2.d dVar, y2.r rVar, r8.e eVar, r8.e eVar2, r8.e eVar3, f3.o0 o0Var, long j7, long j9, long j10, long j11, float f10, y4.t tVar, k2.r rVar2, int i10, int i11) {
        int i12;
        s2.d dVar2;
        r8.e eVar4;
        int i13;
        rVar2.d0(-867616355);
        if ((i10 & 6) == 0) {
            i12 = (rVar2.i(aVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            dVar2 = dVar;
            i12 |= rVar2.i(dVar2) ? 32 : 16;
        } else {
            dVar2 = dVar;
        }
        if ((i10 & 384) == 0) {
            i12 |= rVar2.g(rVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            eVar4 = eVar;
            i12 |= rVar2.i(eVar4) ? 2048 : 1024;
        } else {
            eVar4 = eVar;
        }
        if ((i10 & 24576) == 0) {
            i12 |= rVar2.i(null) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i12 |= rVar2.i(eVar2) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= rVar2.i(eVar3) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= rVar2.g(o0Var) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= rVar2.f(j7) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= rVar2.f(j9) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (rVar2.f(j10) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= rVar2.f(j11) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= rVar2.d(f10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= rVar2.g(tVar) ? 2048 : 1024;
        }
        int i14 = i13;
        if (rVar2.T(i12 & 1, ((i12 & 306783379) == 306783378 && (i14 & 1171) == 1170) ? false : true)) {
            d(aVar, rVar, tVar, s2.i.c(527420759, new h(eVar2, eVar3, o0Var, j7, f10, j9, j10, j11, eVar4, dVar2), rVar2), rVar2, (i12 & 14) | 3072 | ((i12 >> 3) & 112) | ((i14 >> 3) & 896));
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b(aVar, dVar, rVar, eVar, eVar2, eVar3, o0Var, j7, j9, j10, j11, f10, tVar, i10, i11, 0);
        }
    }

    public static final void d(r8.a aVar, y2.r rVar, y4.t tVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        int i15;
        rVar2.d0(24925658);
        if ((i10 & 6) == 0) {
            if (rVar2.i(aVar)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i11 = i15 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
                i14 = 32;
            } else {
                i14 = 16;
            }
            i11 |= i14;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.g(tVar)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i11 |= i13;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.i(dVar)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i11 |= i12;
        }
        if ((i11 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            ((t2) rVar2.k(f4175h)).a(new b1.e2(aVar, rVar, tVar, dVar), rVar2, 0);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.z3(aVar, rVar, tVar, dVar, i10);
        }
    }
}
