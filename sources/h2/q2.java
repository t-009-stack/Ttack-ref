package h2;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.yl;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class q2 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4324a = 48;

    /* renamed from: b, reason: collision with root package name */
    public static final float f4325b = 56;

    /* renamed from: c, reason: collision with root package name */
    public static final float f4326c;

    /* renamed from: d, reason: collision with root package name */
    public static final j1.j1 f4327d;
    public static final j1.j1 e;

    /* renamed from: f, reason: collision with root package name */
    public static final j1.j1 f4328f;

    /* renamed from: g, reason: collision with root package name */
    public static final float f4329g;

    static {
        float f10 = 12;
        f4326c = f10;
        f4327d = j1.d.f(0.0f, 0.0f, f10, f10, 3);
        float f11 = 24;
        float f12 = 16;
        e = j1.d.f(f11, f12, f10, 0.0f, 8);
        f4328f = j1.d.f(f11, 0.0f, f10, f10, 2);
        f4329g = f12;
    }

    public static final void a(final y2.r rVar, final r8.e eVar, final r8.e eVar2, final r8.e eVar3, final a1 a1Var, final i4.p0 p0Var, final float f10, final s2.d dVar, k2.r rVar2, final int i10) {
        int i11;
        Object obj;
        Object obj2;
        Object obj3;
        boolean z3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        rVar2.d0(1539132883);
        if ((i10 & 6) == 0) {
            if (rVar2.g(rVar)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i11 = i19 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(eVar)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i11 |= i18;
        }
        if ((i10 & 384) == 0) {
            obj = eVar2;
            if (rVar2.i(obj)) {
                i17 = 256;
            } else {
                i17 = 128;
            }
            i11 |= i17;
        } else {
            obj = eVar2;
        }
        if ((i10 & 3072) == 0) {
            obj2 = eVar3;
            if (rVar2.i(obj2)) {
                i16 = 2048;
            } else {
                i16 = 1024;
            }
            i11 |= i16;
        } else {
            obj2 = eVar3;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.g(a1Var)) {
                i15 = 16384;
            } else {
                i15 = 8192;
            }
            i11 |= i15;
        }
        if ((196608 & i10) == 0) {
            obj3 = p0Var;
            if (rVar2.g(obj3)) {
                i14 = 131072;
            } else {
                i14 = 65536;
            }
            i11 |= i14;
        } else {
            obj3 = p0Var;
        }
        if ((1572864 & i10) == 0) {
            if (rVar2.d(f10)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i11 |= i13;
        }
        if ((12582912 & i10) == 0) {
            if (rVar2.i(dVar)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i11 |= i12;
        }
        int i20 = i11;
        if ((4793491 & i20) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i20 & 1, z3)) {
            y2.r p5 = j1.u1.p(rVar, j2.g.f5286d, 0.0f, 0.0f, 14);
            Object Q = rVar2.Q();
            if (Q == k2.m.f5607a) {
                Q = new z(2);
                rVar2.m0(Q);
            }
            y2.r f11 = d1.n.f(f4.p.b(p5, false, (r8.c) Q), a1Var.f4045a, f3.y.f3602b);
            j1.x a10 = j1.w.a(j1.j.f5013c, y2.c.f9650b0, rVar2, 0);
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
            k2.s.D(a10, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            x3.e eVar4 = x3.g.f9321g;
            if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar2, hashCode, eVar4);
            }
            k2.s.D(c10, rVar2, x3.g.f9319d);
            d(eVar, a1Var.f4046b, a1Var.f4047c, f10, s2.i.c(-1658370654, new x1(obj, obj2, eVar, a1Var, obj3, 0), rVar2), rVar2, (i20 & 112) | 196614 | (57344 & (i20 >> 6)));
            dVar.e(rVar2, Integer.valueOf((i20 >> 21) & 14));
            rVar2.q(true);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.t1
                @Override // r8.e
                public final Object e(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    q2.a(y2.r.this, eVar, eVar2, eVar3, a1Var, p0Var, f10, dVar, (k2.r) obj4, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(final r2 r2Var, y2.r rVar, h1 h1Var, final a1 a1Var, r8.e eVar, r8.e eVar2, boolean z3, d3.v vVar, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        boolean z10;
        final y2.r rVar3;
        final h1 h1Var2;
        final r8.e eVar3;
        final r8.e eVar4;
        final boolean z11;
        final d3.v vVar2;
        h1 h1Var3;
        r8.e c10;
        r8.e c11;
        y2.r rVar4;
        int i13;
        d3.v vVar3;
        boolean z12;
        s2.d dVar;
        rVar2.d0(1105472031);
        if (rVar2.g(r2Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i14 = i10 | i11 | 176;
        if (rVar2.g(a1Var)) {
            i12 = 2048;
        } else {
            i12 = 1024;
        }
        int i15 = i14 | i12 | 14376960;
        int i16 = 0;
        int i17 = 1;
        if ((4793491 & i15) != 4793490) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i15 & 1, z10)) {
            rVar2.Y();
            int i18 = i10 & 1;
            k2.f fVar = k2.m.f5607a;
            if (i18 != 0 && !rVar2.C()) {
                rVar2.W();
                rVar4 = rVar;
                h1Var3 = h1Var;
                c10 = eVar;
                c11 = eVar2;
                z12 = z3;
                i13 = i15 & (-897);
                vVar3 = vVar;
            } else {
                Object Q = rVar2.Q();
                if (Q == fVar) {
                    c1 c1Var = c1.f4101a;
                    Q = new h1();
                    rVar2.m0(Q);
                }
                h1Var3 = (h1) Q;
                int i19 = i15 & (-897);
                c10 = s2.i.c(1655706771, new y1(r2Var, a1Var, i16), rVar2);
                c11 = s2.i.c(1439279037, new e1(r2Var, h1Var3, a1Var), rVar2);
                Object Q2 = rVar2.Q();
                if (Q2 == fVar) {
                    Q2 = new d3.v();
                    rVar2.m0(Q2);
                }
                rVar4 = y2.o.f9663a;
                i13 = i19;
                vVar3 = (d3.v) Q2;
                z12 = true;
            }
            rVar2.r();
            boolean g5 = rVar2.g(r2Var.f4332b);
            Object Q3 = rVar2.Q();
            if (g5 || Q3 == fVar) {
                Q3 = r2Var.f4333c;
                rVar2.m0(Q3);
            }
            i2.w wVar = (i2.w) Q3;
            if (z12) {
                rVar2.c0(-690551113);
                dVar = s2.i.c(-1483431603, new y1(r2Var, a1Var, i17), rVar2);
                rVar2.q(false);
            } else {
                rVar2.c0(-690163489);
                rVar2.q(false);
                dVar = null;
            }
            s2.d dVar2 = dVar;
            d3.v vVar4 = vVar3;
            h1 h1Var4 = h1Var3;
            r8.e eVar5 = c11;
            r8.e eVar6 = c10;
            y2.r rVar5 = rVar4;
            a(rVar5, eVar6, eVar5, dVar2, a1Var, l8.a(j2.g.f5298q, rVar2), j2.g.f5296o, s2.i.c(-1346903698, new x1(r2Var, wVar, h1Var4, a1Var, vVar4, 1), rVar2), rVar2, (57344 & (i13 << 3)) | 14156214);
            eVar3 = eVar6;
            eVar4 = eVar5;
            z11 = z12;
            h1Var2 = h1Var4;
            vVar2 = vVar4;
            rVar3 = rVar5;
        } else {
            rVar2.W();
            rVar3 = rVar;
            h1Var2 = h1Var;
            eVar3 = eVar;
            eVar4 = eVar2;
            z11 = z3;
            vVar2 = vVar;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(rVar3, h1Var2, a1Var, eVar3, eVar4, z11, vVar2, i10) { // from class: h2.l1
                public final /* synthetic */ y2.r Q;
                public final /* synthetic */ h1 R;
                public final /* synthetic */ a1 S;
                public final /* synthetic */ r8.e T;
                public final /* synthetic */ r8.e U;
                public final /* synthetic */ boolean V;
                public final /* synthetic */ d3.v W;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1);
                    q2.b(r2.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0166, code lost:
    
        if (s8.j.b(r12.Q(), java.lang.Integer.valueOf(r9)) == false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final java.lang.Long r37, final long r38, final r8.c r40, final r8.c r41, final i2.w r42, final x8.d r43, final h2.h1 r44, final h2.j5 r45, final h2.a1 r46, k2.r r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1045
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.q2.c(java.lang.Long, long, r8.c, r8.c, i2.w, x8.d, h2.h1, h2.j5, h2.a1, k2.r, int):void");
    }

    public static final void d(final r8.e eVar, final long j7, final long j9, final float f10, final s2.d dVar, k2.r rVar, final int i10) {
        int i11;
        long j10;
        boolean z3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        rVar.d0(2020490761);
        int i18 = i10 & 6;
        y2.r rVar2 = y2.o.f9663a;
        if (i18 == 0) {
            if (rVar.g(rVar2)) {
                i17 = 4;
            } else {
                i17 = 2;
            }
            i11 = i17 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(eVar)) {
                i16 = 32;
            } else {
                i16 = 16;
            }
            i11 |= i16;
        }
        if ((i10 & 384) == 0) {
            j10 = j7;
            if (rVar.f(j10)) {
                i15 = 256;
            } else {
                i15 = 128;
            }
            i11 |= i15;
        } else {
            j10 = j7;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.f(j9)) {
                i14 = 2048;
            } else {
                i14 = 1024;
            }
            i11 |= i14;
        }
        if ((i10 & 24576) == 0) {
            if (rVar.d(f10)) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i11 |= i13;
        }
        if ((196608 & i10) == 0) {
            if (rVar.i(dVar)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i11 |= i12;
        }
        if ((74899 & i11) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            if (eVar != null) {
                rVar2 = j1.u1.b(0.0f, f10, 1);
            }
            y2.r e10 = j1.u1.f5062a.e(rVar2);
            j1.x a10 = j1.w.a(j1.j.f5016g, y2.c.f9650b0, rVar, 6);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, e10);
            x3.h.O.getClass();
            r8.a aVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(aVar);
            } else {
                rVar.p0();
            }
            k2.s.D(a10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar2 = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar2);
            }
            k2.s.D(c10, rVar, x3.g.f9319d);
            if (eVar != null) {
                rVar.c0(396894187);
                i2.h.c(j10, l8.a(j2.g.f5300s, rVar), s2.i.c(1344395458, new d(3, eVar), rVar), rVar, ((i11 >> 6) & 14) | 384);
                rVar.q(false);
            } else {
                rVar.c0(397163267);
                rVar.q(false);
            }
            k2.s.a(s0.f4347a.a(new f3.s(j9)), dVar, rVar, ((i11 >> 12) & 112) | 8);
            rVar.q(true);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.u1
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q2.d(r8.e.this, j7, j9, f10, dVar, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void e(final String str, final boolean z3, final r8.a aVar, final boolean z10, final boolean z11, final boolean z12, final String str2, final a1 a1Var, k2.r rVar, final int i10) {
        int i11;
        boolean z13;
        boolean z14;
        long j7;
        k2.u2 B;
        int i12;
        d1.u uVar;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        rVar.d0(-945355136);
        if ((i10 & 6) == 0) {
            if (rVar.g(str)) {
                i22 = 4;
            } else {
                i22 = 2;
            }
            i11 = i22 | i10;
        } else {
            i11 = i10;
        }
        int i23 = i10 & 48;
        y2.o oVar = y2.o.f9663a;
        if (i23 == 0) {
            if (rVar.g(oVar)) {
                i21 = 32;
            } else {
                i21 = 16;
            }
            i11 |= i21;
        }
        if ((i10 & 384) == 0) {
            if (rVar.h(z3)) {
                i20 = 256;
            } else {
                i20 = 128;
            }
            i11 |= i20;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.i(aVar)) {
                i19 = 2048;
            } else {
                i19 = 1024;
            }
            i11 |= i19;
        }
        if ((i10 & 24576) == 0) {
            if (rVar.h(z10)) {
                i18 = 16384;
            } else {
                i18 = 8192;
            }
            i11 |= i18;
        }
        if ((196608 & i10) == 0) {
            if (rVar.h(z11)) {
                i17 = 131072;
            } else {
                i17 = 65536;
            }
            i11 |= i17;
        }
        if ((1572864 & i10) == 0) {
            if (rVar.h(z12)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i11 |= i16;
        }
        if ((12582912 & i10) == 0) {
            if (rVar.h(false)) {
                i15 = 8388608;
            } else {
                i15 = 4194304;
            }
            i11 |= i15;
        }
        if ((100663296 & i10) == 0) {
            if (rVar.g(str2)) {
                i14 = 67108864;
            } else {
                i14 = 33554432;
            }
            i11 |= i14;
        }
        if ((805306368 & i10) == 0) {
            if (rVar.g(a1Var)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i11 |= i13;
        }
        if ((306783379 & i11) != 306783378) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (rVar.T(i11 & 1, z13)) {
            if ((234881024 & i11) == 67108864) {
                z14 = true;
            } else {
                z14 = false;
            }
            Object Q = rVar.Q();
            if (z14 || Q == k2.m.f5607a) {
                Q = new com.oxprobabillity.hardtack.x2(str2, 9);
                rVar.m0(Q);
            }
            y2.r b10 = f4.p.b(oVar, true, (r8.c) Q);
            f3.o0 a10 = m5.a(j2.g.f5287f, rVar);
            int i24 = i11 >> 6;
            if (z3) {
                if (z11) {
                    j7 = a1Var.f4061r;
                } else {
                    j7 = a1Var.f4062s;
                }
            } else {
                j7 = f3.s.f3585f;
            }
            long j9 = j7;
            if (z10) {
                rVar.c0(-1319856736);
                B = a1.m1.a(j9, g5.i(j2.m.R, rVar), null, rVar, 0, 12);
                rVar.q(false);
            } else {
                rVar.c0(-1319630064);
                B = k2.s.B(new f3.s(j9), rVar);
                rVar.q(false);
            }
            long j10 = ((f3.s) B.getValue()).f3588a;
            if (z12 && !z3) {
                i12 = i24;
                uVar = new d1.u(j2.g.f5293l, new f3.q0(a1Var.f4064u));
            } else {
                i12 = i24;
                uVar = null;
            }
            r6.b(z3, aVar, b10, z11, a10, j10, uVar, s2.i.c(1126347158, new d2(str, a1Var, z12, z3, z11), rVar), rVar, i12 & 7294, 1472);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.r1
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q2.e(str, z3, aVar, z10, z11, z12, str2, a1Var, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void f(y2.r rVar, int i10, r8.c cVar, a1 a1Var, k2.r rVar2, int i11) {
        int i12;
        int i13;
        int i14;
        boolean z3;
        rVar2.d0(-1461252485);
        if (rVar2.e(i10)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i15 = i12 | i11;
        if (rVar2.i(cVar)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i16 = i15 | i13;
        if (rVar2.g(a1Var)) {
            i14 = 2048;
        } else {
            i14 = 1024;
        }
        int i17 = i16 | i14;
        if ((i17 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i17 & 1, z3)) {
            k2.s.a(s0.f4347a.a(new f3.s(a1Var.f4047c)), s2.i.c(-1734512197, new e2(i10, cVar, rVar), rVar2), rVar2, 56);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.j2(rVar, i10, cVar, a1Var, i11);
        }
    }

    public static final void g(l1.w wVar, final Long l10, final r8.c cVar, final r8.c cVar2, final i2.w wVar2, final x8.d dVar, final h1 h1Var, final j5 j5Var, final a1 a1Var, k2.r rVar, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z3;
        boolean z10;
        Object fVar;
        int i19;
        final l1.w wVar3 = wVar;
        rVar.d0(-1994757941);
        if (rVar.g(wVar3)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i20 = i10 | i11;
        if ((i10 & 48) == 0) {
            if (rVar.g(l10)) {
                i19 = 32;
            } else {
                i19 = 16;
            }
            i20 |= i19;
        }
        if (rVar.i(cVar)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i21 = i20 | i12;
        if (rVar.i(cVar2)) {
            i13 = 2048;
        } else {
            i13 = 1024;
        }
        int i22 = i21 | i13;
        if (rVar.i(wVar2)) {
            i14 = 16384;
        } else {
            i14 = 8192;
        }
        int i23 = i22 | i14;
        if (rVar.i(dVar)) {
            i15 = 131072;
        } else {
            i15 = 65536;
        }
        int i24 = i23 | i15;
        if (rVar.g(h1Var)) {
            i16 = 1048576;
        } else {
            i16 = 524288;
        }
        int i25 = i24 | i16;
        if (rVar.g(j5Var)) {
            i17 = 8388608;
        } else {
            i17 = 4194304;
        }
        int i26 = i25 | i17;
        if (rVar.g(a1Var)) {
            i18 = 67108864;
        } else {
            i18 = 33554432;
        }
        int i27 = i26 | i18;
        boolean z11 = false;
        if ((38347923 & i27) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i27 & 1, z3)) {
            i2.v b10 = wVar2.b();
            boolean g5 = rVar.g(dVar);
            Object Q = rVar.Q();
            k2.f fVar2 = k2.m.f5607a;
            if (g5 || Q == fVar2) {
                Q = ((i2.y) wVar2).e(LocalDate.of(dVar.P, 1, 1));
                rVar.m0(Q);
            }
            c7.a(l8.a(j2.g.f5289h, rVar), s2.i.c(1504086906, new h2(wVar3, dVar, wVar2, (i2.z) Q, cVar, b10, l10, h1Var, j5Var, a1Var), rVar), rVar, 48);
            if ((i27 & 14) == 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            if ((i27 & 7168) == 2048) {
                z11 = true;
            }
            boolean i28 = z10 | z11 | rVar.i(wVar2) | rVar.i(dVar);
            Object Q2 = rVar.Q();
            if (!i28 && Q2 != fVar2) {
                fVar = Q2;
                wVar3 = wVar;
            } else {
                wVar3 = wVar;
                fVar = new b1.f(wVar3, cVar2, wVar2, dVar, null, 17);
                rVar.m0(fVar);
            }
            k2.s.h(wVar3, rVar, (r8.e) fVar);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: h2.n1
                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    q2.g(l1.w.this, l10, cVar, cVar2, wVar2, dVar, h1Var, j5Var, a1Var, (k2.r) obj, k2.s.G(i10 | 1));
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void h(r8.a aVar, k3.e eVar, String str, y2.r rVar, boolean z3, k2.r rVar2, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        int i17;
        int i18;
        boolean z11;
        y2.r rVar3;
        boolean z12;
        y2.r rVar4;
        rVar2.d0(-368059805);
        if (rVar2.i(aVar)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i19 = i10 | i12;
        if (rVar2.g(eVar)) {
            i13 = 32;
        } else {
            i13 = 16;
        }
        int i20 = i19 | i13;
        if (rVar2.g(str)) {
            i14 = 256;
        } else {
            i14 = 128;
        }
        int i21 = i20 | i14;
        int i22 = i11 & 8;
        if (i22 != 0) {
            i16 = i21 | 3072;
        } else {
            if (rVar2.g(rVar)) {
                i15 = 2048;
            } else {
                i15 = 1024;
            }
            i16 = i21 | i15;
        }
        int i23 = i11 & 16;
        if (i23 != 0) {
            i18 = i16 | 24576;
            z10 = z3;
        } else {
            z10 = z3;
            if (rVar2.h(z10)) {
                i17 = 16384;
            } else {
                i17 = 8192;
            }
            i18 = i16 | i17;
        }
        if ((i18 & 9363) != 9362) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (rVar2.T(i18 & 1, z11)) {
            if (i22 != 0) {
                rVar4 = y2.o.f9663a;
            } else {
                rVar4 = rVar;
            }
            if (i23 != 0) {
                z10 = true;
            }
            boolean z13 = z10;
            f8.b(c8.a(rVar2), s2.i.c(-456272562, new i2(str, 0), rVar2), f8.c(rVar2), null, false, s2.i.c(-1124908186, new j2(aVar, rVar4, z13, eVar, str), rVar2), rVar2, 100663344);
            rVar3 = rVar4;
            z12 = z13;
        } else {
            rVar2.W();
            rVar3 = rVar;
            z12 = z10;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new yl(aVar, eVar, str, rVar3, z12, i10, i11);
        }
    }

    public static final void i(final i2.z zVar, final r8.c cVar, final long j7, final Long l10, final h1 h1Var, final j5 j5Var, final a1 a1Var, final Locale locale, k2.r rVar, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z3;
        k2.r rVar2;
        int i19;
        int i20;
        int i21;
        k2.r rVar3;
        y2.o oVar;
        boolean z10;
        y2.o oVar2;
        boolean z11;
        String sb2;
        boolean z12;
        boolean z13;
        i2.z zVar2 = zVar;
        Object obj = cVar;
        Long l11 = l10;
        h1 h1Var2 = h1Var;
        k2.r rVar4 = rVar;
        rVar4.d0(-333300603);
        if (rVar4.g(zVar2)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i22 = i10 | i11;
        if (rVar4.i(obj)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i23 = i22 | i12;
        if (rVar4.f(j7)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i24 = i23 | i13;
        if (rVar4.g(l11)) {
            i14 = 2048;
        } else {
            i14 = 1024;
        }
        int i25 = i24 | i14;
        if (rVar4.g(h1Var2)) {
            i15 = 1048576;
        } else {
            i15 = 524288;
        }
        int i26 = i25 | i15;
        if (rVar4.g(j5Var)) {
            i16 = 8388608;
        } else {
            i16 = 4194304;
        }
        int i27 = i26 | i16;
        a1 a1Var2 = a1Var;
        if (rVar4.g(a1Var2)) {
            i17 = 67108864;
        } else {
            i17 = 33554432;
        }
        int i28 = i27 | i17;
        if (rVar4.i(locale)) {
            i18 = 536870912;
        } else {
            i18 = 268435456;
        }
        int i29 = i28 | i18;
        if ((306783379 & i29) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar4.T(i29 & 1, z3)) {
            rVar4.c0(606771165);
            rVar4.q(false);
            float f10 = f4324a * 6;
            y2.o oVar3 = y2.o.f9663a;
            y2.r e10 = j1.u1.i(oVar3, f10).e(oVar3);
            j1.x a10 = j1.w.a(j1.j.f5015f, y2.c.f9650b0, rVar4, 6);
            int hashCode = Long.hashCode(rVar4.T);
            k2.o1 m10 = rVar4.m();
            y2.r c10 = y2.a.c(rVar4, e10);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar4.f0();
            if (rVar4.S) {
                rVar4.l(fVar);
            } else {
                rVar4.p0();
            }
            k2.s.D(a10, rVar4, x3.g.f9320f);
            k2.s.D(m10, rVar4, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar4.S || !s8.j.b(rVar4.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar4, hashCode, eVar);
            }
            k2.s.D(c10, rVar4, x3.g.f9319d);
            rVar4.c0(-680088486);
            int i30 = 0;
            int i31 = 0;
            int i32 = 6;
            while (i31 < i32) {
                j1.d0 d0Var = j1.u1.f5062a;
                j1.p1 a11 = j1.n1.a(j1.j.f5015f, y2.c.Z, rVar4, 54);
                int hashCode2 = Long.hashCode(rVar4.T);
                k2.o1 m11 = rVar4.m();
                y2.r c11 = y2.a.c(rVar4, d0Var);
                x3.h.O.getClass();
                int i33 = i30;
                x3.f fVar2 = x3.g.f9317b;
                rVar4.f0();
                int i34 = i31;
                if (rVar4.S) {
                    rVar4.l(fVar2);
                } else {
                    rVar4.p0();
                }
                k2.s.D(a11, rVar4, x3.g.f9320f);
                k2.s.D(m11, rVar4, x3.g.e);
                x3.e eVar2 = x3.g.f9321g;
                if (rVar4.S || !s8.j.b(rVar4.Q(), Integer.valueOf(hashCode2))) {
                    e2.a.s(hashCode2, rVar4, hashCode2, eVar2);
                }
                k2.s.D(c11, rVar4, x3.g.f9319d);
                rVar4.c0(1542622325);
                int i35 = i33;
                int i36 = 0;
                while (i36 < 7) {
                    int i37 = zVar2.f4639d;
                    if (i35 < i37 || i35 >= i37 + zVar2.f4638c) {
                        i19 = i35;
                        i20 = i36;
                        i21 = i29;
                        rVar3 = rVar4;
                        oVar = oVar3;
                        rVar3.c0(576825328);
                        y2.r p5 = j1.u1.p(oVar, j2.g.f5288g, j2.g.e, 0.0f, 12);
                        k2.v2 v2Var = g3.f4148c;
                        j1.d.g(rVar3, j1.u1.n(p5, ((u4.f) rVar3.k(v2Var)).P, ((u4.f) rVar3.k(v2Var)).P));
                        rVar3.q(false);
                    } else {
                        rVar4.c0(577914947);
                        int i38 = i35 - zVar2.f4639d;
                        i19 = i35;
                        i20 = i36;
                        long j9 = (i38 * 86400000) + zVar2.e;
                        if (j9 == j7) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (l11 != null && j9 == l11.longValue()) {
                            oVar2 = oVar3;
                            z11 = true;
                        } else {
                            oVar2 = oVar3;
                            z11 = false;
                        }
                        rVar4.c0(578890300);
                        rVar4.q(false);
                        StringBuilder sb3 = new StringBuilder();
                        rVar4.c0(974838827);
                        rVar4.q(false);
                        if (z10) {
                            rVar4.c0(1416920485);
                            if (sb3.length() > 0) {
                                sb3.append(", ");
                            }
                            sb3.append(i2.h.l(2131624006, rVar4));
                            rVar4.q(false);
                            i21 = i29;
                        } else {
                            i21 = i29;
                            rVar4.c0(975029291);
                            rVar4.q(false);
                        }
                        if (sb3.length() == 0) {
                            sb2 = null;
                        } else {
                            sb2 = sb3.toString();
                        }
                        String a12 = h1Var2.a(Long.valueOf(j9), locale, true);
                        if (a12 == null) {
                            a12 = BuildConfig.FLAVOR;
                        }
                        String a13 = d0.a(i38 + 1, locale, 7);
                        if ((i21 & 112) == 32) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        boolean f11 = z12 | rVar4.f(j9);
                        Object Q = rVar4.Q();
                        k2.f fVar3 = k2.m.f5607a;
                        if (f11 || Q == fVar3) {
                            Q = new p1(obj, j9, 0);
                            rVar4.m0(Q);
                        }
                        r8.a aVar = (r8.a) Q;
                        boolean f12 = rVar4.f(j9);
                        if ((i21 & 29360128) == 8388608) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        boolean z14 = z13 | f12;
                        Object Q2 = rVar4.Q();
                        if (z14 || Q2 == fVar3) {
                            j5Var.getClass();
                            Q2 = Boolean.valueOf(j5Var.a(j9));
                            rVar4.m0(Q2);
                        }
                        boolean booleanValue = ((Boolean) Q2).booleanValue();
                        if (sb2 != null) {
                            a12 = e2.a.j(sb2, ", ", a12);
                        }
                        k2.r rVar5 = rVar4;
                        oVar = oVar2;
                        e(a13, z11, aVar, z11, booleanValue, z10, a12, a1Var2, rVar5, ((i21 << 3) & 1879048192) | 48);
                        rVar3 = rVar5;
                        rVar3.q(false);
                    }
                    zVar2 = zVar;
                    obj = cVar;
                    l11 = l10;
                    a1Var2 = a1Var;
                    oVar3 = oVar;
                    rVar4 = rVar3;
                    i35 = i19 + 1;
                    i36 = i20 + 1;
                    i29 = i21;
                    h1Var2 = h1Var;
                }
                k2.r rVar6 = rVar4;
                rVar6.q(false);
                rVar6.q(true);
                zVar2 = zVar;
                obj = cVar;
                l11 = l10;
                a1Var2 = a1Var;
                rVar4 = rVar6;
                i31 = i34 + 1;
                i32 = 6;
                i30 = i35;
                h1Var2 = h1Var;
            }
            rVar2 = rVar4;
            rVar2.q(false);
            rVar2.q(true);
        } else {
            rVar2 = rVar4;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(cVar, j7, l10, h1Var, j5Var, a1Var, locale, i10) { // from class: h2.q1
                public final /* synthetic */ r8.c Q;
                public final /* synthetic */ long R;
                public final /* synthetic */ Long S;
                public final /* synthetic */ h1 T;
                public final /* synthetic */ j5 U;
                public final /* synthetic */ a1 V;
                public final /* synthetic */ Locale W;

                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int G = k2.s.G(221185);
                    q2.i(i2.z.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, (k2.r) obj2, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void j(y2.r rVar, final boolean z3, final boolean z10, final boolean z11, final String str, final r8.a aVar, final r8.a aVar2, final r8.a aVar3, final a1 a1Var, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z12;
        y2.r rVar3;
        j1.g gVar;
        rVar2.d0(-773929258);
        if (rVar2.h(z3)) {
            i11 = 32;
        } else {
            i11 = 16;
        }
        int i19 = i10 | i11;
        if (rVar2.h(z10)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i20 = i19 | i12;
        if (rVar2.h(z11)) {
            i13 = 2048;
        } else {
            i13 = 1024;
        }
        int i21 = i20 | i13;
        if (rVar2.g(str)) {
            i14 = 16384;
        } else {
            i14 = 8192;
        }
        int i22 = i21 | i14;
        if (rVar2.i(aVar)) {
            i15 = 131072;
        } else {
            i15 = 65536;
        }
        int i23 = i22 | i15;
        if (rVar2.i(aVar2)) {
            i16 = 1048576;
        } else {
            i16 = 524288;
        }
        int i24 = i23 | i16;
        if (rVar2.i(aVar3)) {
            i17 = 8388608;
        } else {
            i17 = 4194304;
        }
        int i25 = i24 | i17;
        if (rVar2.g(a1Var)) {
            i18 = 67108864;
        } else {
            i18 = 33554432;
        }
        int i26 = i25 | i18;
        if ((38347923 & i26) != 38347922) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (rVar2.T(i26 & 1, z12)) {
            rVar3 = rVar;
            y2.r i27 = j1.u1.i(rVar3.e(j1.u1.f5062a), f4325b);
            if (z11) {
                gVar = j1.j.f5011a;
            } else {
                gVar = j1.j.f5016g;
            }
            j1.p1 a10 = j1.n1.a(gVar, y2.c.Z, rVar2, 48);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, i27);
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
            x3.e eVar = x3.g.f9321g;
            if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar2, hashCode, eVar);
            }
            k2.s.D(c10, rVar2, x3.g.f9319d);
            o(aVar3, z11, null, s2.i.c(619076006, new b0(3, str, a1Var), rVar2), rVar2, ((i26 >> 6) & 112) | ((i26 >> 21) & 14) | 3072);
            if (!z11) {
                rVar2.c0(281624840);
                k2.s.a(s0.f4347a.a(new f3.s(a1Var.f4049f)), s2.i.c(-128317193, new k2(aVar2, z10, aVar, z3), rVar2), rVar2, 56);
                rVar2.q(false);
            } else {
                rVar2.c0(282432080);
                rVar2.q(false);
            }
            rVar2.q(true);
        } else {
            rVar3 = rVar;
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            final y2.r rVar4 = rVar3;
            u10.f5679d = new r8.e(z3, z10, z11, str, aVar, aVar2, aVar3, a1Var, i10) { // from class: h2.m1
                public final /* synthetic */ boolean Q;
                public final /* synthetic */ boolean R;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ String T;
                public final /* synthetic */ r8.a U;
                public final /* synthetic */ r8.a V;
                public final /* synthetic */ r8.a W;
                public final /* synthetic */ a1 X;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(7);
                    q2.j(y2.r.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void k(final Long l10, final long j7, final int i10, final r8.c cVar, final r8.c cVar2, final i2.w wVar, final x8.d dVar, final h1 h1Var, final j5 j5Var, final a1 a1Var, final d3.v vVar, k2.r rVar, final int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z3;
        rVar.d0(-2053685029);
        char c10 = 4;
        if (rVar.g(l10)) {
            i12 = 4;
        } else {
            i12 = 2;
        }
        int i22 = i11 | i12;
        if (rVar.f(j7)) {
            i13 = 32;
        } else {
            i13 = 16;
        }
        int i23 = i22 | i13;
        if (rVar.e(i10)) {
            i14 = 256;
        } else {
            i14 = 128;
        }
        int i24 = i23 | i14;
        if (rVar.i(cVar)) {
            i15 = 2048;
        } else {
            i15 = 1024;
        }
        int i25 = i24 | i15;
        if (rVar.i(cVar2)) {
            i16 = 16384;
        } else {
            i16 = 8192;
        }
        int i26 = i25 | i16;
        if (rVar.i(wVar)) {
            i17 = 131072;
        } else {
            i17 = 65536;
        }
        int i27 = i26 | i17;
        if (rVar.i(dVar)) {
            i18 = 1048576;
        } else {
            i18 = 524288;
        }
        int i28 = i27 | i18;
        if (rVar.g(h1Var)) {
            i19 = 8388608;
        } else {
            i19 = 4194304;
        }
        int i29 = i28 | i19;
        if (rVar.g(j5Var)) {
            i20 = 67108864;
        } else {
            i20 = 33554432;
        }
        int i30 = i29 | i20;
        if (rVar.g(a1Var)) {
            i21 = 536870912;
        } else {
            i21 = 268435456;
        }
        int i31 = i30 | i21;
        if (!rVar.g(vVar)) {
            c10 = 2;
        }
        char c11 = c10;
        if ((i31 & 306783379) == 306783378 && (c11 & 3) == 2) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (rVar.T(i31 & 1, z3)) {
            final int i32 = -((u4.c) rVar.k(y3.e1.f9699h)).P(48);
            final b1.y0 i33 = g5.i(j2.m.R, rVar);
            final b1.y0 i34 = g5.i(j2.m.S, rVar);
            j2.m mVar = j2.m.P;
            final b1.y0 i35 = g5.i(mVar, rVar);
            final b1.y0 i36 = g5.i(mVar, rVar);
            x2 x2Var = new x2(i10);
            Object Q = rVar.Q();
            Object obj = k2.m.f5607a;
            if (Q == obj) {
                Q = new z(3);
                rVar.m0(Q);
            }
            y2.r b10 = f4.p.b(y2.o.f9663a, false, (r8.c) Q);
            boolean i37 = rVar.i(i35) | rVar.i(i33) | rVar.i(i34) | rVar.e(i32) | rVar.i(i36);
            Object Q2 = rVar.Q();
            if (i37 || Q2 == obj) {
                Q2 = new r8.c() { // from class: h2.v1
                    @Override // r8.c
                    public final Object g(Object obj2) {
                        a1.o0 o0Var;
                        int i38 = ((x2) ((a1.y) obj2).c()).f4452a;
                        b1.y0 y0Var = b1.y0.this;
                        b1.y0 y0Var2 = i33;
                        b1.y0 y0Var3 = i34;
                        int i39 = i32;
                        if (i38 == 1) {
                            z zVar = new z(4);
                            b1.z1 z1Var = a1.z0.f102a;
                            a1.e1 a10 = new a1.e1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0(zVar, 3), y0Var), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.a(y0Var2, 2));
                            a1.f1 a11 = a1.z0.b(y0Var3, 2).a(new a1.f1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0(new com.oxprobabillity.hardtack.c(i39, 5), 5), y0Var), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)));
                            int i40 = a1.p.f71b;
                            o0Var = new a1.o0(a10, a11);
                        } else {
                            com.oxprobabillity.hardtack.c cVar3 = new com.oxprobabillity.hardtack.c(i39, 5);
                            b1.z1 z1Var2 = a1.z0.f102a;
                            a1.e1 a12 = new a1.e1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0(cVar3, 3), y0Var), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.a(y0Var2, 2));
                            a1.f1 a13 = new a1.f1(new a1.r1((a1.g1) null, new a1.o1(new a1.y0(new z(4), 5), y0Var), (a1.n0) null, (a1.l1) null, (LinkedHashMap) null, 125)).a(a1.z0.b(y0Var3, 2));
                            int i41 = a1.p.f71b;
                            o0Var = new a1.o0(a12, a13);
                        }
                        o0Var.f67d = new a1.n1(new a9.v(23, i36));
                        return o0Var;
                    }
                };
                rVar.m0(Q2);
            }
            a1.p.b(x2Var, b10, (r8.c) Q2, null, "DatePickerDisplayModeAnimation", null, s2.i.c(1838500091, new l2(l10, j7, cVar, cVar2, wVar, dVar, h1Var, j5Var, a1Var, vVar), rVar), rVar, ((i31 >> 6) & 14) | 1597440, 40);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(l10, j7, i10, cVar, cVar2, wVar, dVar, h1Var, j5Var, a1Var, vVar, i11) { // from class: h2.w1
                public final /* synthetic */ Long P;
                public final /* synthetic */ long Q;
                public final /* synthetic */ int R;
                public final /* synthetic */ r8.c S;
                public final /* synthetic */ r8.c T;
                public final /* synthetic */ i2.w U;
                public final /* synthetic */ x8.d V;
                public final /* synthetic */ h1 W;
                public final /* synthetic */ j5 X;
                public final /* synthetic */ a1 Y;
                public final /* synthetic */ d3.v Z;

                @Override // r8.e
                public final Object e(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int G = k2.s.G(1);
                    q2.k(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, (k2.r) obj2, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void l(a1 a1Var, i2.w wVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        a1 a1Var2 = a1Var;
        k2.r rVar2 = rVar;
        rVar2.d0(-1849465391);
        if ((i10 & 6) == 0) {
            if (rVar2.g(a1Var2)) {
                i13 = 4;
            } else {
                i13 = 2;
            }
            i11 = i10 | i13;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.i(wVar)) {
                i12 = 32;
            } else {
                i12 = 16;
            }
            i11 |= i12;
        }
        boolean z10 = false;
        boolean z11 = true;
        if ((i11 & 19) != 18) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i11 & 1, z3)) {
            i2.y yVar = (i2.y) wVar;
            int i14 = yVar.f4634c;
            ArrayList arrayList = yVar.f4635d;
            ArrayList arrayList2 = new ArrayList();
            int i15 = i14 - 1;
            int size = arrayList.size();
            for (int i16 = i15; i16 < size; i16++) {
                arrayList2.add(arrayList.get(i16));
            }
            for (int i17 = 0; i17 < i15; i17++) {
                arrayList2.add(arrayList.get(i17));
            }
            i4.p0 a10 = l8.a(j2.g.f5305x, rVar2);
            float f10 = 0.0f;
            y2.r e10 = j1.u1.b(0.0f, f4324a, 1).e(j1.u1.f5062a);
            j1.p1 a11 = j1.n1.a(j1.j.f5015f, y2.c.Z, rVar2, 54);
            int hashCode = Long.hashCode(rVar2.T);
            k2.o1 m10 = rVar2.m();
            y2.r c10 = y2.a.c(rVar2, e10);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar2.f0();
            if (rVar2.S) {
                rVar2.l(fVar);
            } else {
                rVar2.p0();
            }
            k2.s.D(a11, rVar2, x3.g.f9320f);
            k2.s.D(m10, rVar2, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar2, hashCode, eVar);
            }
            k2.s.D(c10, rVar2, x3.g.f9319d);
            rVar2.c0(24563235);
            int size2 = arrayList2.size();
            int i18 = 0;
            while (i18 < size2) {
                c8.j jVar = (c8.j) arrayList2.get(i18);
                boolean g5 = rVar2.g(jVar);
                Object Q = rVar2.Q();
                if (g5 || Q == k2.m.f5607a) {
                    Q = new k1(0, jVar);
                    rVar2.m0(Q);
                }
                y2.o oVar = y2.o.f9663a;
                y2.r p5 = j1.u1.p(f4.p.a(oVar, (r8.c) Q), j2.g.f5288g, j2.g.e, f10, 12);
                k2.v2 v2Var = g3.f4148c;
                y2.r n9 = j1.u1.n(p5, ((u4.f) rVar2.k(v2Var)).P, ((u4.f) rVar2.k(v2Var)).P);
                v3.n0 d10 = j1.q.d(y2.c.T, z10);
                int hashCode2 = Long.hashCode(rVar2.T);
                k2.o1 m11 = rVar2.m();
                y2.r c11 = y2.a.c(rVar2, n9);
                x3.h.O.getClass();
                x3.f fVar2 = x3.g.f9317b;
                rVar2.f0();
                if (rVar2.S) {
                    rVar2.l(fVar2);
                } else {
                    rVar2.p0();
                }
                k2.s.D(d10, rVar2, x3.g.f9320f);
                k2.s.D(m11, rVar2, x3.g.e);
                x3.e eVar2 = x3.g.f9321g;
                if (rVar2.S || !s8.j.b(rVar2.Q(), Integer.valueOf(hashCode2))) {
                    e2.a.s(hashCode2, rVar2, hashCode2, eVar2);
                }
                k2.s.D(c11, rVar2, x3.g.f9319d);
                boolean z12 = z11;
                c7.b((String) jVar.Q, j1.u1.t(oVar, 3), a1Var2.f4048d, 0L, 0L, new t4.k(3), 0L, 0, false, 0, 0, a10, rVar, 48, 0, 130040);
                rVar2 = rVar;
                rVar2.q(z12);
                i18++;
                z10 = false;
                z11 = z12;
                arrayList2 = arrayList2;
                f10 = 0.0f;
                size2 = size2;
                a1Var2 = a1Var;
            }
            rVar2.q(z10);
            rVar2.q(z11);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new b1.j1(a1Var, wVar, i10, 7);
        }
    }

    public static final void m(final String str, final y2.r rVar, final boolean z3, final boolean z10, final r8.a aVar, final String str2, final a1 a1Var, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        long j7;
        rVar2.d0(-1153850597);
        if (rVar2.g(str)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i18 = i10 | i11;
        if (rVar2.h(z3)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i19 = i18 | i12;
        if (rVar2.h(z10)) {
            i13 = 2048;
        } else {
            i13 = 1024;
        }
        int i20 = i19 | i13;
        if (rVar2.i(aVar)) {
            i14 = 16384;
        } else {
            i14 = 8192;
        }
        int i21 = i20 | i14;
        if (rVar2.h(true)) {
            i15 = 131072;
        } else {
            i15 = 65536;
        }
        int i22 = i21 | i15;
        if (rVar2.g(str2)) {
            i16 = 1048576;
        } else {
            i16 = 524288;
        }
        int i23 = i22 | i16;
        if (rVar2.g(a1Var)) {
            i17 = 8388608;
        } else {
            i17 = 4194304;
        }
        int i24 = i23 | i17;
        if ((4793491 & i24) != 4793490) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (rVar2.T(i24 & 1, z11)) {
            if ((i24 & 7168) == 2048) {
                z12 = true;
            } else {
                z12 = false;
            }
            if ((i24 & 896) == 256) {
                z13 = true;
            } else {
                z13 = false;
            }
            boolean z15 = z12 | z13;
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (z15 || Q == fVar) {
                if (z10 && !z3) {
                    Q = new d1.u(j2.g.f5293l, new f3.q0(a1Var.f4064u));
                } else {
                    Q = null;
                }
                rVar2.m0(Q);
            }
            d1.u uVar = (d1.u) Q;
            if ((3670016 & i24) == 1048576) {
                z14 = true;
            } else {
                z14 = false;
            }
            Object Q2 = rVar2.Q();
            if (z14 || Q2 == fVar) {
                Q2 = new com.oxprobabillity.hardtack.x2(str2, 10);
                rVar2.m0(Q2);
            }
            y2.r b10 = f4.p.b(rVar, true, (r8.c) Q2);
            f3.o0 a10 = m5.a(j2.g.D, rVar2);
            int i25 = i24 >> 6;
            int i26 = i25 & 14;
            if (z3) {
                j7 = a1Var.f4055l;
            } else {
                j7 = f3.s.f3585f;
            }
            r6.b(z3, aVar, b10, true, a10, ((f3.s) a1.m1.a(j7, g5.i(j2.m.R, rVar2), null, rVar2, 0, 12).getValue()).f3588a, uVar, s2.i.c(-564400443, new k2(str, a1Var, z10, z3), rVar2), rVar2, i26 | ((i24 >> 9) & 112) | (i25 & 7168), 1472);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(str, rVar, z3, z10, aVar, str2, a1Var, i10) { // from class: h2.s1
                public final /* synthetic */ String P;
                public final /* synthetic */ y2.r Q;
                public final /* synthetic */ boolean R;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ r8.a T;
                public final /* synthetic */ String U;
                public final /* synthetic */ a1 V;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(49);
                    q2.m(this.P, this.Q, this.R, this.S, this.T, this.U, this.V, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void n(final y2.r rVar, final long j7, final r8.c cVar, final j5 j5Var, final i2.w wVar, final x8.d dVar, final a1 a1Var, k2.r rVar2, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z3;
        rVar2.d0(-1286899812);
        if (rVar2.f(j7)) {
            i11 = 32;
        } else {
            i11 = 16;
        }
        int i17 = i10 | i11;
        if (rVar2.i(cVar)) {
            i12 = 256;
        } else {
            i12 = 128;
        }
        int i18 = i17 | i12;
        if (rVar2.g(j5Var)) {
            i13 = 2048;
        } else {
            i13 = 1024;
        }
        int i19 = i18 | i13;
        if (rVar2.i(wVar)) {
            i14 = 16384;
        } else {
            i14 = 8192;
        }
        int i20 = i19 | i14;
        if (rVar2.i(dVar)) {
            i15 = 131072;
        } else {
            i15 = 65536;
        }
        int i21 = i20 | i15;
        if (rVar2.g(a1Var)) {
            i16 = 1048576;
        } else {
            i16 = 524288;
        }
        int i22 = i21 | i16;
        if ((599187 & i22) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i22 & 1, z3)) {
            c7.a(l8.a(j2.g.A, rVar2), s2.i.c(1301915789, new o2(wVar, j7, dVar, rVar, a1Var, cVar, j5Var), rVar2), rVar2, 48);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(j7, cVar, j5Var, wVar, dVar, a1Var, i10) { // from class: h2.o1
                public final /* synthetic */ long Q;
                public final /* synthetic */ r8.c R;
                public final /* synthetic */ j5 S;
                public final /* synthetic */ i2.w T;
                public final /* synthetic */ x8.d U;
                public final /* synthetic */ a1 V;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(7);
                    q2.n(y2.r.this, this.Q, this.R, this.S, this.T, this.U, this.V, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void o(r8.a aVar, boolean z3, y2.r rVar, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        boolean z10;
        y2.r rVar3;
        int i12;
        int i13;
        int i14;
        rVar2.d0(-709923073);
        if ((i10 & 6) == 0) {
            if (rVar2.i(aVar)) {
                i14 = 4;
            } else {
                i14 = 2;
            }
            i11 = i14 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.h(z3)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i11 |= i13;
        }
        int i15 = i11 | 384;
        if ((i10 & 3072) == 0) {
            if (rVar2.i(dVar)) {
                i12 = 2048;
            } else {
                i12 = 1024;
            }
            i15 |= i12;
        }
        if ((i15 & 1171) != 1170) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar2.T(i15 & 1, z10)) {
            r1.d dVar2 = r1.e.f7867a;
            j1.j1 j1Var = v.f4397a;
            y2.o oVar = y2.o.f9663a;
            g5.g(aVar, oVar, false, dVar2, v.b(0L, ((f3.s) rVar2.k(s0.f4347a)).f3588a, rVar2, 13), null, s2.i.c(1899489890, new p2(dVar, z3), rVar2), rVar2, (i15 & 14) | 807075840 | ((i15 >> 3) & 112), 388);
            rVar3 = oVar;
        } else {
            rVar2.W();
            rVar3 = rVar;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.x4(aVar, z3, rVar3, dVar, i10, 1);
        }
    }
}
