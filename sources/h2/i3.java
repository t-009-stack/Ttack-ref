package h2;

import com.oxprobabillity.hardtack.se;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i3 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.v2 f4185a;

    /* JADX WARN: Type inference failed for: r1v2, types: [k2.v2, k2.r1] */
    static {
        z.c.I(new f.c(12));
        f4185a = new k2.r1(new f.c(13));
    }

    public static final void a(k0 k0Var, m4 m4Var, l5 l5Var, k8 k8Var, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        rVar.d0(904511636);
        if ((i10 & 6) == 0) {
            if (rVar.g(k0Var)) {
                i16 = 4;
            } else {
                i16 = 2;
            }
            i11 = i16 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(m4Var)) {
                i15 = 32;
            } else {
                i15 = 16;
            }
            i11 |= i15;
        }
        if ((i10 & 384) == 0) {
            if (rVar.g(l5Var)) {
                i14 = 256;
            } else {
                i14 = 128;
            }
            i11 |= i14;
        }
        if ((i10 & 3072) == 0) {
            if (rVar.g(k8Var)) {
                i13 = 2048;
            } else {
                i13 = 1024;
            }
            i11 |= i13;
        }
        if ((i10 & 24576) == 0) {
            if (rVar.i(dVar)) {
                i12 = 16384;
            } else {
                i12 = 8192;
            }
            i11 |= i12;
        }
        if ((i11 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            rVar.Y();
            if ((i10 & 1) != 0 && !rVar.C()) {
                rVar.W();
            }
            rVar.r();
            i5 a10 = h5.a(0.0f, 7, false);
            long j7 = k0Var.f4201a;
            boolean f10 = rVar.f(j7);
            Object Q = rVar.Q();
            if (f10 || Q == k2.m.f5607a) {
                Q = new d2.a2(j7, f3.s.b(0.4f, j7));
                rVar.m0(Q);
            }
            k2.s.b(new k2.s1[]{l0.f4279a.a(k0Var), f4185a.a(m4Var), d1.y0.f2636a.a(a10), m5.f4298a.a(l5Var), d2.b2.f2646a.a((d2.a2) Q), l8.f4296a.a(k8Var)}, s2.i.c(-1750539308, new b0(4, k8Var, dVar), rVar), rVar, 56);
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new b1.u1(k0Var, m4Var, l5Var, k8Var, dVar, i10, 3);
        }
    }

    public static final void b(k0 k0Var, l5 l5Var, k8 k8Var, s2.d dVar, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        k0 k0Var2;
        k2.r rVar2;
        s2.d dVar2;
        k8 k8Var2;
        l5 l5Var2;
        rVar.d0(-449719819);
        if (rVar.g(k0Var)) {
            i11 = 4;
        } else {
            i11 = 2;
        }
        int i12 = i11 | i10 | 144;
        if ((i12 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i12 & 1, z3)) {
            rVar.Y();
            if ((i10 & 1) != 0 && !rVar.C()) {
                rVar.W();
            } else {
                l5Var = (l5) rVar.k(m5.f4298a);
                k8Var = (k8) rVar.k(l8.f4296a);
            }
            int i13 = i12 & (-1009);
            l5 l5Var3 = l5Var;
            k8 k8Var3 = k8Var;
            rVar.r();
            k0Var2 = k0Var;
            rVar2 = rVar;
            a(k0Var2, (m4) rVar.k(f4185a), l5Var3, k8Var3, dVar, rVar2, (i13 & 14) | 24576);
            dVar2 = dVar;
            l5Var2 = l5Var3;
            k8Var2 = k8Var3;
        } else {
            k0Var2 = k0Var;
            rVar2 = rVar;
            dVar2 = dVar;
            rVar2.W();
            k8Var2 = k8Var;
            l5Var2 = l5Var;
        }
        k2.t1 u10 = rVar2.u();
        if (u10 != null) {
            u10.f5679d = new se(k0Var2, l5Var2, k8Var2, dVar2, i10);
        }
    }
}
