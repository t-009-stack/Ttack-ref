package s1;

import com.oxprobabillity.hardtack.q2;
import com.oxprobabillity.hardtack.zl;
import j1.g2;
import k2.t1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class j {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8355a = 0;

    static {
        float f10 = 40;
        f2.g.b(f10, f10);
    }

    public static final void a(final String str, final r8.c cVar, final y2.r rVar, boolean z3, final i4.p0 p0Var, final p0 p0Var2, final o0 o0Var, final boolean z10, final int i10, int i11, n4.d0 d0Var, r8.c cVar2, final f3.q0 q0Var, final s2.d dVar, k2.r rVar2, final int i12) {
        int i13;
        final boolean z11;
        final int i14;
        final n4.d0 d0Var2;
        final r8.c cVar3;
        r8.c cVar4;
        n4.d0 d0Var3;
        int i15;
        boolean z12;
        rVar2.d0(2026950908);
        if ((i12 & 6) == 0) {
            i13 = (rVar2.g(str) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= rVar2.i(cVar) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i13 |= rVar2.g(rVar) ? 256 : 128;
        }
        int i16 = i13 | 27648;
        if ((i12 & 196608) == 0) {
            i16 |= rVar2.g(p0Var) ? 131072 : 65536;
        }
        if ((1572864 & i12) == 0) {
            i16 |= rVar2.g(p0Var2) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            i16 |= rVar2.g(o0Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i12) == 0) {
            i16 |= rVar2.h(z10) ? 67108864 : 33554432;
        }
        if ((805306368 & i12) == 0) {
            i16 |= rVar2.e(i10) ? 536870912 : 268435456;
        }
        int i17 = 200118 | (rVar2.g(q0Var) ? 16384 : 8192);
        if (rVar2.T(i16 & 1, ((i16 & 306783379) == 306783378 && (74899 & i17) == 74898) ? false : true)) {
            rVar2.Y();
            int i18 = i12 & 1;
            Object obj = k2.m.f5607a;
            if (i18 != 0 && !rVar2.C()) {
                rVar2.W();
                z12 = z3;
                i15 = i11;
                d0Var3 = d0Var;
                cVar4 = cVar2;
            } else {
                Object Q = rVar2.Q();
                if (Q == obj) {
                    Q = new g2(15);
                    rVar2.m0(Q);
                }
                cVar4 = (r8.c) Q;
                d0Var3 = n4.c0.P;
                i15 = 1;
                z12 = true;
            }
            rVar2.r();
            Object Q2 = rVar2.Q();
            if (Q2 == obj) {
                Q2 = k2.s.x(new n4.v(0L, 6, str));
                rVar2.m0(Q2);
            }
            k2.z0 z0Var = (k2.z0) Q2;
            n4.v vVar = (n4.v) z0Var.getValue();
            int i19 = i15;
            n4.v vVar2 = new n4.v(new i4.g(str), vVar.f6872b, vVar.f6873c);
            boolean g5 = rVar2.g(vVar2);
            Object Q3 = rVar2.Q();
            if (g5 || Q3 == obj) {
                Q3 = new zl(20, vVar2, z0Var);
                rVar2.m0(Q3);
            }
            k2.s.i((r8.a) Q3, rVar2);
            boolean z13 = (i16 & 14) == 4;
            Object Q4 = rVar2.Q();
            if (z13 || Q4 == obj) {
                Q4 = k2.s.x(str);
                rVar2.m0(Q4);
            }
            Object obj2 = (k2.z0) Q4;
            n4.j a10 = p0Var2.a(z10);
            boolean z14 = !z10;
            int i20 = z10 ? 1 : i19;
            boolean z15 = false;
            int i21 = z10 ? 1 : i10;
            boolean g10 = rVar2.g(obj2);
            if ((i16 & 112) == 32) {
                z15 = true;
            }
            boolean z16 = g10 | z15;
            Object Q5 = rVar2.Q();
            if (z16 || Q5 == obj) {
                Q5 = new q2(cVar, z0Var, obj2, 17);
                rVar2.m0(Q5);
            }
            m0.g(vVar2, (r8.c) Q5, rVar, p0Var, d0Var3, cVar4, null, q0Var, z14, i21, i20, a10, o0Var, z12, dVar, rVar2, (i16 & 896) | ((i16 >> 6) & 7168) | 1794048 | ((i17 << 9) & 29360128), ((i16 >> 15) & 896) | (i16 & 7168) | (i16 & 57344) | 196608);
            i14 = i19;
            d0Var2 = d0Var3;
            cVar3 = cVar4;
            z11 = z12;
        } else {
            rVar2.W();
            z11 = z3;
            i14 = i11;
            d0Var2 = d0Var;
            cVar3 = cVar2;
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e() { // from class: s1.g
                @Override // r8.e
                public final Object e(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int G = k2.s.G(i12 | 1);
                    j.a(str, cVar, rVar, z11, p0Var, p0Var2, o0Var, z10, i10, i14, d0Var2, cVar3, q0Var, dVar, (k2.r) obj3, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }

    public static final void b(final n4.v vVar, final r8.c cVar, final y2.r rVar, final boolean z3, final i4.p0 p0Var, final p0 p0Var2, final o0 o0Var, final boolean z10, final int i10, final int i11, final n4.d0 d0Var, r8.c cVar2, final h1.k kVar, final f3.q0 q0Var, final s2.d dVar, k2.r rVar2, final int i12) {
        final r8.c cVar3;
        r8.c cVar4;
        rVar2.d0(-971111025);
        int i13 = i10;
        int i14 = i12 | (rVar2.g(vVar) ? 4 : 2) | (rVar2.i(cVar) ? 32 : 16) | (rVar2.g(rVar) ? 256 : 128) | (rVar2.h(z3) ? 2048 : 1024) | (rVar2.h(false) ? 16384 : 8192) | (rVar2.g(p0Var) ? 131072 : 65536) | (rVar2.g(p0Var2) ? 1048576 : 524288) | (rVar2.g(o0Var) ? 8388608 : 4194304) | (rVar2.h(z10) ? 67108864 : 33554432) | (rVar2.e(i13) ? 536870912 : 268435456);
        int i15 = 196608 | (rVar2.e(i11) ? 4 : 2) | (rVar2.g(d0Var) ? 32 : 16) | 384 | (rVar2.g(kVar) ? 2048 : 1024) | (rVar2.g(q0Var) ? 16384 : 8192);
        if (rVar2.T(i14 & 1, ((i14 & 306783379) == 306783378 && (74899 & i15) == 74898) ? false : true)) {
            rVar2.Y();
            int i16 = i12 & 1;
            k2.f fVar = k2.m.f5607a;
            if (i16 != 0 && !rVar2.C()) {
                rVar2.W();
                cVar4 = cVar2;
            } else {
                Object Q = rVar2.Q();
                if (Q == fVar) {
                    Q = new g2(15);
                    rVar2.m0(Q);
                }
                cVar4 = (r8.c) Q;
            }
            rVar2.r();
            n4.j a10 = p0Var2.a(z10);
            boolean z11 = !z10;
            int i17 = z10 ? 1 : i11;
            if (z10) {
                i13 = 1;
            }
            boolean z12 = ((i14 & 14) == 4) | ((i14 & 112) == 32);
            Object Q2 = rVar2.Q();
            if (z12 || Q2 == fVar) {
                Q2 = new h(0, vVar, cVar);
                rVar2.m0(Q2);
            }
            int i18 = i15 << 9;
            m0.g(vVar, (r8.c) Q2, rVar, p0Var, d0Var, cVar4, kVar, q0Var, z11, i13, i17, a10, o0Var, z3, dVar, rVar2, (i14 & 910) | ((i14 >> 6) & 7168) | (i18 & 57344) | 196608 | (i18 & 3670016) | (i18 & 29360128), ((i14 >> 15) & 896) | (i14 & 7168) | (i14 & 57344) | 196608);
            cVar3 = cVar4;
        } else {
            rVar2.W();
            cVar3 = cVar2;
        }
        t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new r8.e(cVar, rVar, z3, p0Var, p0Var2, o0Var, z10, i10, i11, d0Var, cVar3, kVar, q0Var, dVar, i12) { // from class: s1.i
                public final /* synthetic */ r8.c Q;
                public final /* synthetic */ y2.r R;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ i4.p0 T;
                public final /* synthetic */ p0 U;
                public final /* synthetic */ o0 V;
                public final /* synthetic */ boolean W;
                public final /* synthetic */ int X;
                public final /* synthetic */ int Y;
                public final /* synthetic */ n4.d0 Z;

                /* renamed from: a0, reason: collision with root package name */
                public final /* synthetic */ r8.c f8326a0;

                /* renamed from: b0, reason: collision with root package name */
                public final /* synthetic */ h1.k f8327b0;

                /* renamed from: c0, reason: collision with root package name */
                public final /* synthetic */ f3.q0 f8328c0;

                /* renamed from: d0, reason: collision with root package name */
                public final /* synthetic */ s2.d f8329d0;

                @Override // r8.e
                public final Object e(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int G = k2.s.G(1);
                    j.b(n4.v.this, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.f8326a0, this.f8327b0, this.f8328c0, this.f8329d0, (k2.r) obj, G);
                    return c8.a0.f1343a;
                }
            };
        }
    }
}
