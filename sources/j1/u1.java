package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class u1 {

    /* renamed from: a */
    public static final d0 f5062a;

    /* renamed from: b */
    public static final d0 f5063b;

    /* renamed from: c */
    public static final d0 f5064c;

    /* renamed from: d */
    public static final i2 f5065d;
    public static final i2 e;

    /* renamed from: f */
    public static final i2 f5066f;

    /* renamed from: g */
    public static final i2 f5067g;

    /* renamed from: h */
    public static final i2 f5068h;

    /* renamed from: i */
    public static final i2 f5069i;

    static {
        c0 c0Var = c0.Q;
        f5062a = new d0(c0Var, 1.0f);
        c0 c0Var2 = c0.P;
        f5063b = new d0(c0Var2, 1.0f);
        c0 c0Var3 = c0.R;
        f5064c = new d0(c0Var3, 1.0f);
        y2.h hVar = y2.c.f9651c0;
        f5065d = new i2(c0Var, new a9.v(28, hVar), hVar);
        y2.h hVar2 = y2.c.f9650b0;
        e = new i2(c0Var, new a9.v(28, hVar2), hVar2);
        y2.i iVar = y2.c.Z;
        f5066f = new i2(c0Var2, new c(iVar, 1), iVar);
        y2.i iVar2 = y2.c.Y;
        f5067g = new i2(c0Var2, new c(iVar2, 1), iVar2);
        y2.j jVar = y2.c.T;
        f5068h = new i2(c0Var3, new a9.v(29, jVar), jVar);
        y2.j jVar2 = y2.c.P;
        f5069i = new i2(c0Var3, new a9.v(29, jVar2), jVar2);
    }

    public static final y2.r a(y2.r rVar, float f10, float f11) {
        return rVar.e(new b2(f10, f11));
    }

    public static /* synthetic */ y2.r b(float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        return a(y2.o.f9663a, f10, f11);
    }

    public static final y2.r c(y2.r rVar, float f10) {
        d0 d0Var;
        if (f10 == 1.0f) {
            d0Var = f5063b;
        } else {
            d0Var = new d0(c0.P, f10);
        }
        return rVar.e(d0Var);
    }

    public static y2.r d(y2.r rVar) {
        return rVar.e(f5064c);
    }

    public static y2.r e(y2.r rVar) {
        return rVar.e(f5062a);
    }

    public static final y2.r f(y2.r rVar, float f10) {
        return rVar.e(new t1(0.0f, f10, 0.0f, f10, true, 5));
    }

    public static final y2.r g(y2.r rVar, float f10, float f11) {
        return rVar.e(new t1(0.0f, f10, 0.0f, f11, true, 5));
    }

    public static /* synthetic */ y2.r h(y2.r rVar, float f10, float f11, int i10) {
        if ((i10 & 1) != 0) {
            f10 = Float.NaN;
        }
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        return g(rVar, f10, f11);
    }

    public static final y2.r i(y2.r rVar, float f10) {
        return rVar.e(new t1(0.0f, f10, 0.0f, f10, false, 5));
    }

    public static final y2.r j(y2.r rVar, float f10, float f11) {
        return rVar.e(new t1(f10, f11, f10, f11, false));
    }

    public static y2.r k(y2.r rVar, float f10, float f11, float f12, float f13, int i10) {
        float f14;
        float f15;
        float f16;
        if ((i10 & 2) != 0) {
            f14 = Float.NaN;
        } else {
            f14 = f11;
        }
        if ((i10 & 4) != 0) {
            f15 = Float.NaN;
        } else {
            f15 = f12;
        }
        if ((i10 & 8) != 0) {
            f16 = Float.NaN;
        } else {
            f16 = f13;
        }
        return rVar.e(new t1(f10, f14, f15, f16, false));
    }

    public static final y2.r l(float f10) {
        return new t1(f10, 0.0f, f10, 0.0f, false, 10);
    }

    public static final y2.r m(y2.r rVar, float f10) {
        return rVar.e(new t1(f10, f10, f10, f10, true));
    }

    public static final y2.r n(y2.r rVar, float f10, float f11) {
        return rVar.e(new t1(f10, f11, f10, f11, true));
    }

    public static final y2.r o(y2.r rVar, float f10, float f11, float f12, float f13) {
        return rVar.e(new t1(f10, f11, f12, f13, true));
    }

    public static /* synthetic */ y2.r p(y2.r rVar, float f10, float f11, float f12, int i10) {
        if ((i10 & 2) != 0) {
            f11 = Float.NaN;
        }
        if ((i10 & 4) != 0) {
            f12 = Float.NaN;
        }
        return o(rVar, f10, f11, f12, Float.NaN);
    }

    public static final y2.r q(y2.r rVar, float f10) {
        return rVar.e(new t1(f10, 0.0f, f10, 0.0f, true, 10));
    }

    public static y2.r r(y2.r rVar, float f10, float f11, int i10) {
        float f12;
        float f13;
        if ((i10 & 1) != 0) {
            f12 = Float.NaN;
        } else {
            f12 = f10;
        }
        if ((i10 & 2) != 0) {
            f13 = Float.NaN;
        } else {
            f13 = f11;
        }
        return rVar.e(new t1(f12, 0.0f, f13, 0.0f, true, 10));
    }

    public static y2.r s(y2.r rVar) {
        i2 i2Var;
        y2.i iVar = y2.c.Z;
        if (s8.j.b(iVar, iVar)) {
            i2Var = f5066f;
        } else if (s8.j.b(iVar, y2.c.Y)) {
            i2Var = f5067g;
        } else {
            i2Var = new i2(c0.P, new c(iVar, 1), iVar);
        }
        return rVar.e(i2Var);
    }

    public static y2.r t(y2.r rVar, int i10) {
        i2 i2Var;
        y2.j jVar = y2.c.T;
        if (jVar.equals(jVar)) {
            i2Var = f5068h;
        } else if (jVar.equals(y2.c.P)) {
            i2Var = f5069i;
        } else {
            i2Var = new i2(c0.R, new a9.v(29, jVar), jVar);
        }
        return rVar.e(i2Var);
    }

    public static y2.r u(y2.r rVar) {
        i2 i2Var;
        y2.h hVar = y2.c.f9651c0;
        if (s8.j.b(hVar, hVar)) {
            i2Var = f5065d;
        } else if (s8.j.b(hVar, y2.c.f9650b0)) {
            i2Var = e;
        } else {
            i2Var = new i2(c0.Q, new a9.v(28, hVar), hVar);
        }
        return rVar.e(i2Var);
    }
}
