package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class v6 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4407a;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4408b;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4409c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f4410d;
    public static final float e;

    /* renamed from: f, reason: collision with root package name */
    public static final b1.w0 f4411f;

    /* JADX WARN: Type inference failed for: r0v3, types: [b1.w0, java.lang.Object] */
    static {
        float f10 = j2.x.f5431p;
        f4407a = f10;
        f4408b = j2.x.f5441z;
        f4409c = j2.x.f5438w;
        float f11 = j2.x.f5435t;
        f4410d = f11;
        e = (f11 - f10) / 2;
        f4411f = new Object();
    }

    public static final void a(final boolean z3, final r8.c cVar, y2.r rVar, boolean z10, s6 s6Var, k2.r rVar2, final int i10, final int i11) {
        int i12;
        s6 s6Var2;
        boolean z11;
        final boolean z12;
        final s6 s6Var3;
        final y2.r rVar3;
        s6 s6Var4;
        int i13;
        y2.r rVar4;
        boolean z13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        rVar2.d0(-263339167);
        if ((i10 & 6) == 0) {
            if (rVar2.h(z3)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i12 = i10 | i18;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(cVar)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i12 |= i17;
        }
        int i19 = i12 | 28032;
        if ((i10 & 196608) == 0) {
            if ((i11 & 32) == 0) {
                s6Var2 = s6Var;
                if (rVar2.g(s6Var2)) {
                    i16 = 131072;
                    i19 |= i16;
                }
            } else {
                s6Var2 = s6Var;
            }
            i16 = 65536;
            i19 |= i16;
        } else {
            s6Var2 = s6Var;
        }
        int i20 = i19 | 1572864;
        if ((599187 & i20) != 599186) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (rVar2.T(i20 & 1, z11)) {
            rVar2.Y();
            int i21 = i10 & 1;
            y2.r rVar5 = y2.o.f9663a;
            if (i21 != 0 && !rVar2.C()) {
                rVar2.W();
                if ((i11 & 32) != 0) {
                    i20 &= -458753;
                }
                rVar4 = rVar;
                i13 = i20;
                s6Var4 = s6Var2;
                z13 = z10;
            } else {
                if ((i11 & 32) != 0) {
                    k0 k0Var = (k0) rVar2.k(l0.f4279a);
                    s6 s6Var5 = k0Var.f4204b0;
                    long j7 = k0Var.f4219p;
                    if (s6Var5 == null) {
                        long b10 = l0.b(k0Var, j2.x.f5430o);
                        long b11 = l0.b(k0Var, j2.x.f5433r);
                        long j9 = f3.s.f3585f;
                        long b12 = l0.b(k0Var, j2.x.f5432q);
                        long b13 = l0.b(k0Var, j2.x.f5440y);
                        long b14 = l0.b(k0Var, j2.x.B);
                        long b15 = l0.b(k0Var, j2.x.f5439x);
                        long b16 = l0.b(k0Var, j2.x.A);
                        i14 = -458753;
                        long k10 = f3.y.k(f3.s.b(j2.x.f5418b, l0.b(k0Var, j2.x.f5417a)), j7);
                        long b17 = l0.b(k0Var, j2.x.e);
                        float f10 = j2.x.f5421f;
                        s6Var4 = new s6(b10, b11, j9, b12, b13, b14, b15, b16, k10, f3.y.k(f3.s.b(f10, b17), j7), j9, f3.y.k(f3.s.b(j2.x.f5420d, l0.b(k0Var, j2.x.f5419c)), j7), f3.y.k(f3.s.b(j2.x.f5423h, l0.b(k0Var, j2.x.f5422g)), j7), f3.y.k(f3.s.b(f10, l0.b(k0Var, j2.x.f5426k)), j7), f3.y.k(f3.s.b(f10, l0.b(k0Var, j2.x.f5427l)), j7), f3.y.k(f3.s.b(j2.x.f5425j, l0.b(k0Var, j2.x.f5424i)), j7));
                        k0Var.f4204b0 = s6Var4;
                    } else {
                        i14 = -458753;
                        s6Var4 = s6Var5;
                    }
                    i20 &= i14;
                } else {
                    s6Var4 = s6Var2;
                }
                i13 = i20;
                rVar4 = rVar5;
                z13 = true;
            }
            rVar2.r();
            rVar2.c0(1768604058);
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = new h1.k();
                rVar2.m0(Q);
            }
            h1.k kVar = (h1.k) Q;
            rVar2.q(false);
            if (cVar != null) {
                v3.k kVar2 = g3.f4146a;
                i15 = 2;
                y2.r b18 = q1.c.b(p3.f4319a, z3, kVar, z13, new f4.j(2), cVar);
                kVar = kVar;
                rVar5 = b18;
            } else {
                i15 = 2;
            }
            boolean z14 = z13;
            int i22 = i13 << 3;
            int i23 = i13 >> 6;
            s6 s6Var6 = s6Var4;
            b(j1.u1.j(j1.u1.t(rVar4.e(rVar5), i15), f4409c, f4410d), z3, z14, s6Var6, kVar, m5.a(j2.x.f5428m, rVar2), rVar2, (i22 & 112) | (i23 & 896) | (i23 & 7168) | (i22 & 57344));
            z12 = z14;
            s6Var3 = s6Var6;
            rVar3 = rVar4;
        } else {
            rVar2.W();
            z12 = z10;
            s6Var3 = s6Var2;
            rVar3 = rVar;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.u6
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v6.a(z3, cVar, rVar3, z12, s6Var3, (k2.r) obj, k2.s.G(i10 | 1), i11);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(final y2.r rVar, final boolean z3, final boolean z10, final s6 s6Var, final h1.k kVar, final f3.o0 o0Var, k2.r rVar2, final int i10) {
        int i11;
        boolean z11;
        long j7;
        long j9;
        long j10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        rVar2.d0(-670917213);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i11 = i18 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.h(z3)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i11 |= i17;
        }
        if ((i10 & 384) == 0) {
            if (rVar2.h(z10)) {
                i16 = 256;
            } else {
                i16 = 128;
            }
            i11 |= i16;
        }
        if ((i10 & 3072) == 0) {
            if (rVar2.g(s6Var)) {
                i15 = 2048;
            } else {
                i15 = 1024;
            }
            i11 |= i15;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.i(null)) {
                i14 = 16384;
            } else {
                i14 = 8192;
            }
            i11 |= i14;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.g(kVar)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i11 |= i13;
        }
        if ((1572864 & i10) == 0) {
            if (rVar2.g(o0Var)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i11 |= i12;
        }
        if ((599187 & i11) != 599186) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (rVar2.T(i11 & 1, z11)) {
            if (z10) {
                if (z3) {
                    j7 = s6Var.f4363b;
                } else {
                    j7 = s6Var.f4366f;
                }
            } else if (z3) {
                j7 = s6Var.f4370j;
            } else {
                j7 = s6Var.f4374n;
            }
            if (z10) {
                if (z3) {
                    j9 = s6Var.f4362a;
                } else {
                    j9 = s6Var.e;
                }
            } else if (z3) {
                j9 = s6Var.f4369i;
            } else {
                j9 = s6Var.f4373m;
            }
            f3.o0 a10 = m5.a(j2.x.f5437v, rVar2);
            float f10 = j2.x.f5436u;
            if (z10) {
                if (z3) {
                    j10 = s6Var.f4364c;
                } else {
                    j10 = s6Var.f4367g;
                }
            } else if (z3) {
                j10 = s6Var.f4371k;
            } else {
                j10 = s6Var.f4375o;
            }
            y2.r f11 = d1.n.f(d1.n.h(rVar, f10, j10, a10), j7, a10);
            v3.n0 d10 = j1.q.d(y2.c.P, false);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, f11);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            x3.e eVar = x3.g.f9320f;
            k2.s.D(d10, rVar2, eVar);
            x3.e eVar2 = x3.g.e;
            k2.s.D(m10, rVar2, eVar2);
            x3.e eVar3 = x3.g.f9321g;
            if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar2, hashCode, eVar3);
            }
            x3.e eVar4 = x3.g.f9319d;
            k2.s.D(c10, rVar2, eVar4);
            y2.r f12 = d1.n.f(d1.y0.a(j1.u.f5059b.e(y2.o.f9663a, y2.c.S).e(new d7(kVar, z3, g5.i(j2.m.Q, rVar2))), kVar, h5.a(j2.x.f5434s / 2, 4, false)), j9, o0Var);
            v3.n0 d11 = j1.q.d(y2.c.T, false);
            int hashCode2 = Long.hashCode(rVar2.T);
            k2.o1 m11 = rVar2.m();
            y2.r c11 = y2.a.c(rVar2, f12);
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(d11, rVar2, eVar);
            k2.s.D(m11, rVar2, eVar2);
            if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode2))) {
                e2.a.s(hashCode2, rVar2, hashCode2, eVar3);
            }
            k2.s.D(c11, rVar2, eVar4);
            rVar2.c0(1236071411);
            rVar2.q(false);
            rVar2.q(true);
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.t6
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v6.b(y2.r.this, z3, z10, s6Var, kVar, o0Var, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }
}
