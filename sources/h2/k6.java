package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class k6 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4243a = j2.u.f5410n;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4244b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f4245c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4246d;
    public static final float e;

    /* renamed from: f, reason: collision with root package name */
    public static final v3.q1 f4247f;

    /* JADX WARN: Type inference failed for: r0v5, types: [v3.a, v3.q1] */
    static {
        float f10 = j2.u.f5408l;
        f4244b = f10;
        float f11 = j2.u.f5406j;
        f4245c = f2.g.b(f10, f11);
        f2.g.b(f11, f10);
        f4246d = j2.u.f5398a;
        e = 2;
        f4247f = new v3.a(e6.W);
    }

    public static final void a(final float f10, final r8.c cVar, final y2.r rVar, final boolean z3, u5 u5Var, final h1.k kVar, final int i10, final s2.d dVar, final s2.d dVar2, final x8.a aVar, k2.r rVar2, final int i11, final int i12) {
        int i13;
        u5 u5Var2;
        s2.d dVar3;
        int i14;
        boolean z10;
        boolean z11;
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
        int i25;
        rVar2.d0(985901935);
        if ((i11 & 6) == 0) {
            if (rVar2.d(f10)) {
                i25 = 4;
            } else {
                i25 = 2;
            }
            i13 = i25 | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            if (rVar2.i(cVar)) {
                i24 = 32;
            } else {
                i24 = 16;
            }
            i13 |= i24;
        }
        if ((i11 & 384) == 0) {
            if (rVar2.g(rVar)) {
                i23 = 256;
            } else {
                i23 = 128;
            }
            i13 |= i23;
        }
        if ((i11 & 3072) == 0) {
            if (rVar2.h(z3)) {
                i22 = 2048;
            } else {
                i22 = 1024;
            }
            i13 |= i22;
        }
        if ((i11 & 24576) == 0) {
            if (rVar2.i(null)) {
                i21 = 16384;
            } else {
                i21 = 8192;
            }
            i13 |= i21;
        }
        if ((196608 & i11) == 0) {
            u5Var2 = u5Var;
            if (rVar2.g(u5Var2)) {
                i20 = 131072;
            } else {
                i20 = 65536;
            }
            i13 |= i20;
        } else {
            u5Var2 = u5Var;
        }
        if ((1572864 & i11) == 0) {
            if (rVar2.g(kVar)) {
                i19 = 1048576;
            } else {
                i19 = 524288;
            }
            i13 |= i19;
        }
        if ((12582912 & i11) == 0) {
            if (rVar2.e(i10)) {
                i18 = 8388608;
            } else {
                i18 = 4194304;
            }
            i13 |= i18;
        }
        if ((100663296 & i11) == 0) {
            dVar3 = dVar;
            if (rVar2.i(dVar3)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i13 |= i17;
        } else {
            dVar3 = dVar;
        }
        if ((805306368 & i11) == 0) {
            if (rVar2.i(dVar2)) {
                i16 = 536870912;
            } else {
                i16 = 268435456;
            }
            i13 |= i16;
        }
        if ((i12 & 6) == 0) {
            if (rVar2.g(aVar)) {
                i15 = 4;
            } else {
                i15 = 2;
            }
            i14 = i12 | i15;
        } else {
            i14 = i12;
        }
        boolean z12 = false;
        if ((i13 & 306783379) == 306783378 && (i14 & 3) == 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (rVar2.T(i13 & 1, z10)) {
            rVar2.Y();
            if ((i11 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
            }
            rVar2.r();
            if ((29360128 & i13) == 8388608) {
                z11 = true;
            } else {
                z11 = false;
            }
            if ((((i14 & 14) ^ 6) > 4 && rVar2.g(aVar)) || (i14 & 6) == 4) {
                z12 = true;
            }
            boolean z13 = z11 | z12;
            Object Q = rVar2.Q();
            if (z13 || Q == k2.m.f5607a) {
                Q = new m6(f10, i10, aVar);
                rVar2.m0(Q);
            }
            m6 m6Var = (m6) Q;
            m6Var.getClass();
            m6Var.S = cVar;
            m6Var.d(f10);
            int i26 = ((i13 >> 3) & 1008) | ((i13 >> 6) & 57344);
            int i27 = i13 >> 9;
            c(m6Var, rVar, z3, null, kVar, dVar3, dVar2, rVar2, i26 | (458752 & i27) | (i27 & 3670016));
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            final u5 u5Var3 = u5Var2;
            u10.f5679d = new r8.e() { // from class: h2.c6
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    k6.a(f10, cVar, rVar, z3, u5Var3, kVar, i10, dVar, dVar2, aVar, (k2.r) obj, k2.s.G(i11 | 1), k2.s.G(i12));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(final float f10, final r8.c cVar, final y2.r rVar, final boolean z3, final x8.a aVar, final int i10, u5 u5Var, h1.k kVar, k2.r rVar2, final int i11) {
        int i12;
        r8.c cVar2;
        int i13;
        boolean z10;
        final u5 u5Var2;
        final h1.k kVar2;
        u5 d10;
        int i14;
        h1.k kVar3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        rVar2.d0(-202044027);
        if ((i11 & 6) == 0) {
            if (rVar2.d(f10)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i12 = i19 | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            cVar2 = cVar;
            if (rVar2.i(cVar2)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i12 |= i18;
        } else {
            cVar2 = cVar;
        }
        if (rVar2.g(rVar)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i20 = i12 | i13;
        if ((i11 & 3072) == 0) {
            if (rVar2.h(z3)) {
                i17 = 2048;
            } else {
                i17 = 1024;
            }
            i20 |= i17;
        }
        if ((i11 & 24576) == 0) {
            if (rVar2.g(aVar)) {
                i16 = 16384;
            } else {
                i16 = 8192;
            }
            i20 |= i16;
        }
        if ((196608 & i11) == 0) {
            if (rVar2.e(i10)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i20 |= i15;
        }
        int i21 = i20 | 106430464;
        int i22 = 0;
        if ((38347923 & i21) != 38347922) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i21 & 1, z10)) {
            rVar2.Y();
            if ((i11 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i14 = i21 & (-29360129);
                d10 = u5Var;
                kVar3 = kVar;
            } else {
                a6 a6Var = a6.f4078a;
                d10 = a6.d(rVar2);
                i14 = i21 & (-29360129);
                Object Q = rVar2.Q();
                if (Q == k2.m.f5607a) {
                    Q = new h1.k();
                    rVar2.m0(Q);
                }
                kVar3 = (h1.k) Q;
            }
            rVar2.r();
            a(f10, cVar2, rVar, z3, d10, kVar3, i10, s2.i.c(308249025, new f6(i22, kVar3, d10, z3), rVar2), s2.i.c(-1843234110, new p2(z3, d10), rVar2), aVar, rVar2, (i14 & 14) | 905969664 | (i14 & 112) | (i14 & 896) | (i14 & 7168) | 1597440 | (29360128 & (i14 << 6)), (i14 >> 12) & 14);
            u5Var2 = d10;
            kVar2 = kVar3;
        } else {
            rVar2.W();
            u5Var2 = u5Var;
            kVar2 = kVar;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.b6
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    k6.b(f10, cVar, rVar, z3, aVar, i10, u5Var2, kVar2, (k2.r) obj, k2.s.G(i11 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void c(m6 m6Var, y2.r rVar, boolean z3, u5 u5Var, h1.k kVar, s2.d dVar, s2.d dVar2, k2.r rVar2, int i10) {
        int i11;
        boolean z10;
        u5 u5Var2;
        int i12;
        u5 d10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        rVar2.d0(409861960);
        if ((i10 & 6) == 0) {
            if (rVar2.i(m6Var)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i11 = i18 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i11 |= i17;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.h(z3)) {
                i16 = 256;
            } else {
                i16 = 128;
            }
            i11 |= i16;
        }
        if ((i10 & 3072) == 0) {
            i11 |= 1024;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.g(kVar)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i11 |= i15;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.i(dVar)) {
                i14 = 131072;
            } else {
                i14 = 65536;
            }
            i11 |= i14;
        }
        if ((1572864 & i10) == 0) {
            if (rVar2.i(dVar2)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i11 |= i13;
        }
        if ((599187 & i11) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i11 & 1, z10)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
                i12 = i11 & (-7169);
                d10 = u5Var;
            } else {
                a6 a6Var = a6.f4078a;
                i12 = i11 & (-7169);
                d10 = a6.d(rVar2);
            }
            rVar2.r();
            if (m6Var.P >= 0) {
                int i19 = i12 >> 3;
                d(rVar, m6Var, z3, kVar, dVar, dVar2, rVar2, (i12 & 896) | (i19 & 14) | ((i12 << 3) & 112) | (i19 & 7168) | (57344 & i19) | (i19 & 458752));
                u5Var2 = d10;
            } else {
                throw new IllegalArgumentException("steps should be >= 0");
            }
        } else {
            rVar2.W();
            u5Var2 = u5Var;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a0(m6Var, rVar, z3, u5Var2, kVar, dVar, dVar2, i10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void d(y2.r rVar, m6 m6Var, boolean z3, h1.k kVar, s2.d dVar, s2.d dVar2, k2.r rVar2, int i10) {
        int i11;
        boolean z10;
        s2.d dVar3;
        m6 m6Var2;
        boolean z11;
        y2.r rVar3;
        y2.r u10;
        y2.r rVar4;
        boolean z12;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        s2.d dVar4 = dVar2;
        k2.f1 f1Var = m6Var.R;
        x8.a aVar = m6Var.Q;
        rVar2.d0(898172835);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i11 = i17 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(m6Var)) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i11 |= i16;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.h(z3)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i11 |= i15;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.g(kVar)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i11 |= i14;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.i(dVar)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i11 |= i13;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.i(dVar4)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i11 |= i12;
        }
        int i18 = i11;
        boolean z13 = false;
        if ((i18 & 74899) != 74898) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i18 & 1, z10)) {
            if (rVar2.k(y3.e1.f9705n) == u4.m.Q) {
                z11 = true;
            } else {
                z11 = false;
            }
            m6Var.X = z11;
            f1.n1 n1Var = m6Var.f4299a0;
            if (n1Var == f1.n1.Q && z11) {
                z13 = true;
            }
            y2.o oVar = y2.o.f9663a;
            if (z3) {
                a2.d dVar5 = new a2.d(5, m6Var);
                r3.l lVar = r3.h0.f7895a;
                rVar3 = new r3.g0(m6Var, kVar, dVar5, 4);
            } else {
                rVar3 = oVar;
            }
            f1.n1 n1Var2 = m6Var.f4299a0;
            boolean booleanValue = ((Boolean) m6Var.f4300b0.getValue()).booleanValue();
            boolean i19 = rVar2.i(m6Var);
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (i19 || Q == fVar) {
                Q = new i6(m6Var, null);
                rVar2.m0(Q);
            }
            y2.r rVar5 = rVar3;
            y2.r a10 = f1.q0.a(oVar, m6Var, n1Var2, z3, kVar, booleanValue, (r8.f) Q, z13, 32);
            boolean z14 = z13;
            m6Var2 = m6Var;
            f1.n1 n1Var3 = f1.n1.P;
            if (n1Var == n1Var3) {
                u10 = j1.u1.s(v3.x.l(oVar, v5.P));
            } else {
                u10 = j1.u1.u(v3.x.l(oVar, v5.P));
            }
            v3.k kVar2 = g3.f4146a;
            y2.r e10 = rVar.e(p3.f4319a);
            float f10 = f4244b;
            float f11 = f4243a;
            float f12 = f11;
            if (n1Var != n1Var3) {
                f11 = f10;
            }
            if (n1Var == n1Var3) {
                f12 = f10;
            }
            y2.r b10 = f4.p.b(j1.u1.k(e10, f11, f12, 0.0f, 0.0f, 12), false, new c.d(z3, m6Var2, 7));
            if (n1Var == n1Var3) {
                rVar4 = i2.a.f4559d;
            } else {
                rVar4 = i2.a.f4558c;
            }
            y2.r e11 = b10.e(rVar4);
            final float h6 = f1Var.h();
            final x8.a aVar2 = new x8.a(aVar.f9518a, aVar.f9519b);
            final int i20 = m6Var2.P;
            y2.r n9 = d1.n.n(f4.p.b(e11, true, new r8.c() { // from class: d1.p1
                @Override // r8.c
                public final Object g(Object obj) {
                    Float valueOf = Float.valueOf(h6);
                    x8.a aVar3 = aVar2;
                    f4.i iVar = new f4.i(((Number) f2.e.n(valueOf, aVar3)).floatValue(), i20, aVar3);
                    y8.d[] dVarArr = f4.x.f3704a;
                    f4.z zVar = f4.v.f3679c;
                    y8.d dVar6 = f4.x.f3704a[1];
                    ((f4.a0) obj).a(zVar, iVar);
                    return c8.a0.f1343a;
                }
            }), z3, kVar);
            y2.r rVar6 = u10;
            int i21 = m6Var2.P;
            float h10 = f1Var.h();
            r8.c cVar = m6Var2.S;
            if (i21 >= 0) {
                y2.r e12 = p3.c.d(n9, new j6(z3, cVar, aVar, i21, z14, h10)).e(rVar5).e(a10);
                boolean i22 = rVar2.i(m6Var2);
                Object Q2 = rVar2.Q();
                if (i22 || Q2 == fVar) {
                    Q2 = new h6(0, m6Var2);
                    rVar2.m0(Q2);
                }
                v3.n0 n0Var = (v3.n0) Q2;
                int hashCode = Long.hashCode(rVar2.T);
                k2.o1 m10 = rVar2.m();
                y2.r c10 = y2.a.c(rVar2, e12);
                x3.h.O.getClass();
                x3.f fVar2 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar2);
                } else {
                    rVar2.p0();
                }
                x3.e eVar = x3.g.f9320f;
                k2.s.D(n0Var, rVar2, eVar);
                x3.e eVar2 = x3.g.e;
                k2.s.D(m10, rVar2, eVar2);
                x3.e eVar3 = x3.g.f9321g;
                if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                    e2.a.s(hashCode, rVar2, hashCode, eVar3);
                }
                x3.e eVar4 = x3.g.f9319d;
                k2.s.D(c10, rVar2, eVar4);
                boolean i23 = rVar2.i(m6Var2);
                Object Q3 = rVar2.Q();
                if (!i23 && Q3 != fVar) {
                    z12 = false;
                } else {
                    z12 = false;
                    Q3 = new d6(m6Var2, 0 == true ? 1 : 0);
                    rVar2.m0(Q3);
                }
                y2.r n10 = v3.x.n(rVar6, (r8.c) Q3);
                y2.j jVar = y2.c.P;
                v3.n0 d10 = j1.q.d(jVar, z12);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c11 = y2.a.c(rVar2, n10);
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar2);
                } else {
                    rVar2.p0();
                }
                k2.s.D(d10, rVar2, eVar);
                k2.s.D(m11, rVar2, eVar2);
                if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode2))) {
                    e2.a.s(hashCode2, rVar2, hashCode2, eVar3);
                }
                k2.s.D(c11, rVar2, eVar4);
                int i24 = (i18 >> 3) & 14;
                dVar3 = dVar;
                dVar3.c(m6Var2, rVar2, Integer.valueOf(((i18 >> 9) & 112) | i24));
                rVar2.q(true);
                y2.r l10 = v3.x.l(oVar, v5.Q);
                v3.n0 d11 = j1.q.d(jVar, false);
                int hashCode3 = Long.hashCode(rVar2.T);
                k2.o1 m12 = rVar2.m();
                y2.r c12 = y2.a.c(rVar2, l10);
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar2);
                } else {
                    rVar2.p0();
                }
                k2.s.D(d11, rVar2, eVar);
                k2.s.D(m12, rVar2, eVar2);
                if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode3))) {
                    e2.a.s(hashCode3, rVar2, hashCode3, eVar3);
                }
                k2.s.D(c12, rVar2, eVar4);
                dVar4 = dVar2;
                dVar4.c(m6Var2, rVar2, Integer.valueOf(i24 | ((i18 >> 12) & 112)));
                rVar2.q(true);
                rVar2.q(true);
            } else {
                throw new IllegalArgumentException("steps should be >= 0");
            }
        } else {
            dVar3 = dVar;
            m6Var2 = m6Var;
            rVar2.W();
        }
        k2.t1 u11 = rVar2.u();
        if (u11 != null) {
            u11.f5679d = new e1.f(rVar, m6Var2, z3, kVar, dVar3, dVar4, i10);
        }
    }

    public static final float e(float f10, float[] fArr, float f11, float f12) {
        Float valueOf;
        if (fArr.length == 0) {
            valueOf = null;
        } else {
            float f13 = fArr[0];
            int i10 = 1;
            int length = fArr.length - 1;
            if (length == 0) {
                valueOf = Float.valueOf(f13);
            } else {
                float abs = Math.abs(f2.e.I(f11, f12, f13) - f10);
                if (1 <= length) {
                    while (true) {
                        float f14 = fArr[i10];
                        float abs2 = Math.abs(f2.e.I(f11, f12, f14) - f10);
                        if (Float.compare(abs, abs2) > 0) {
                            f13 = f14;
                            abs = abs2;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                    }
                }
                valueOf = Float.valueOf(f13);
            }
        }
        if (valueOf != null) {
            return f2.e.I(f11, f12, valueOf.floatValue());
        }
        return f10;
    }
}
