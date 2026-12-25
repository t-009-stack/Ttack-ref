package h2;

import android.view.View;
import com.oxprobabillity.hardtack.jo;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g5 {

    /* renamed from: a, reason: collision with root package name */
    public static final g2.b f4149a = new Object();

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(r8.a r22, s2.d r23, y2.r r24, r8.e r25, r8.e r26, r8.e r27, f3.o0 r28, long r29, long r31, long r33, long r35, float r37, y4.t r38, k2.r r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.g5.a(r8.a, s2.d, y2.r, r8.e, r8.e, r8.e, f3.o0, long, long, long, long, float, y4.t, k2.r, int, int):void");
    }

    public static final void b(r8.a aVar, y2.r rVar, boolean z3, f3.o0 o0Var, u uVar, g5 g5Var, j1.j1 j1Var, s2.d dVar, k2.r rVar2, int i10) {
        int i11;
        f3.o0 o0Var2;
        long j7;
        long j9;
        boolean z10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        rVar2.d0(-1310015664);
        int i20 = 4;
        if ((i10 & 6) == 0) {
            if (!rVar2.i(aVar)) {
                i20 = 2;
            }
            i11 = i10 | i20;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar2.g(rVar)) {
                i19 = 32;
            } else {
                i19 = 16;
            }
            i11 |= i19;
        }
        int i21 = 256;
        if ((i10 & 384) == 0) {
            if (!rVar2.h(z3)) {
                i21 = 128;
            }
            i11 |= i21;
        }
        if ((i10 & 3072) == 0) {
            o0Var2 = o0Var;
            if (rVar2.g(o0Var2)) {
                i18 = 2048;
            } else {
                i18 = 1024;
            }
            i11 |= i18;
        } else {
            o0Var2 = o0Var;
        }
        if ((i10 & 24576) == 0) {
            if (rVar2.g(uVar)) {
                i17 = 16384;
            } else {
                i17 = 8192;
            }
            i11 |= i17;
        }
        if ((196608 & i10) == 0) {
            if (rVar2.g(g5Var)) {
                i16 = 131072;
            } else {
                i16 = 65536;
            }
            i11 |= i16;
        }
        if ((1572864 & i10) == 0) {
            if (rVar2.g(null)) {
                i15 = 1048576;
            } else {
                i15 = 524288;
            }
            i11 |= i15;
        }
        if ((12582912 & i10) == 0) {
            if (rVar2.g(j1Var)) {
                i14 = 8388608;
            } else {
                i14 = 4194304;
            }
            i11 |= i14;
        }
        if ((100663296 & i10) == 0) {
            if (rVar2.g(null)) {
                i13 = 67108864;
            } else {
                i13 = 33554432;
            }
            i11 |= i13;
        }
        if ((805306368 & i10) == 0) {
            if (rVar2.i(dVar)) {
                i12 = 536870912;
            } else {
                i12 = 268435456;
            }
            i11 |= i12;
        }
        boolean z11 = true;
        if ((306783379 & i11) == 306783378) {
            z11 = false;
        }
        if (rVar2.T(i11 & 1, z11)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
            }
            rVar2.r();
            rVar2.c0(1691738187);
            Object Q = rVar2.Q();
            k2.f fVar = k2.m.f5607a;
            if (Q == fVar) {
                Q = new h1.k();
                rVar2.m0(Q);
            }
            h1.k kVar = (h1.k) Q;
            rVar2.q(false);
            if (z3) {
                j7 = uVar.f4384a;
            } else {
                j7 = uVar.f4386c;
            }
            if (z3) {
                j9 = uVar.f4385b;
            } else {
                j9 = uVar.f4387d;
            }
            long j10 = j9;
            rVar2.c0(1691921830);
            int i22 = 0;
            rVar2.q(false);
            long j11 = j7;
            float f10 = 0;
            Object Q2 = rVar2.Q();
            if (Q2 == fVar) {
                Q2 = new z(i22);
                rVar2.m0(Q2);
            }
            y2.r b10 = f4.p.b(rVar, false, (r8.c) Q2);
            s2.d c10 = s2.i.c(-535639973, new c0(j10, j1Var, dVar, 0), rVar2);
            k2.c0 c0Var = r6.f4342a;
            float f11 = 0;
            if (kVar == null) {
                rVar2.c0(-1701037204);
                Object Q3 = rVar2.Q();
                if (Q3 == fVar) {
                    Q3 = new h1.k();
                    rVar2.m0(Q3);
                }
                kVar = (h1.k) Q3;
                z10 = false;
            } else {
                z10 = false;
                rVar2.c0(2023337163);
            }
            rVar2.q(z10);
            k2.c0 c0Var2 = r6.f4342a;
            float f12 = ((u4.f) rVar2.k(c0Var2)).P + f11;
            k2.s.b(new k2.s1[]{s0.f4347a.a(new f3.s(j10)), c0Var2.a(new u4.f(f12))}, s2.i.c(849208527, new p6(b10, o0Var2, j11, f12, kVar, z3, aVar, f10, c10), rVar2), rVar2, 56);
        } else {
            rVar2.W();
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new a0(aVar, rVar, z3, o0Var, uVar, g5Var, j1Var, dVar, i10);
        }
    }

    public static final void c(y2.r rVar, float f10, final long j7, k2.r rVar2, final int i10) {
        int i11;
        boolean z3;
        rVar2.d0(75144485);
        int i12 = i10 | 54;
        if (rVar2.f(j7)) {
            i11 = 256;
        } else {
            i11 = 128;
        }
        int i13 = i12 | i11;
        boolean z10 = true;
        if ((i13 & 147) != 146) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar2.T(i13 & 1, z3)) {
            rVar2.Y();
            if ((i10 & 1) != 0 && !rVar2.C()) {
                rVar2.W();
            } else {
                f10 = y2.f4457a;
                rVar = y2.o.f9663a;
            }
            rVar2.r();
            y2.r f11 = j1.u1.f(rVar.e(j1.u1.f5062a), f10);
            if ((((i13 & 896) ^ 384) <= 256 || !rVar2.f(j7)) && (i13 & 384) != 256) {
                z10 = false;
            }
            Object Q = rVar2.Q();
            if (z10 || Q == k2.m.f5607a) {
                Q = new jo(f10, 1, j7);
                rVar2.m0(Q);
            }
            d1.n.a(f11, (r8.c) Q, rVar2, 0);
        } else {
            rVar2.W();
        }
        final y2.r rVar3 = rVar;
        final float f12 = f10;
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(f12, j7, i10) { // from class: h2.z2
                public final /* synthetic */ float Q;
                public final /* synthetic */ long R;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1);
                    g5.c(y2.r.this, this.Q, this.R, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void d(final int i10, f3.o0 o0Var, a3 a3Var, k2.r rVar, final r8.a aVar, final s2.d dVar, final y2.r rVar2, final boolean z3) {
        int i11;
        int i12;
        int i13;
        boolean z10;
        final f3.o0 o0Var2;
        final a3 a3Var2;
        int i14;
        a3 a3Var3;
        f3.o0 a10;
        int i15;
        a3 a3Var4;
        k2.r rVar3 = rVar;
        rVar3.d0(1413012038);
        if (rVar.i(aVar)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i16 = i10 | i11;
        if (rVar3.g(rVar2)) {
            i12 = 32;
        } else {
            i12 = 16;
        }
        int i17 = i16 | i12;
        if (rVar3.h(z3)) {
            i13 = 256;
        } else {
            i13 = 128;
        }
        int i18 = i17 | i13 | 91136;
        if ((599187 & i18) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar3.T(i18 & 1, z10)) {
            rVar3.Y();
            if ((i10 & 1) != 0 && !rVar3.C()) {
                rVar3.W();
                i15 = i18 & (-465921);
                a10 = o0Var;
                a3Var4 = a3Var;
            } else {
                long j7 = ((f3.s) rVar3.k(s0.f4347a)).f3588a;
                k0 k0Var = (k0) rVar3.k(l0.f4279a);
                a3 a3Var5 = k0Var.Y;
                if (a3Var5 == null) {
                    long j9 = f3.s.f3585f;
                    a3 a3Var6 = new a3(j9, j7, j9, f3.s.b(j2.w.f5416a, j7));
                    k0Var.Y = a3Var6;
                    a3Var5 = a3Var6;
                }
                long j10 = a3Var5.f4070b;
                if (f3.s.c(j10, j7)) {
                    i14 = -465921;
                    a3Var3 = a3Var5;
                } else {
                    long b10 = f3.s.b(j2.w.f5416a, j7);
                    long j11 = a3Var5.f4069a;
                    i14 = -465921;
                    long j12 = a3Var5.f4071c;
                    if (j7 == 16) {
                        j7 = j10;
                    }
                    if (b10 == 16) {
                        b10 = a3Var5.f4072d;
                    }
                    a3Var3 = new a3(j11, j7, j12, b10);
                }
                rVar3 = rVar;
                a10 = m5.a(j2.v.f5413b, rVar3);
                i15 = i18 & i14;
                a3Var4 = a3Var3;
            }
            rVar3.r();
            e((i15 & 896) | ((i15 >> 3) & 14) | ((i15 << 3) & 112) | 1769472, a10, a3Var4, rVar3, aVar, dVar, rVar2, z3);
            o0Var2 = a10;
            a3Var2 = a3Var4;
        } else {
            rVar.W();
            o0Var2 = o0Var;
            a3Var2 = a3Var;
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(i10, o0Var2, a3Var2, aVar, dVar, rVar2, z3) { // from class: h2.b3
                public final /* synthetic */ r8.a P;
                public final /* synthetic */ y2.r Q;
                public final /* synthetic */ boolean R;
                public final /* synthetic */ a3 S;
                public final /* synthetic */ f3.o0 T;
                public final /* synthetic */ s2.d U;

                {
                    this.P = aVar;
                    this.Q = rVar2;
                    this.R = z3;
                    this.S = a3Var2;
                    this.T = o0Var2;
                    this.U = dVar;
                }

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    g5.d(k2.s.G(1572865), this.T, this.S, (k2.r) obj, this.P, this.U, this.Q, this.R);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void e(int i10, f3.o0 o0Var, a3 a3Var, k2.r rVar, r8.a aVar, s2.d dVar, y2.r rVar2, boolean z3) {
        int i11;
        boolean z10;
        long j7;
        long j9;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        rVar.d0(-1134296466);
        if ((i10 & 6) == 0) {
            if (rVar.g(rVar2)) {
                i18 = 4;
            } else {
                i18 = 2;
            }
            i11 = i18 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.i(aVar)) {
                i17 = 32;
            } else {
                i17 = 16;
            }
            i11 |= i17;
        }
        if ((i10 & 384) == 0) {
            if (rVar.h(z3)) {
                i16 = 256;
            } else {
                i16 = 128;
            }
            i11 |= i16;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.g(o0Var)) {
                i15 = 2048;
            } else {
                i15 = 1024;
            }
            i11 |= i15;
        }
        if ((i10 & 24576) == 0) {
            if (rVar.g(a3Var)) {
                i14 = 16384;
            } else {
                i14 = 8192;
            }
            i11 |= i14;
        }
        if ((196608 & i10) == 0) {
            if (rVar.g(null)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i11 |= i13;
        }
        if ((1572864 & i10) == 0) {
            if (rVar.i(dVar)) {
                i12 = 1048576;
            } else {
                i12 = 524288;
            }
            i11 |= i12;
        }
        if ((599187 & i11) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (rVar.T(i11 & 1, z10)) {
            rVar.c0(977045485);
            Object Q = rVar.Q();
            if (Q == k2.m.f5607a) {
                Q = new h1.k();
                rVar.m0(Q);
            }
            h1.k kVar = (h1.k) Q;
            rVar.q(false);
            v3.k kVar2 = g3.f4146a;
            y2.r e = rVar2.e(p3.f4319a);
            float f10 = j2.v.f5414c;
            long b10 = f2.g.b(j2.v.f5415d + f10 + f10, j2.v.f5412a);
            j1.d0 d0Var = j1.u1.f5062a;
            y2.r a10 = c3.h.a(j1.u1.n(e, u4.h.b(b10), u4.h.a(b10)), o0Var);
            if (z3) {
                j7 = a3Var.f4069a;
            } else {
                j7 = a3Var.f4071c;
            }
            y2.r g5 = i2.h.g(d1.n.k(d1.n.f(a10, j7, o0Var), kVar, h5.a(0.0f, 7, false), z3, new f4.j(0), aVar, 8));
            v3.n0 d10 = j1.q.d(y2.c.T, false);
            int hashCode = Long.hashCode(rVar.T);
            k2.o1 m10 = rVar.m();
            y2.r c10 = y2.a.c(rVar, g5);
            x3.h.O.getClass();
            x3.f fVar = x3.g.f9317b;
            rVar.f0();
            if (rVar.S) {
                rVar.l(fVar);
            } else {
                rVar.p0();
            }
            k2.s.D(d10, rVar, x3.g.f9320f);
            k2.s.D(m10, rVar, x3.g.e);
            x3.e eVar = x3.g.f9321g;
            if (rVar.S || !s8.j.b(rVar.Q(), Integer.valueOf(hashCode))) {
                e2.a.s(hashCode, rVar, hashCode, eVar);
            }
            k2.s.D(c10, rVar, x3.g.f9319d);
            if (z3) {
                j9 = a3Var.f4070b;
            } else {
                j9 = a3Var.f4072d;
            }
            k2.s.a(s0.f4347a.a(new f3.s(j9)), dVar, rVar, ((i11 >> 15) & 112) | 8);
            rVar.q(true);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new e1.f(i10, o0Var, a3Var, aVar, dVar, rVar2, z3);
        }
    }

    public static final void f(final r8.a aVar, final long j7, final j4 j4Var, b1.d dVar, s2.d dVar2, k2.r rVar, int i10) {
        int i11;
        long j9;
        j4 j4Var2;
        boolean z3;
        int i12;
        u4.m mVar;
        int i13;
        boolean z10;
        boolean z11;
        Object obj;
        boolean z12;
        boolean z13;
        boolean z14;
        int i14;
        boolean i15;
        int i16;
        int i17;
        int i18;
        int i19;
        rVar.d0(766784632);
        if ((i10 & 6) == 0) {
            if (rVar.i(aVar)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i11 = i19 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            j9 = j7;
            if (rVar.f(j9)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i11 |= i18;
        } else {
            j9 = j7;
        }
        if ((i10 & 384) == 0) {
            j4Var2 = j4Var;
            if (rVar.g(j4Var2)) {
                i17 = 256;
            } else {
                i17 = 128;
            }
            i11 |= i17;
        } else {
            j4Var2 = j4Var;
        }
        if ((i10 & 3072) == 0) {
            if ((i10 & 4096) == 0) {
                i15 = rVar.g(dVar);
            } else {
                i15 = rVar.i(dVar);
            }
            if (i15) {
                i16 = 2048;
            } else {
                i16 = 1024;
            }
            i11 |= i16;
        }
        if ((i10 & 24576) == 0) {
            if (rVar.i(dVar2)) {
                i14 = 16384;
            } else {
                i14 = 8192;
            }
            i11 |= i14;
        }
        if ((i11 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            View view = (View) rVar.k(y3.k0.f9749f);
            u4.c cVar = (u4.c) rVar.k(y3.e1.f9699h);
            u4.m mVar2 = (u4.m) rVar.k(y3.e1.f9705n);
            k2.p A = k2.s.A(rVar);
            k2.z0 B = k2.s.B(dVar2, rVar);
            Object[] objArr = new Object[0];
            Object Q = rVar.Q();
            Object obj2 = k2.m.f5607a;
            if (Q == obj2) {
                i12 = i11;
                Q = new f.c(14);
                rVar.m0(Q);
            } else {
                i12 = i11;
            }
            UUID uuid = (UUID) v2.m.c(objArr, (r8.a) Q, rVar, 48);
            Object Q2 = rVar.Q();
            if (Q2 == obj2) {
                Q2 = k2.s.n(rVar);
                rVar.m0(Q2);
            }
            d9.x xVar = (d9.x) Q2;
            boolean g5 = rVar.g(view) | rVar.g(cVar);
            Object Q3 = rVar.Q();
            if (!g5 && Q3 != obj2) {
                mVar = mVar2;
                i13 = i12;
                z10 = true;
                z11 = false;
                obj = Q3;
            } else {
                mVar = mVar2;
                i13 = i12;
                z10 = true;
                z11 = false;
                w3 w3Var = new w3(aVar, j4Var2, j9, view, mVar, cVar, uuid, dVar, xVar);
                s2.d dVar3 = new s2.d(new x0(1, B), true, -1051373467);
                s3 s3Var = w3Var.X;
                s3Var.setParentCompositionContext(A);
                s3Var.f4348a0.setValue(dVar3);
                s3Var.f4349b0 = true;
                s3Var.c();
                rVar.m0(w3Var);
                obj = w3Var;
            }
            final w3 w3Var2 = (w3) obj;
            boolean i20 = rVar.i(w3Var2);
            Object Q4 = rVar.Q();
            if (i20 || Q4 == obj2) {
                Q4 = new k1(1, w3Var2);
                rVar.m0(Q4);
            }
            k2.s.d(w3Var2, (r8.c) Q4, rVar);
            boolean i21 = rVar.i(w3Var2);
            int i22 = i13;
            if ((i22 & 14) == 4) {
                z12 = z10;
            } else {
                z12 = z11;
            }
            boolean z15 = i21 | z12;
            if ((i22 & 896) == 256) {
                z13 = z10;
            } else {
                z13 = z11;
            }
            boolean z16 = z15 | z13;
            if ((i22 & 112) == 32) {
                z14 = z10;
            } else {
                z14 = z11;
            }
            boolean e = z16 | z14 | rVar.e(mVar.ordinal());
            Object Q5 = rVar.Q();
            if (e || Q5 == obj2) {
                final u4.m mVar3 = mVar;
                Q5 = new r8.a() { // from class: h2.k4
                    @Override // r8.a
                    public final Object a() {
                        w3.this.f(aVar, j4Var, j7, mVar3);
                        return c8.a0.f1343a;
                    }
                };
                rVar.m0(Q5);
            }
            k2.s.i((r8.a) Q5, rVar);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new com.oxprobabillity.hardtack.q4(aVar, j7, j4Var, dVar, dVar2, i10, 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(r8.a r14, y2.r r15, boolean r16, f3.o0 r17, h2.u r18, j1.j1 r19, s2.d r20, k2.r r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h2.g5.g(r8.a, y2.r, boolean, f3.o0, h2.u, j1.j1, s2.d, k2.r, int, int):void");
    }

    public static final boolean h(long j7) {
        if (!f3.s.c(j7, f3.s.f3585f)) {
            g3.c f10 = f3.s.f(j7);
            if (!g3.b.a(f10.f3812b, g3.b.f3807a)) {
                f3.b0.a("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) g3.b.b(f10.f3812b)));
            }
            g3.m mVar = ((g3.q) f10).f3865p;
            double c10 = mVar.c(f3.s.h(j7));
            float c11 = (float) ((mVar.c(f3.s.e(j7)) * 0.0722d) + (mVar.c(f3.s.g(j7)) * 0.7152d) + (c10 * 0.2126d));
            if (c11 < 0.0f) {
                c11 = 0.0f;
            }
            if (c11 > 1.0f) {
                c11 = 1.0f;
            }
            if (c11 <= 0.5d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final b1.y0 i(j2.m mVar, k2.r rVar) {
        m4 m4Var = (m4) rVar.k(i3.f4185a);
        int ordinal = mVar.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                ((l4) m4Var).getClass();
                                b1.y0 y0Var = l4.f4286g;
                                s8.j.d("null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowEffectsSpec>", y0Var);
                                return y0Var;
                            }
                            throw new RuntimeException();
                        }
                        ((l4) m4Var).getClass();
                        b1.y0 y0Var2 = l4.f4285f;
                        s8.j.d("null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastEffectsSpec>", y0Var2);
                        return y0Var2;
                    }
                    ((l4) m4Var).getClass();
                    b1.y0 y0Var3 = l4.e;
                    s8.j.d("null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultEffectsSpec>", y0Var3);
                    return y0Var3;
                }
                ((l4) m4Var).getClass();
                b1.y0 y0Var4 = l4.f4284d;
                s8.j.d("null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.slowSpatialSpec>", y0Var4);
                return y0Var4;
            }
            ((l4) m4Var).getClass();
            b1.y0 y0Var5 = l4.f4283c;
            s8.j.d("null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.fastSpatialSpec>", y0Var5);
            return y0Var5;
        }
        ((l4) m4Var).getClass();
        b1.y0 y0Var6 = l4.f4282b;
        s8.j.d("null cannot be cast to non-null type androidx.compose.animation.core.FiniteAnimationSpec<T of androidx.compose.material3.MotionScheme.StandardMotionSchemeImpl.defaultSpatialSpec>", y0Var6);
        return y0Var6;
    }
}
