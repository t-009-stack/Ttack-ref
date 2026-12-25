package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a6 {

    /* renamed from: a, reason: collision with root package name */
    public static final a6 f4078a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final float f4079b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4080c;

    /* renamed from: d, reason: collision with root package name */
    public static final f3.i f4081d;

    /* JADX WARN: Type inference failed for: r0v0, types: [h2.a6, java.lang.Object] */
    static {
        float f10 = j2.u.f5411o;
        f4079b = f10;
        f4080c = f10;
        f4081d = f3.l.a();
    }

    public static u5 d(k2.r rVar) {
        k0 k0Var = (k0) rVar.k(l0.f4279a);
        u5 u5Var = k0Var.f4202a0;
        if (u5Var == null) {
            long b10 = l0.b(k0Var, j2.u.f5405i);
            j2.f fVar = j2.u.f5399b;
            long b11 = l0.b(k0Var, fVar);
            j2.f fVar2 = j2.u.f5409m;
            long b12 = l0.b(k0Var, fVar2);
            long b13 = l0.b(k0Var, fVar2);
            long b14 = l0.b(k0Var, fVar);
            long k10 = f3.y.k(f3.s.b(j2.u.f5402f, l0.b(k0Var, j2.u.e)), k0Var.f4219p);
            j2.f fVar3 = j2.u.f5400c;
            long b15 = l0.b(k0Var, fVar3);
            float f10 = j2.u.f5401d;
            long b16 = f3.s.b(f10, b15);
            j2.f fVar4 = j2.u.f5403g;
            long b17 = l0.b(k0Var, fVar4);
            float f11 = j2.u.f5404h;
            u5 u5Var2 = new u5(b10, b11, b12, b13, b14, k10, b16, f3.s.b(f11, b17), f3.s.b(f11, l0.b(k0Var, fVar4)), f3.s.b(f10, l0.b(k0Var, fVar3)));
            k0Var.f4202a0 = u5Var2;
            return u5Var2;
        }
        return u5Var;
    }

    public static void e(h3.e eVar, f1.n1 n1Var, long j7, long j9, long j10, float f10, float f11) {
        e3.d dVar;
        long floatToRawIntBits = (Float.floatToRawIntBits(f10) << 32) | (Float.floatToRawIntBits(f10) & 4294967295L);
        long floatToRawIntBits2 = (Float.floatToRawIntBits(f11) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L);
        if (n1Var == f1.n1.P) {
            float intBitsToFloat = Float.intBitsToFloat((int) (j9 >> 32));
            float intBitsToFloat2 = Float.intBitsToFloat((int) (j9 & 4294967295L));
            e3.c a10 = g0.d.a(j7, (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32));
            dVar = new e3.d(a10.f3042a, a10.f3043b, a10.f3044c, a10.f3045d, floatToRawIntBits, floatToRawIntBits, floatToRawIntBits2, floatToRawIntBits2);
        } else {
            float intBitsToFloat3 = Float.intBitsToFloat((int) (j9 >> 32));
            float intBitsToFloat4 = Float.intBitsToFloat((int) (j9 & 4294967295L));
            e3.c a11 = g0.d.a(j7, (Float.floatToRawIntBits(intBitsToFloat4) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat3) << 32));
            dVar = new e3.d(a11.f3042a, a11.f3043b, a11.f3044c, a11.f3045d, floatToRawIntBits, floatToRawIntBits2, floatToRawIntBits2, floatToRawIntBits);
        }
        f3.i iVar = f4081d;
        f3.i.c(iVar, dVar);
        h3.e.S(eVar, iVar, j10, null, 60);
        iVar.f3537a.rewind();
    }

    public final void a(final h1.k kVar, y2.r rVar, final u5 u5Var, final boolean z3, long j7, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        boolean z10;
        final y2.r rVar3;
        final long j9;
        long j10;
        y2.r rVar4;
        long j11;
        long j12;
        rVar2.d0(-290277409);
        if (rVar2.g(kVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i10 | i11 | 48;
        if (rVar2.g(u5Var)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i15 = i14 | i12;
        if (rVar2.h(z3)) {
            i13 = 2048;
        } else {
            i13 = 1024;
        }
        int i16 = i15 | i13 | 24576;
        boolean z11 = false;
        int i17 = 1;
        if ((74899 & i16) != 74898) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i16 & 1, z10)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                rVar4 = rVar;
                j10 = j7;
            } else {
                j10 = k6.f4245c;
                rVar4 = y2.o.f9663a;
            }
            rVar2.r();
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new w2.p();
                rVar2.m0(Q);
            }
            w2.p pVar = (w2.p) Q;
            if ((i16 & 14) == 4) {
                z11 = true;
            }
            Object Q2 = rVar2.Q();
            if (z11 || Q2 == fVar) {
                Q2 = new x(kVar, pVar, null, i17);
                rVar2.m0(Q2);
            }
            k2.s.h(kVar, rVar2, (r8.e) Q2);
            if (!pVar.isEmpty()) {
                float b10 = u4.h.b(j10) / 2;
                float a10 = u4.h.a(j10);
                j11 = (Float.floatToRawIntBits(b10) << 32) | (Float.floatToRawIntBits(a10) & 4294967295L);
            } else {
                j11 = j10;
            }
            j1.d0 d0Var = j1.u1.f5062a;
            y2.r o10 = d1.n.o(j1.u1.n(rVar4, u4.h.b(j11), u4.h.a(j11)), kVar);
            if (z3) {
                j12 = u5Var.f4388a;
            } else {
                j12 = u5Var.f4392f;
            }
            j1.d.g(rVar2, d1.n.f(o10, j12, m5.a(j2.u.f5407k, rVar2)));
            j9 = j10;
            rVar3 = rVar4;
        } else {
            rVar2.W();
            rVar3 = rVar;
            j9 = j7;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(kVar, rVar3, u5Var, z3, j9, i10) { // from class: h2.x5
                public final /* synthetic */ h1.k Q;
                public final /* synthetic */ y2.r R;
                public final /* synthetic */ u5 S;
                public final /* synthetic */ boolean T;
                public final /* synthetic */ long U;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(196609);
                    a6.this.a(this.Q, this.R, this.S, this.T, this.U, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public final void b(final m6 m6Var, y2.r rVar, final boolean z3, final u5 u5Var, r8.e eVar, r8.f fVar, float f10, float f11, k2.r rVar2, final int i10) {
        int i11;
        boolean z10;
        final y2.r rVar3;
        final r8.e eVar2;
        final r8.f fVar2;
        final float f12;
        final float f13;
        boolean z11;
        int i12;
        r8.e eVar3;
        float f14;
        r8.f fVar3;
        y2.r rVar4;
        float f15;
        int i13;
        int i14;
        int i15;
        int i16;
        rVar2.d0(49984771);
        if ((i10 & 6) == 0) {
            if (rVar2.i(m6Var)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i11 = i16 | i10;
        } else {
            i11 = i10;
        }
        int i17 = i11 | 48;
        if ((i10 & 384) == 0) {
            if (rVar2.h(z3)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i17 |= i15;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.g(u5Var)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i17 |= i14;
        }
        if ((i10 & 24576) == 0) {
            i17 |= 8192;
        }
        int i18 = i17 | 14352384;
        if ((100663296 & i10) == 0) {
            if (rVar2.g(this)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i18 |= i13;
        }
        boolean z12 = false;
        if ((38347923 & i18) != 38347922) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i18 & 1, z10)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i12 = i18 & (-57345);
                rVar4 = rVar;
                eVar3 = eVar;
                fVar3 = fVar;
                f15 = f10;
                f14 = f11;
            } else {
                if ((((i18 & 7168) ^ 3072) > 2048 && rVar2.g(u5Var)) || (i18 & 3072) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if ((i18 & 896) == 256) {
                    z12 = true;
                }
                boolean z13 = z11 | z12;
                Object Q = rVar2.Q();
                k2.f fVar4 = k2.m.f5607a;
                if (z13 || Q == fVar4) {
                    Q = new com.oxprobabillity.hardtack.z(u5Var, z3, 2);
                    rVar2.m0(Q);
                }
                r8.e eVar4 = (r8.e) Q;
                i12 = i18 & (-57345);
                Object Q2 = rVar2.Q();
                if (Q2 == fVar4) {
                    Q2 = p0.S;
                    rVar2.m0(Q2);
                }
                float f16 = k6.f4246d;
                eVar3 = eVar4;
                f14 = k6.e;
                fVar3 = (r8.f) Q2;
                rVar4 = y2.o.f9663a;
                f15 = f16;
            }
            rVar2.r();
            int i19 = i12 << 3;
            c(m6Var, rVar4, z3, u5Var, eVar3, fVar3, f15, f14, rVar2, 805306416 | (i12 & 14) | (i19 & 896) | (i19 & 7168) | (57344 & i19) | (3670016 & i19) | (29360128 & i19) | (i19 & 234881024), ((i12 >> 21) & 112) | 6);
            rVar3 = rVar4;
            f13 = f14;
            f12 = f15;
            fVar2 = fVar3;
            eVar2 = eVar3;
        } else {
            rVar2.W();
            rVar3 = rVar;
            eVar2 = eVar;
            fVar2 = fVar;
            f12 = f10;
            f13 = f11;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.w5
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a6.this.b(m6Var, rVar3, z3, u5Var, eVar2, fVar2, f12, f13, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public final void c(final m6 m6Var, final y2.r rVar, final boolean z3, final u5 u5Var, final r8.e eVar, final r8.f fVar, final float f10, final float f11, k2.r rVar2, final int i10, final int i11) {
        int i12;
        float f12;
        int i13;
        boolean z10;
        k2.r rVar3;
        long j7;
        long j9;
        long j10;
        y2.r f13;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        y2.r rVar4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        rVar2.d0(133396521);
        if ((i10 & 6) == 0) {
            if (rVar2.i(m6Var)) {
                i24 = 4;
            } else {
                i24 = 2;
            }
            i12 = i24 | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.d(Float.NaN)) {
                i23 = 32;
            } else {
                i23 = 16;
            }
            i12 |= i23;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.g(rVar)) {
                i22 = 256;
            } else {
                i22 = 128;
            }
            i12 |= i22;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.h(z3)) {
                i21 = 2048;
            } else {
                i21 = 1024;
            }
            i12 |= i21;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.g(u5Var)) {
                i20 = 16384;
            } else {
                i20 = 8192;
            }
            i12 |= i20;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.i(eVar)) {
                i19 = 131072;
            } else {
                i19 = 65536;
            }
            i12 |= i19;
        }
        if ((1572864 & i10) == 0) {
            if (rVar2.i(fVar)) {
                i18 = 1048576;
            } else {
                i18 = 524288;
            }
            i12 |= i18;
        }
        if ((12582912 & i10) == 0) {
            f12 = f10;
            if (rVar2.d(f12)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i12 |= i17;
        } else {
            f12 = f10;
        }
        if ((i10 & 100663296) == 0) {
            if (rVar2.d(f11)) {
                i16 = 67108864;
            } else {
                i16 = 33554432;
            }
            i12 |= i16;
        }
        if ((i10 & 805306368) == 0) {
            if (rVar2.h(false)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i12 |= i15;
        }
        if ((i11 & 6) == 0) {
            if (rVar2.h(false)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i13 = i11 | i14;
        } else {
            i13 = i11;
        }
        if ((i12 & 306783379) == 306783378 && (i13 & 3) == 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (rVar2.T(i12 & 1, z10)) {
            final long a10 = u5Var.a(z3, false);
            long a11 = u5Var.a(z3, true);
            if (z3) {
                j7 = a11;
                j9 = u5Var.e;
            } else {
                j7 = a11;
                j9 = u5Var.f4396j;
            }
            if (z3) {
                j10 = u5Var.f4390c;
            } else {
                j10 = u5Var.f4394h;
            }
            if (m6Var.f4299a0 == f1.n1.P) {
                f13 = j1.u1.c(j1.u1.q(rVar, k6.f4243a), 1.0f);
            } else {
                f13 = j1.u1.f(rVar.e(j1.u1.f5062a), k6.f4243a);
            }
            int i25 = i12 & 112;
            int i26 = i12;
            if (i25 == 32) {
                z11 = true;
            } else {
                z11 = false;
            }
            boolean i27 = z11 | rVar2.i(m6Var);
            Object Q = rVar2.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (i27 || Q == fVar2) {
                Q = new b2.k(14, m6Var);
                rVar2.m0(Q);
            }
            y2.r e = f13.e(v3.x.k(y2.o.f9663a, (r8.f) Q));
            if (i25 == 32) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean i28 = z12 | rVar2.i(m6Var) | rVar2.f(a10) | rVar2.f(j7) | rVar2.f(j9) | rVar2.f(j10);
            if ((i26 & 29360128) == 8388608) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z19 = z13 | i28;
            if ((i26 & 234881024) == 67108864) {
                z14 = true;
            } else {
                z14 = false;
            }
            boolean z20 = z19 | z14;
            if ((i26 & 458752) == 131072) {
                z15 = true;
            } else {
                z15 = false;
            }
            boolean z21 = z20 | z15;
            if ((i26 & 3670016) == 1048576) {
                z16 = true;
            } else {
                z16 = false;
            }
            boolean z22 = z21 | z16;
            if ((i26 & 1879048192) == 536870912) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean z23 = z22 | z17;
            if ((i13 & 14) == 4) {
                z18 = true;
            } else {
                z18 = false;
            }
            boolean z24 = z23 | z18;
            Object Q2 = rVar2.Q();
            if (!z24 && Q2 != fVar2) {
                rVar3 = rVar2;
                rVar4 = e;
            } else {
                final long j11 = j10;
                rVar3 = rVar2;
                final long j12 = j9;
                rVar4 = e;
                final float f14 = f12;
                final long j13 = j7;
                r8.c cVar = new r8.c() { // from class: h2.y5
                    @Override // r8.c
                    public final Object g(Object obj) {
                        float z25;
                        boolean z26;
                        boolean z27;
                        boolean z28;
                        float f15;
                        long c10;
                        boolean z29;
                        float a12;
                        float f16;
                        long j14;
                        int i29;
                        f1.n1 n1Var;
                        float f17;
                        boolean z30;
                        float f18;
                        r8.e eVar2;
                        float f19;
                        float f20;
                        float f21;
                        float f22;
                        int i30;
                        long floatToRawIntBits;
                        int floatToRawIntBits2;
                        long j15;
                        long j16;
                        long floatToRawIntBits3;
                        int floatToRawIntBits4;
                        h3.e eVar3;
                        f1.n1 n1Var2;
                        long floatToRawIntBits5;
                        int floatToRawIntBits6;
                        long j17;
                        float f23;
                        float f24;
                        h3.e eVar4;
                        float f25;
                        f1.n1 n1Var3;
                        float f26;
                        long floatToRawIntBits7;
                        int floatToRawIntBits8;
                        long j18;
                        long floatToRawIntBits9;
                        int floatToRawIntBits10;
                        long j19;
                        long floatToRawIntBits11;
                        int floatToRawIntBits12;
                        long j20;
                        long j21;
                        float z31;
                        float z32;
                        float intBitsToFloat;
                        h3.e eVar5 = (h3.e) obj;
                        boolean b10 = u4.f.b(Float.NaN, Float.NaN);
                        m6 m6Var2 = m6.this;
                        if (b10) {
                            if (m6Var2.f4299a0 == f1.n1.P) {
                                intBitsToFloat = Float.intBitsToFloat((int) (eVar5.c() >> 32));
                            } else {
                                intBitsToFloat = Float.intBitsToFloat((int) (eVar5.c() & 4294967295L));
                            }
                            z25 = intBitsToFloat / 2;
                        } else {
                            z25 = eVar5.z(Float.NaN);
                        }
                        a6 a6Var = a6.f4078a;
                        float[] fArr = m6Var2.U;
                        float c11 = m6Var2.c();
                        float t02 = eVar5.t0(0);
                        float t03 = eVar5.t0(0);
                        float t04 = eVar5.t0(m6Var2.Y.h());
                        float t05 = eVar5.t0(m6Var2.Z.h());
                        float z02 = eVar5.z0(z25);
                        f1.n1 n1Var4 = m6Var2.f4299a0;
                        if (n1Var4 == f1.n1.P) {
                            z26 = true;
                        } else {
                            z26 = false;
                        }
                        if (eVar5.getLayoutDirection() == u4.m.Q) {
                            z27 = true;
                        } else {
                            z27 = false;
                        }
                        if (z27 && !z26) {
                            z28 = true;
                        } else {
                            z28 = false;
                        }
                        float z33 = eVar5.z(z02);
                        if (z26) {
                            f15 = t02;
                            c10 = eVar5.c() & 4294967295L;
                        } else {
                            f15 = t02;
                            c10 = eVar5.c() >> 32;
                        }
                        float intBitsToFloat2 = Float.intBitsToFloat((int) c10);
                        if (s8.j.a(0.0f, d8.l.g0(fArr)) || s8.j.a(0.0f, d8.l.k0(fArr))) {
                        }
                        if (!s8.j.a(c11, d8.l.g0(fArr)) && !s8.j.a(c11, d8.l.k0(fArr))) {
                            z29 = false;
                        } else {
                            z29 = true;
                        }
                        if (fArr.length != 0 && !z29) {
                            a12 = (((intBitsToFloat2 - 0.0f) - (2 * z33)) * c11) + 0.0f + z33;
                        } else {
                            a12 = a1.a.a(intBitsToFloat2, 0.0f, c11, 0.0f);
                        }
                        int length = fArr.length;
                        float z34 = eVar5.z(f11);
                        float f27 = f14;
                        if (u4.f.a(f27, 0) > 0) {
                            if (z26) {
                                eVar5.z(t03);
                                eVar5.z(f27);
                                z31 = eVar5.z(t05) / 2;
                                z32 = eVar5.z(f27);
                            } else {
                                eVar5.z(f15);
                                eVar5.z(f27);
                                z31 = eVar5.z(t04) / 2;
                                z32 = eVar5.z(f27);
                            }
                            f16 = z32 + z31;
                        } else {
                            f16 = 0.0f;
                        }
                        long V = eVar5.V();
                        if (z26) {
                            j14 = V & 4294967295L;
                        } else {
                            j14 = V >> 32;
                        }
                        Float.intBitsToFloat((int) j14);
                        float f28 = (intBitsToFloat2 - f16) - z33;
                        r8.e eVar6 = eVar;
                        if (a12 < f28) {
                            if (z28) {
                                f23 = z33;
                            } else {
                                f23 = z34;
                            }
                            if (z28) {
                                f24 = z34;
                            } else {
                                f24 = z33;
                            }
                            float f29 = a12 + f16;
                            float f30 = intBitsToFloat2 - f29;
                            if (z26) {
                                f26 = 0.0f;
                                n1Var3 = n1Var4;
                                eVar4 = eVar5;
                                f25 = f29;
                                j18 = (Float.floatToRawIntBits(f29) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
                            } else {
                                eVar4 = eVar5;
                                f25 = f29;
                                n1Var3 = n1Var4;
                                f26 = 0.0f;
                                if (z27) {
                                    floatToRawIntBits7 = Float.floatToRawIntBits(0.0f);
                                    floatToRawIntBits8 = Float.floatToRawIntBits(0.0f);
                                } else {
                                    floatToRawIntBits7 = Float.floatToRawIntBits(f25);
                                    floatToRawIntBits8 = Float.floatToRawIntBits(0.0f);
                                }
                                j18 = (floatToRawIntBits7 << 32) | (floatToRawIntBits8 & 4294967295L);
                            }
                            long j22 = j18;
                            if (z26) {
                                j19 = (Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar4.c() >> 32))) << 32) | (Float.floatToRawIntBits(f30) & 4294967295L);
                            } else {
                                if (z27) {
                                    float intBitsToFloat3 = Float.intBitsToFloat((int) (eVar4.c() >> 32)) - f25;
                                    float intBitsToFloat4 = Float.intBitsToFloat((int) (eVar4.c() & 4294967295L));
                                    floatToRawIntBits9 = Float.floatToRawIntBits(intBitsToFloat3);
                                    floatToRawIntBits10 = Float.floatToRawIntBits(intBitsToFloat4);
                                } else {
                                    float intBitsToFloat5 = Float.intBitsToFloat((int) (eVar4.c() & 4294967295L));
                                    floatToRawIntBits9 = Float.floatToRawIntBits(f30);
                                    floatToRawIntBits10 = Float.floatToRawIntBits(intBitsToFloat5);
                                }
                                j19 = (floatToRawIntBits10 & 4294967295L) | (floatToRawIntBits9 << 32);
                            }
                            f18 = f26;
                            f17 = intBitsToFloat2;
                            long j23 = j19;
                            n1Var = n1Var3;
                            z30 = z27;
                            eVar5 = eVar4;
                            i29 = 0;
                            eVar2 = eVar6;
                            a6.e(eVar5, n1Var, j22, j23, a10, f23, f24);
                            if (z26) {
                                j20 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar5.V() >> 32))) << 32;
                                j21 = Float.floatToRawIntBits(f17 - z33) & 4294967295L;
                            } else {
                                if (z30) {
                                    float intBitsToFloat6 = Float.intBitsToFloat((int) (eVar5.V() & 4294967295L));
                                    floatToRawIntBits11 = Float.floatToRawIntBits(z33);
                                    floatToRawIntBits12 = Float.floatToRawIntBits(intBitsToFloat6);
                                } else {
                                    float intBitsToFloat7 = Float.intBitsToFloat((int) (eVar5.V() & 4294967295L));
                                    floatToRawIntBits11 = Float.floatToRawIntBits(f17 - z33);
                                    floatToRawIntBits12 = Float.floatToRawIntBits(intBitsToFloat7);
                                }
                                long j24 = floatToRawIntBits12;
                                j20 = floatToRawIntBits11 << 32;
                                j21 = j24 & 4294967295L;
                            }
                            long j25 = j20 | j21;
                            if (eVar2 != null) {
                                eVar2.e(eVar5, new e3.b(j25));
                            }
                        } else {
                            i29 = 0;
                            n1Var = n1Var4;
                            f17 = intBitsToFloat2;
                            z30 = z27;
                            f18 = 0.0f;
                            eVar2 = eVar6;
                        }
                        float f31 = a12 - f16;
                        if (!z28) {
                            f19 = z33;
                        } else {
                            f19 = z34;
                        }
                        if (z28) {
                            f20 = z33;
                        } else {
                            f20 = z34;
                        }
                        if (z28) {
                            f21 = f31;
                        } else {
                            f21 = f31 - f18;
                        }
                        if (f21 > f19) {
                            if (z26) {
                                floatToRawIntBits3 = Float.floatToRawIntBits(f18);
                                floatToRawIntBits4 = Float.floatToRawIntBits(f18);
                            } else if (z30) {
                                floatToRawIntBits3 = Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar5.c() >> 32)) - f31);
                                floatToRawIntBits4 = Float.floatToRawIntBits(f18);
                            } else {
                                floatToRawIntBits3 = Float.floatToRawIntBits(f18);
                                floatToRawIntBits4 = Float.floatToRawIntBits(f18);
                            }
                            long j26 = (floatToRawIntBits3 << 32) | (floatToRawIntBits4 & 4294967295L);
                            if (z26) {
                                eVar3 = eVar5;
                                n1Var2 = n1Var;
                                j17 = (Float.floatToRawIntBits(f21) & 4294967295L) | (Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar5.c() >> 32))) << 32);
                            } else {
                                eVar3 = eVar5;
                                n1Var2 = n1Var;
                                if (z30) {
                                    float intBitsToFloat8 = Float.intBitsToFloat((int) (eVar3.c() & 4294967295L));
                                    floatToRawIntBits5 = Float.floatToRawIntBits(f31);
                                    floatToRawIntBits6 = Float.floatToRawIntBits(intBitsToFloat8);
                                } else {
                                    float intBitsToFloat9 = Float.intBitsToFloat((int) (eVar3.c() & 4294967295L));
                                    floatToRawIntBits5 = Float.floatToRawIntBits(f21);
                                    floatToRawIntBits6 = Float.floatToRawIntBits(intBitsToFloat9);
                                }
                                j17 = (floatToRawIntBits5 << 32) | (floatToRawIntBits6 & 4294967295L);
                            }
                            long j27 = j17;
                            eVar5 = eVar3;
                            a6.e(eVar5, n1Var2, j26, j27, j13, f19, f20);
                        }
                        float f32 = f18 + z33;
                        float f33 = f17 - z33;
                        float f34 = a12 - f16;
                        float f35 = a12 + f16;
                        int length2 = fArr.length;
                        int i31 = i29;
                        int i32 = i31;
                        while (i32 < length2) {
                            float f36 = fArr[i32];
                            int i33 = i31 + 1;
                            if (eVar2 == null || i31 != fArr.length - 1) {
                                float I = f2.e.I(f32, f33, f36);
                                if (I < f34 || I > f35) {
                                    if (z26) {
                                        floatToRawIntBits = Float.floatToRawIntBits(Float.intBitsToFloat((int) (eVar5.V() >> 32)));
                                        f22 = f34;
                                        i30 = length2;
                                        j15 = Float.floatToRawIntBits(I);
                                    } else {
                                        f22 = f34;
                                        i30 = length2;
                                        if (z30) {
                                            float intBitsToFloat10 = Float.intBitsToFloat((int) (eVar5.c() >> 32)) - I;
                                            float intBitsToFloat11 = Float.intBitsToFloat((int) (eVar5.V() & 4294967295L));
                                            floatToRawIntBits = Float.floatToRawIntBits(intBitsToFloat10);
                                            floatToRawIntBits2 = Float.floatToRawIntBits(intBitsToFloat11);
                                        } else {
                                            float intBitsToFloat12 = Float.intBitsToFloat((int) (eVar5.V() & 4294967295L));
                                            floatToRawIntBits = Float.floatToRawIntBits(I);
                                            floatToRawIntBits2 = Float.floatToRawIntBits(intBitsToFloat12);
                                        }
                                        j15 = floatToRawIntBits2;
                                    }
                                    e3.b bVar = new e3.b((j15 & 4294967295L) | (floatToRawIntBits << 32));
                                    if (I >= f18 && I <= f31) {
                                        j16 = j11;
                                    } else {
                                        j16 = j12;
                                    }
                                    fVar.c(eVar5, bVar, new f3.s(j16));
                                    i32++;
                                    i31 = i33;
                                    f34 = f22;
                                    length2 = i30;
                                }
                            }
                            f22 = f34;
                            i30 = length2;
                            i32++;
                            i31 = i33;
                            f34 = f22;
                            length2 = i30;
                        }
                        return c8.a0.f1343a;
                    }
                };
                rVar3.m0(cVar);
                Q2 = cVar;
            }
            d1.n.a(rVar4, (r8.c) Q2, rVar3, 0);
        } else {
            rVar3 = rVar2;
            rVar3.W();
        }
        k2.t1 u10 = rVar3.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.z5
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    a6.this.c(m6Var, rVar, z3, u5Var, eVar, fVar, f10, f11, (k2.r) obj, k2.s.G(i10 | 1), k2.s.G(i11));
                    return c8.a0.f1343a;
                }
            };
        }
    }
}
