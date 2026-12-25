package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class o3 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4309a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4310b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4311c = 12;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4312d = 8;
    public static final float e = 112;

    /* renamed from: f, reason: collision with root package name */
    public static final float f4313f = 280;

    static {
        float f10 = 48;
        f4309a = f10;
        f4310b = f10;
    }

    public static final void a(final y2.r rVar, final b1.p0 p0Var, final k2.z0 z0Var, final d1.t1 t1Var, final f3.o0 o0Var, final long j7, final float f10, final float f11, final s2.d dVar, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z3;
        float f12;
        float f13;
        rVar2.d0(848986741);
        if (rVar2.g(rVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i20 = i10 | i11;
        if (rVar2.g(p0Var)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i21 = i20 | i12;
        if (rVar2.g(t1Var)) {
            i13 = 2048;
        } else {
            i13 = 1024;
        }
        int i22 = i21 | i13;
        if (rVar2.g(o0Var)) {
            i14 = 16384;
        } else {
            i14 = 8192;
        }
        int i23 = i22 | i14;
        if (rVar2.f(j7)) {
            i15 = 131072;
        } else {
            i15 = 65536;
        }
        int i24 = i23 | i15;
        if (rVar2.d(f10)) {
            i16 = 1048576;
        } else {
            i16 = 524288;
        }
        int i25 = i24 | i16;
        if (rVar2.d(f11)) {
            i17 = 8388608;
        } else {
            i17 = 4194304;
        }
        int i26 = i25 | i17;
        if (rVar2.g(null)) {
            i18 = 67108864;
        } else {
            i18 = 33554432;
        }
        int i27 = i26 | i18;
        if (rVar2.i(dVar)) {
            i19 = 536870912;
        } else {
            i19 = 268435456;
        }
        int i28 = i27 | i19;
        boolean z10 = true;
        if ((i28 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i28 & 1, z3)) {
            b1.s1 d10 = b1.x1.d(p0Var, "DropDownMenu", rVar2, ((i28 >> 3) & 14) | 48);
            k2.j1 j1Var = d10.f668d;
            b1.y0 i29 = g5.i(j2.m.Q, rVar2);
            b1.y0 i30 = g5.i(j2.m.S, rVar2);
            b1.z1 z1Var = b1.e.f585j;
            boolean booleanValue = ((Boolean) d10.c()).booleanValue();
            rVar2.c0(143964305);
            float f14 = 0.8f;
            float f15 = 1.0f;
            if (booleanValue) {
                f12 = 1.0f;
            } else {
                f12 = 0.8f;
            }
            rVar2.q(false);
            Float valueOf = Float.valueOf(f12);
            boolean booleanValue2 = ((Boolean) j1Var.getValue()).booleanValue();
            rVar2.c0(143964305);
            if (booleanValue2) {
                f14 = 1.0f;
            }
            rVar2.q(false);
            Float valueOf2 = Float.valueOf(f14);
            d10.f();
            rVar2.c0(-745957716);
            rVar2.q(false);
            b1.o1 c10 = b1.x1.c(d10, valueOf, valueOf2, i29, z1Var, rVar2, 0);
            boolean booleanValue3 = ((Boolean) d10.c()).booleanValue();
            rVar2.c0(892761509);
            if (booleanValue3) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            rVar2.q(false);
            Float valueOf3 = Float.valueOf(f13);
            boolean booleanValue4 = ((Boolean) j1Var.getValue()).booleanValue();
            rVar2.c0(892761509);
            if (!booleanValue4) {
                f15 = 0.0f;
            }
            rVar2.q(false);
            Float valueOf4 = Float.valueOf(f15);
            d10.f();
            rVar2.c0(2839488);
            rVar2.q(false);
            b1.o1 c11 = b1.x1.c(d10, valueOf3, valueOf4, i30, z1Var, rVar2, 0);
            boolean booleanValue5 = ((Boolean) rVar2.k(y3.q1.f9780a)).booleanValue();
            boolean h6 = rVar2.h(booleanValue5) | rVar2.g(c10);
            if ((i28 & 112) != 32) {
                z10 = false;
            }
            boolean g5 = h6 | z10 | rVar2.g(c11);
            Object Q = rVar2.Q();
            if (g5 || Q == k2.m.f5607a) {
                Object l3Var = new l3(booleanValue5, p0Var, z0Var, c10, c11);
                rVar2.m0(l3Var);
                Q = l3Var;
            }
            int i31 = i28 >> 9;
            int i32 = i28 >> 6;
            r6.a(f3.y.n(y2.o.f9663a, (r8.c) Q), o0Var, j7, 0L, f10, f11, s2.i.c(-1463404422, new e1(rVar, t1Var, dVar), rVar2), rVar2, (i31 & 896) | (i31 & 112) | 12582912 | (57344 & i32) | (458752 & i32) | (i32 & 3670016), 8);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(p0Var, z0Var, t1Var, o0Var, j7, f10, f11, dVar, i10) { // from class: h2.m3
                public final /* synthetic */ b1.p0 Q;
                public final /* synthetic */ k2.z0 R;
                public final /* synthetic */ d1.t1 S;
                public final /* synthetic */ f3.o0 T;
                public final /* synthetic */ long U;
                public final /* synthetic */ float V;
                public final /* synthetic */ float W;
                public final /* synthetic */ s2.d X;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(385);
                    o3.a(y2.r.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(s2.d dVar, r8.a aVar, y2.r rVar, r8.e eVar, boolean z3, k3 k3Var, j1.j1 j1Var, k2.r rVar2, int i10) {
        int i11;
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        rVar2.d0(-1325192924);
        if ((i10 & 6) == 0) {
            if (rVar2.i(dVar)) {
                i20 = 4;
            } else {
                i20 = 2;
            }
            i11 = i20 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(aVar)) {
                i19 = 32;
            } else {
                i19 = 16;
            }
            i11 |= i19;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.g(rVar)) {
                i18 = 256;
            } else {
                i18 = 128;
            }
            i11 |= i18;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.i(eVar)) {
                i17 = 2048;
            } else {
                i17 = 1024;
            }
            i11 |= i17;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.i(null)) {
                i16 = 16384;
            } else {
                i16 = 8192;
            }
            i11 |= i16;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.h(z3)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i11 |= i15;
        }
        if ((1572864 & i10) == 0) {
            if (rVar2.g(k3Var)) {
                i14 = 1048576;
            } else {
                i14 = 524288;
            }
            i11 |= i14;
        }
        if ((12582912 & i10) == 0) {
            if (rVar2.g(j1Var)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i11 |= i13;
        }
        if ((100663296 & i10) == 0) {
            if (rVar2.g(null)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i11 |= i12;
        }
        if ((38347923 & i11) != 38347922) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i11 & 1, z10)) {
            y2.r y5 = j1.d.y(j1.u1.p(d1.n.k(rVar, null, h5.a(0.0f, 6, true), z3, null, aVar, 24).e(j1.u1.f5062a), e, f4310b, f4313f, 8), j1Var);
            j1.p1 a10 = j1.n1.a(j1.j.f5011a, y2.c.Z, rVar2, 48);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, y5);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a10, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            x3.e eVar2 = x3.g.f9321g;
            if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar2, hashCode, eVar2);
            }
            k2.s.D(c10, rVar2, x3.g.f9319d);
            c7.a(((k8) rVar2.k(l8.f4296a)).f4259m, s2.i.c(865999929, new n3(eVar, k3Var, z3, dVar), rVar2), rVar2, 48);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a0(dVar, aVar, rVar, eVar, z3, k3Var, j1Var, i10);
        }
    }
}
