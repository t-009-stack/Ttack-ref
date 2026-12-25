package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    public static final y4.z f4318a = new y4.z(14, true);

    public static final void a(final boolean z3, final r8.a aVar, y2.r rVar, long j7, d1.t1 t1Var, y4.z zVar, final f3.o0 o0Var, final long j9, float f10, float f11, final s2.d dVar, k2.r rVar2, final int i10) {
        int i11;
        r8.a aVar2;
        boolean z10;
        final y2.r rVar3;
        final long j10;
        final d1.t1 t1Var2;
        final y4.z zVar2;
        final float f12;
        final float f13;
        int i12;
        float f14;
        d1.t1 t1Var3;
        float f15;
        long j11;
        y4.z zVar3;
        y2.r rVar4;
        long j12;
        boolean z11;
        k2.z0 z0Var;
        long j13;
        long j14;
        int i13;
        int i14;
        int i15;
        int i16;
        rVar2.d0(1725609375);
        if ((i10 & 6) == 0) {
            if (rVar2.h(z3)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i11 = i16 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            aVar2 = aVar;
            if (rVar2.i(aVar2)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i11 |= i15;
        } else {
            aVar2 = aVar;
        }
        int i17 = i11 | 3456;
        if ((i10 & 24576) == 0) {
            i17 = i11 | 11648;
        }
        int i18 = 196608 | i17;
        if ((1572864 & i10) == 0) {
            if (rVar2.g(o0Var)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i18 |= i14;
        }
        if ((12582912 & i10) == 0) {
            if (rVar2.f(j9)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i18 |= i13;
        }
        int i19 = i18 | 905969664;
        if ((306783379 & i19) == 306783378) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (rVar2.T(i19 & 1, z10)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i12 = i19 & (-57345);
                rVar4 = rVar;
                j11 = j7;
                t1Var3 = t1Var;
                zVar3 = zVar;
                f14 = f10;
                f15 = f11;
            } else {
                long floatToRawIntBits = (Float.floatToRawIntBits(r3) & 4294967295L) | (Float.floatToRawIntBits(0) << 32);
                d1.t1 q8 = d1.n.q(rVar2);
                i12 = i19 & (-57345);
                float f16 = j3.f4192a;
                float f17 = j3.f4193b;
                y2.o oVar = y2.o.f9663a;
                f14 = f16;
                t1Var3 = q8;
                f15 = f17;
                j11 = floatToRawIntBits;
                zVar3 = f4318a;
                rVar4 = oVar;
            }
            rVar2.r();
            Object Q = rVar2.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = new b1.p0(Boolean.FALSE);
                rVar2.m0(Q);
            }
            b1.p0 p0Var = (b1.p0) Q;
            p0Var.f656c.setValue(Boolean.valueOf(z3));
            if (!((Boolean) p0Var.f655b.getValue()).booleanValue() && !((Boolean) p0Var.f656c.getValue()).booleanValue()) {
                rVar2.c0(1166965571);
                rVar2.q(false);
                j14 = j11;
            } else {
                rVar2.c0(1165905588);
                Object Q2 = rVar2.Q();
                if (Q2 == obj) {
                    j12 = j11;
                    Q2 = k2.s.x(new f3.r0(f3.r0.f3579b));
                    rVar2.m0(Q2);
                } else {
                    j12 = j11;
                }
                k2.z0 z0Var2 = (k2.z0) Q2;
                u4.c cVar = (u4.c) rVar2.k(y3.e1.f9699h);
                if ((i12 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                boolean g5 = z11 | rVar2.g(cVar);
                Object Q3 = rVar2.Q();
                if (!g5 && Q3 != obj) {
                    z0Var = z0Var2;
                    j13 = j12;
                } else {
                    com.oxprobabillity.hardtack.u3 u3Var = new com.oxprobabillity.hardtack.u3(z0Var2, 4);
                    z0Var = z0Var2;
                    j13 = j12;
                    Q3 = new i2.g0(j13, cVar, u3Var);
                    rVar2.m0(Q3);
                }
                j14 = j13;
                y4.l.a((i2.g0) Q3, aVar2, zVar3, s2.i.c(-917492520, new o(rVar4, p0Var, z0Var, t1Var3, o0Var, j9, f14, f15, dVar), rVar2), rVar2, (i12 & 112) | 3072 | ((i12 >> 9) & 896), 0);
                rVar2.q(false);
            }
            j10 = j14;
            rVar3 = rVar4;
            t1Var2 = t1Var3;
            f12 = f14;
            f13 = f15;
            zVar2 = zVar3;
        } else {
            rVar2.W();
            rVar3 = rVar;
            j10 = j7;
            t1Var2 = t1Var;
            zVar2 = zVar;
            f12 = f10;
            f13 = f11;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.m
                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int G = k2.s.G(i10 | 1);
                    p.a(z3, aVar, rVar3, j10, t1Var2, zVar2, o0Var, j9, f12, f13, dVar, (k2.r) obj2, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(final s2.d dVar, final r8.a aVar, y2.r rVar, final r8.e eVar, final boolean z3, k3 k3Var, j1.j1 j1Var, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        boolean z10;
        final y2.r rVar3;
        final k3 k3Var2;
        final j1.j1 j1Var2;
        int i14;
        int i15;
        k3 k3Var3;
        int i16;
        j1.j1 j1Var3;
        y2.r rVar4;
        k3 k3Var4;
        rVar2.d0(-532959117);
        if (rVar2.i(aVar)) {
            i11 = 32;
        } else {
            i11 = 16;
        }
        int i17 = i10 | i11 | 384;
        if (rVar2.i(eVar)) {
            i12 = 2048;
        } else {
            i12 = 1024;
        }
        int i18 = i17 | i12 | 24576;
        if (rVar2.h(z3)) {
            i13 = 131072;
        } else {
            i13 = 65536;
        }
        int i19 = i18 | i13 | 113770496;
        if ((38347923 & i19) != 38347922) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i19 & 1, z10)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i16 = i19 & (-3670017);
                rVar4 = rVar;
                k3Var4 = k3Var;
                j1Var3 = j1Var;
            } else {
                float f10 = j3.f4192a;
                k0 k0Var = (k0) rVar2.k(l0.f4279a);
                k3 k3Var5 = k0Var.Z;
                if (k3Var5 == null) {
                    i15 = -3670017;
                    i14 = i19;
                    k3Var3 = new k3(l0.b(k0Var, j2.k.f5325g), l0.b(k0Var, j2.k.f5326h), l0.b(k0Var, j2.k.f5328j), f3.s.b(j2.k.f5321b, l0.b(k0Var, j2.k.f5320a)), f3.s.b(j2.k.f5323d, l0.b(k0Var, j2.k.f5322c)), f3.s.b(j2.k.f5324f, l0.b(k0Var, j2.k.e)));
                    k0Var.Z = k3Var3;
                } else {
                    i14 = i19;
                    i15 = -3670017;
                    k3Var3 = k3Var5;
                }
                i16 = i14 & i15;
                j1Var3 = j3.f4194c;
                rVar4 = y2.o.f9663a;
                k3Var4 = k3Var3;
            }
            rVar2.r();
            o3.b(dVar, aVar, rVar4, eVar, z3, k3Var4, j1Var3, rVar2, 268435454 & i16);
            rVar3 = rVar4;
            k3Var2 = k3Var4;
            j1Var2 = j1Var3;
        } else {
            rVar2.W();
            rVar3 = rVar;
            k3Var2 = k3Var;
            j1Var2 = j1Var;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(aVar, rVar3, eVar, z3, k3Var2, j1Var2, i10) { // from class: h2.n
                public final /* synthetic */ r8.a Q;
                public final /* synthetic */ y2.r R;
                public final /* synthetic */ r8.e S;
                public final /* synthetic */ boolean T;
                public final /* synthetic */ k3 U;
                public final /* synthetic */ j1.j1 V;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(7);
                    p.b(s2.d.this, this.Q, this.R, this.S, this.T, this.U, this.V, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }
}
