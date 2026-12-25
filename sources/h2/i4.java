package h2;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i4 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4186a = 48;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4187b = 24;

    /* renamed from: c, reason: collision with root package name */
    public static final long f4188c = f3.y.h(0.5f, 0.0f);

    /* JADX WARN: Removed duplicated region for block: B:104:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(final r8.a r30, y2.r r31, h2.s5 r32, float r33, boolean r34, f3.o0 r35, final long r36, final long r38, float r40, final long r41, r8.e r43, r8.e r44, h2.j4 r45, final s2.d r46, k2.r r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 797
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.i4.a(r8.a, y2.r, h2.s5, float, boolean, f3.o0, long, long, float, long, r8.e, r8.e, h2.j4, s2.d, k2.r, int, int):void");
    }

    public static final void b(final b1.d dVar, final d9.x xVar, final r8.a aVar, final r8.c cVar, final y2.r rVar, final s5 s5Var, final float f10, final boolean z3, final f3.o0 o0Var, final long j7, final long j9, final float f11, final r8.e eVar, final r8.e eVar2, final s2.d dVar2, k2.r rVar2, final int i10) {
        rVar2.d0(-37400432);
        int i11 = i10 | (rVar2.i(dVar) ? 32 : 16) | (rVar2.i(xVar) ? 256 : 128) | (rVar2.i(aVar) ? 2048 : 1024) | (rVar2.i(cVar) ? 16384 : 8192) | (rVar2.g(rVar) ? 131072 : 65536) | (rVar2.g(s5Var) ? 1048576 : 524288) | (rVar2.d(f10) ? 8388608 : 4194304) | (rVar2.h(z3) ? 67108864 : 33554432) | (rVar2.g(o0Var) ? 536870912 : 268435456);
        int i12 = (rVar2.f(j7) ? 4 : 2) | (rVar2.f(j9) ? 32 : 16) | (rVar2.d(f11) ? 256 : 128) | (rVar2.i(eVar) ? 2048 : 1024) | (rVar2.i(eVar2) ? 16384 : 8192) | (rVar2.i(dVar2) ? 131072 : 65536);
        if (rVar2.T(i11 & 1, ((i11 & 306783379) == 306783378 && (i12 & 74899) == 74898) ? false : true)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
            }
            rVar2.r();
            String l10 = i2.h.l(2131623984, rVar2);
            y2.r e = j1.u1.r(j1.u.f5059b.e(rVar, y2.c.Q), 0.0f, f10, 1).e(j1.u1.f5062a);
            y2.r rVar3 = y2.o.f9663a;
            Object obj = k2.m.f5607a;
            if (z3) {
                rVar2.c0(-1582035383);
                boolean z10 = (((i11 & 3670016) ^ 1572864) > 1048576 && rVar2.g(s5Var)) || (i11 & 1572864) == 1048576;
                Object Q = rVar2.Q();
                if (z10 || Q == obj) {
                    f1.n1 n1Var = f1.n1.P;
                    float f12 = p5.f4320a;
                    Q = new o5(s5Var, cVar);
                    rVar2.m0(Q);
                }
                rVar3 = q3.f.a(rVar3, (q3.a) Q, null);
                rVar2.q(false);
            } else {
                rVar2.c0(-1582020872);
                rVar2.q(false);
            }
            y2.r e10 = e.e(rVar3);
            i2.o oVar = s5Var.f4360d;
            i2.o oVar2 = s5Var.f4360d;
            f1.n1 n1Var2 = f1.n1.P;
            int i13 = (i11 & 3670016) ^ 1572864;
            boolean z11 = (i13 > 1048576 && rVar2.g(s5Var)) || (i11 & 1572864) == 1048576;
            Object Q2 = rVar2.Q();
            if (z11 || Q2 == obj) {
                Q2 = new a9.v(25, s5Var);
                rVar2.m0(Q2);
            }
            y2.r h6 = i2.h.h(e10, oVar, (r8.e) Q2);
            b2.s sVar = oVar2.f4609f;
            boolean z12 = z3 && s5Var.d();
            boolean z13 = oVar2.f4615l.getValue() != null;
            boolean z14 = (i11 & 57344) == 16384;
            Object Q3 = rVar2.Q();
            if (z14 || Q3 == obj) {
                Q3 = new f4(cVar, null);
                rVar2.m0(Q3);
            }
            y2.r a10 = f1.q0.a(h6, sVar, n1Var2, z12, null, z13, (r8.f) Q3, false, 168);
            boolean g5 = rVar2.g(l10);
            Object Q4 = rVar2.Q();
            if (g5 || Q4 == obj) {
                Q4 = new com.oxprobabillity.hardtack.x2(l10, 15);
                rVar2.m0(Q4);
            }
            y2.r b10 = f4.p.b(a10, false, (r8.c) Q4);
            int h10 = (int) oVar2.f4613j.h();
            if (h10 < 0) {
                h10 = 0;
            }
            y2.r o10 = j1.d.o(b10, new j1.f0(h10));
            boolean z15 = ((i13 > 1048576 && rVar2.g(s5Var)) || (i11 & 1572864) == 1048576) | ((i11 & 112) == 32 || rVar2.i(dVar));
            Object Q5 = rVar2.Q();
            if (z15 || Q5 == obj) {
                Q5 = new d2.d0(10, s5Var, dVar);
                rVar2.m0(Q5);
            }
            int i14 = i12 << 6;
            r6.a(f3.y.n(f3.y.n(o10, (r8.c) Q5), new t(s5Var, 0)), o0Var, j7, j9, f11, 0.0f, s2.i.c(728743275, new h4(eVar2, dVar, s5Var, eVar, dVar2, aVar, xVar, z3), rVar2), rVar2, ((i11 >> 24) & 112) | 12582912 | (i14 & 896) | (i14 & 7168) | (i14 & 57344), 96);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(xVar, aVar, cVar, rVar, s5Var, f10, z3, o0Var, j7, j9, f11, eVar, eVar2, dVar2, i10) { // from class: h2.c4
                public final /* synthetic */ d9.x Q;
                public final /* synthetic */ r8.a R;
                public final /* synthetic */ r8.c S;
                public final /* synthetic */ y2.r T;
                public final /* synthetic */ s5 U;
                public final /* synthetic */ float V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ f3.o0 X;
                public final /* synthetic */ long Y;
                public final /* synthetic */ long Z;

                /* renamed from: a0, reason: collision with root package name */
                public final /* synthetic */ float f4104a0;

                /* renamed from: b0, reason: collision with root package name */
                public final /* synthetic */ r8.e f4105b0;

                /* renamed from: c0, reason: collision with root package name */
                public final /* synthetic */ r8.e f4106c0;

                /* renamed from: d0, reason: collision with root package name */
                public final /* synthetic */ s2.d f4107d0;

                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int G = k2.s.G(71);
                    i4.b(b1.d.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f4104a0, this.f4105b0, this.f4106c0, this.f4107d0, (k2.r) obj2, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void c(final long j7, final r8.a aVar, final boolean z3, final boolean z10, k2.r rVar, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z11;
        float f10;
        boolean z12;
        boolean z13;
        rVar.d0(-391613911);
        if (rVar.f(j7)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i15 = i10 | i11;
        if (rVar.i(aVar)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i16 = i15 | i12;
        if (rVar.h(z3)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i17 = i16 | i13;
        if (rVar.h(z10)) {
            i14 = 2048;
        } else {
            i14 = 1024;
        }
        int i18 = i17 | i14;
        boolean z14 = true;
        if ((i18 & 1171) != 1170) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (rVar.T(i18 & 1, z11)) {
            if (j7 != 16) {
                rVar.c0(-1438582326);
                if (z3) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.0f;
                }
                final k2.u2 b10 = b1.h.b(f10, g5.i(j2.m.R, rVar), null, rVar, 0, 28);
                Object l10 = i2.h.l(2131623974, rVar);
                y2.r rVar2 = y2.o.f9663a;
                Object obj = k2.m.f5607a;
                if (z10) {
                    rVar.c0(-1438283579);
                    int i19 = i18 & 112;
                    if (i19 == 32) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    Object Q = rVar.Q();
                    if (z12 || Q == obj) {
                        Q = new a2.d(4, aVar);
                        rVar.m0(Q);
                    }
                    y2.r b11 = r3.h0.b(rVar2, aVar, (PointerInputEventHandler) Q);
                    boolean g5 = rVar.g(l10);
                    if (i19 == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z15 = z13 | g5;
                    Object Q2 = rVar.Q();
                    if (z15 || Q2 == obj) {
                        Q2 = new d2.d0(9, l10, aVar);
                        rVar.m0(Q2);
                    }
                    rVar2 = f4.p.b(b11, true, (r8.c) Q2);
                    rVar.q(false);
                } else {
                    rVar.c0(-1437857391);
                    rVar.q(false);
                }
                y2.r e = j1.u1.f5064c.e(rVar2);
                if ((i18 & 14) != 4) {
                    z14 = false;
                }
                boolean g10 = rVar.g(b10) | z14;
                Object Q3 = rVar.Q();
                if (g10 || Q3 == obj) {
                    Q3 = new r8.c() { // from class: h2.a4
                        @Override // r8.c
                        public final Object g(Object obj2) {
                            h3.e.k((h3.e) obj2, j7, 0L, f2.e.k(((Number) b10.getValue()).floatValue(), 0.0f, 1.0f), 118);
                            return c8.a0.f1343a;
                        }
                    };
                    rVar.m0(Q3);
                }
                d1.n.a(e, (r8.c) Q3, rVar, 0);
                rVar.q(false);
            } else {
                rVar.c0(-1437676103);
                rVar.q(false);
            }
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(j7, aVar, z3, z10, i10) { // from class: h2.b4
                public final /* synthetic */ long P;
                public final /* synthetic */ r8.a Q;
                public final /* synthetic */ boolean R;
                public final /* synthetic */ boolean S;

                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int G = k2.s.G(1);
                    i4.c(this.P, this.Q, this.R, this.S, (k2.r) obj2, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final float d(f3.l0 l0Var, float f10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (l0Var.f3548d0 >> 32));
        if (Float.isNaN(intBitsToFloat) || intBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (f2.e.I(0.0f, Math.min(l0Var.b() * f4186a, intBitsToFloat), f10) / intBitsToFloat);
    }

    public static final float e(f3.l0 l0Var, float f10) {
        float intBitsToFloat = Float.intBitsToFloat((int) (l0Var.f3548d0 & 4294967295L));
        if (Float.isNaN(intBitsToFloat) || intBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (f2.e.I(0.0f, Math.min(l0Var.b() * f4187b, intBitsToFloat), f10) / intBitsToFloat);
    }

    public static final s5 f(int i10, int i11, k2.r rVar) {
        boolean z3;
        int i12;
        t5 t5Var = t5.P;
        final int i13 = 1;
        final int i14 = 0;
        if ((i11 & 1) != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        Object Q = rVar.Q();
        Object obj = k2.m.f5607a;
        Object obj2 = Q;
        if (Q == obj) {
            Object zVar = new z(6);
            rVar.m0(zVar);
            obj2 = zVar;
        }
        r8.c cVar = (r8.c) obj2;
        int i15 = (i10 & 112) | (i10 & 14) | 384;
        float f10 = p5.f4320a;
        final float f11 = s.f4345c;
        final float f12 = s.f4346d;
        final u4.c cVar2 = (u4.c) rVar.k(y3.e1.f9699h);
        boolean g5 = rVar.g(cVar2) | rVar.d(f11);
        Object Q2 = rVar.Q();
        Object obj3 = Q2;
        if (g5 || Q2 == obj) {
            Object obj4 = new r8.a() { // from class: h2.n5
                @Override // r8.a
                public final Object a() {
                    float z10;
                    switch (i14) {
                        case 0:
                            z10 = cVar2.z(f11);
                            break;
                        default:
                            z10 = cVar2.z(f11);
                            break;
                    }
                    return Float.valueOf(z10);
                }
            };
            rVar.m0(obj4);
            obj3 = obj4;
        }
        r8.a aVar = (r8.a) obj3;
        boolean g10 = rVar.g(cVar2) | rVar.d(f12);
        Object Q3 = rVar.Q();
        Object obj5 = Q3;
        if (g10 || Q3 == obj) {
            Object obj6 = new r8.a() { // from class: h2.n5
                @Override // r8.a
                public final Object a() {
                    float z10;
                    switch (i13) {
                        case 0:
                            z10 = cVar2.z(f12);
                            break;
                        default:
                            z10 = cVar2.z(f12);
                            break;
                    }
                    return Float.valueOf(z10);
                }
            };
            rVar.m0(obj6);
            obj5 = obj6;
        }
        r8.a aVar2 = (r8.a) obj5;
        Object[] objArr = {Boolean.valueOf(z3), cVar, Boolean.FALSE};
        l0.a aVar3 = new l0.a(25, new z4(2), new d2.a(z3, aVar, aVar2, cVar));
        if (((6 ^ (i15 & 14)) > 4 && rVar.h(z3)) || (i15 & 6) == 4) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        int i16 = i12 | (rVar.g(aVar) ? 1 : 0) | (rVar.g(aVar2) ? 1 : 0);
        if ((((i15 & 112) ^ 48) <= 32 || !rVar.g(cVar)) && (i15 & 48) != 32) {
            i13 = 0;
        }
        int i17 = i16 | i13 | (rVar.h(false) ? 1 : 0);
        Object Q4 = rVar.Q();
        Object obj7 = Q4;
        if (i17 != 0 || Q4 == obj) {
            Object w6Var = new com.oxprobabillity.hardtack.w6(z3, aVar, aVar2, t5Var, cVar);
            rVar.m0(w6Var);
            obj7 = w6Var;
        }
        return (s5) v2.m.e(objArr, aVar3, (r8.a) obj7, rVar, 0);
    }
}
