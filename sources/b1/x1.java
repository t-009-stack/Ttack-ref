package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class x1 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f707a = 0;

    static {
        z.c.H(c8.h.Q, new v1(0));
    }

    public static final void a(s1 s1Var, o1 o1Var, Object obj, Object obj2, b0 b0Var, k2.r rVar, int i10) {
        int i11;
        boolean z3;
        boolean i12;
        int i13;
        boolean i14;
        int i15;
        boolean i16;
        int i17;
        int i18;
        int i19;
        rVar.d0(867041821);
        if ((i10 & 6) == 0) {
            if (rVar.g(s1Var)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i11 = i19 | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            if (rVar.g(o1Var)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i11 |= i18;
        }
        if ((i10 & 384) == 0) {
            if ((i10 & 512) == 0) {
                i16 = rVar.g(obj);
            } else {
                i16 = rVar.i(obj);
            }
            if (i16) {
                i17 = 256;
            } else {
                i17 = 128;
            }
            i11 |= i17;
        }
        if ((i10 & 3072) == 0) {
            if ((i10 & 4096) == 0) {
                i14 = rVar.g(obj2);
            } else {
                i14 = rVar.i(obj2);
            }
            if (i14) {
                i15 = 2048;
            } else {
                i15 = 1024;
            }
            i11 |= i15;
        }
        if ((i10 & 24576) == 0) {
            if ((32768 & i10) == 0) {
                i12 = rVar.g(b0Var);
            } else {
                i12 = rVar.i(b0Var);
            }
            if (i12) {
                i13 = 16384;
            } else {
                i13 = 8192;
            }
            i11 |= i13;
        }
        if ((i11 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (rVar.T(i11 & 1, z3)) {
            if (s1Var.g()) {
                o1Var.f(obj, obj2, b0Var);
            } else {
                o1Var.g(obj2, b0Var);
            }
        } else {
            rVar.W();
        }
        k2.t1 u10 = rVar.u();
        if (u10 != null) {
            u10.f5679d = new u1(s1Var, o1Var, obj, obj2, b0Var, i10, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [s8.k, r8.c] */
    /* JADX WARN: Type inference failed for: r5v5, types: [s8.k, r8.c] */
    public static final l1 b(s1 s1Var, z1 z1Var, String str, k2.r rVar, int i10, int i11) {
        k1 k1Var;
        if ((i11 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean g5 = rVar.g(s1Var);
        Object Q = rVar.Q();
        Object obj = k2.m.f5607a;
        if (g5 || Q == obj) {
            Q = new l1(s1Var, z1Var, str);
            rVar.m0(Q);
        }
        l1 l1Var = (l1) Q;
        boolean g10 = rVar.g(s1Var) | rVar.i(l1Var);
        Object Q2 = rVar.Q();
        if (g10 || Q2 == obj) {
            Q2 = new k0(4, s1Var, l1Var);
            rVar.m0(Q2);
        }
        k2.s.d(l1Var, (r8.c) Q2, rVar);
        if (s1Var.g() && (k1Var = (k1) l1Var.f640b.getValue()) != null) {
            s1 s1Var2 = l1Var.f641c;
            k1Var.P.f(k1Var.R.g(s1Var2.f().b()), k1Var.R.g(s1Var2.f().c()), (b0) k1Var.Q.g(s1Var2.f()));
        }
        return l1Var;
    }

    public static final o1 c(s1 s1Var, Object obj, Object obj2, b0 b0Var, z1 z1Var, k2.r rVar, int i10) {
        r8.c cVar;
        boolean g5 = rVar.g(s1Var);
        Object Q = rVar.Q();
        Object obj3 = k2.m.f5607a;
        if (g5 || Q == obj3) {
            w2.f e = w2.q.e();
            if (e != null) {
                cVar = e.e();
            } else {
                cVar = null;
            }
            r8.c cVar2 = cVar;
            w2.f h6 = w2.q.h(e);
            try {
                s sVar = (s) z1Var.f716a.g(obj2);
                sVar.d();
                Q = new o1(s1Var, obj, sVar, z1Var);
                w2.q.k(e, h6, cVar2);
                rVar.m0(Q);
            } catch (Throwable th) {
                w2.q.k(e, h6, cVar2);
                throw th;
            }
        }
        o1 o1Var = (o1) Q;
        a(s1Var, o1Var, obj, obj2, b0Var, rVar, 0);
        boolean g10 = rVar.g(s1Var) | rVar.g(o1Var);
        Object Q2 = rVar.Q();
        if (g10 || Q2 == obj3) {
            Q2 = new k0(2, s1Var, o1Var);
            rVar.m0(Q2);
        }
        k2.s.d(o1Var, (r8.c) Q2, rVar);
        return o1Var;
    }

    public static final s1 d(p0 p0Var, String str, k2.r rVar, int i10) {
        boolean z3;
        r8.c cVar;
        if ((((i10 & 14) ^ 6) > 4 && rVar.g(p0Var)) || (i10 & 6) == 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        Object Q = rVar.Q();
        Object obj = k2.m.f5607a;
        if (z3 || Q == obj) {
            w2.f e = w2.q.e();
            if (e != null) {
                cVar = e.e();
            } else {
                cVar = null;
            }
            w2.f h6 = w2.q.h(e);
            try {
                Object s1Var = new s1(p0Var, null, str);
                w2.q.k(e, h6, cVar);
                rVar.m0(s1Var);
                Q = s1Var;
            } catch (Throwable th) {
                w2.q.k(e, h6, cVar);
                throw th;
            }
        }
        s1 s1Var2 = (s1) Q;
        rVar.c0(-1357145920);
        s1Var2.a(p0Var.f656c.getValue(), rVar, 0);
        rVar.q(false);
        boolean g5 = rVar.g(s1Var2);
        Object Q2 = rVar.Q();
        if (g5 || Q2 == obj) {
            Q2 = new t1(s1Var2, 0);
            rVar.m0(Q2);
        }
        k2.s.d(s1Var2, (r8.c) Q2, rVar);
        return s1Var2;
    }

    public static final s1 e(Object obj, String str, k2.r rVar, int i10) {
        Object Q = rVar.Q();
        k2.f fVar = k2.m.f5607a;
        if (Q == fVar) {
            Q = new s1(new p0(obj), null, str);
            rVar.m0(Q);
        }
        s1 s1Var = (s1) Q;
        s1Var.a(obj, rVar, (i10 & 8) | 48 | (i10 & 14));
        Object Q2 = rVar.Q();
        if (Q2 == fVar) {
            Q2 = new t1(s1Var, 1);
            rVar.m0(Q2);
        }
        k2.s.d(s1Var, (r8.c) Q2, rVar);
        return s1Var;
    }
}
