package b1;

import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class h {

    /* renamed from: a, reason: collision with root package name */
    public static final y0 f607a = e.o(0.0f, 0.0f, null, 7);

    /* renamed from: b, reason: collision with root package name */
    public static final y0 f608b;

    static {
        Object obj = k2.f627a;
        f608b = e.o(0.0f, 0.0f, new u4.f(0.4f), 3);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
    }

    public static final u2 a(float f10, y0 y0Var, k2.r rVar, int i10, int i11) {
        String str;
        if ((i11 & 2) != 0) {
            y0Var = f608b;
        }
        y0 y0Var2 = y0Var;
        if ((i11 & 4) != 0) {
            str = "DpAnimation";
        } else {
            str = "dot";
        }
        return c(new u4.f(f10), e.f587l, y0Var2, null, str, rVar, (i10 << 6) & 57344, 8);
    }

    public static final u2 b(float f10, b0 b0Var, String str, k2.r rVar, int i10, int i11) {
        Float valueOf = Float.valueOf(0.01f);
        if ((i11 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (b0Var == f607a) {
            rVar.c0(1144089983);
            boolean d10 = rVar.d(0.01f);
            Object Q = rVar.Q();
            if (d10 || Q == k2.m.f5607a) {
                Q = e.o(0.0f, 0.0f, valueOf, 3);
                rVar.m0(Q);
            }
            b0Var = (y0) Q;
            rVar.q(false);
        } else {
            rVar.c0(1144199909);
            rVar.q(false);
        }
        return c(Float.valueOf(f10), e.f585j, b0Var, valueOf, str2, rVar, (i10 << 3) & 57344, 0);
    }

    public static final u2 c(Object obj, z1 z1Var, m mVar, Float f10, String str, k2.r rVar, int i10, int i11) {
        if ((i11 & 8) != 0) {
            f10 = null;
        }
        Object Q = rVar.Q();
        Object obj2 = k2.m.f5607a;
        if (Q == obj2) {
            Q = k2.s.x(null);
            rVar.m0(Q);
        }
        k2.z0 z0Var = (k2.z0) Q;
        Object Q2 = rVar.Q();
        if (Q2 == obj2) {
            Q2 = new d(obj, z1Var, f10);
            rVar.m0(Q2);
        }
        d dVar = (d) Q2;
        k2.z0 B = k2.s.B(null, rVar);
        if (f10 != null && (mVar instanceof y0)) {
            y0 y0Var = (y0) mVar;
            if (!s8.j.b(y0Var.f710c, f10)) {
                mVar = new y0(y0Var.f708a, y0Var.f709b, f10);
            }
        }
        k2.z0 B2 = k2.s.B(mVar, rVar);
        Object Q3 = rVar.Q();
        if (Q3 == obj2) {
            Q3 = f9.j.a(-1, 6, null);
            rVar.m0(Q3);
        }
        f9.g gVar = (f9.g) Q3;
        boolean i12 = rVar.i(gVar) | rVar.i(obj);
        Object Q4 = rVar.Q();
        if (i12 || Q4 == obj2) {
            Q4 = new a8.u(7, gVar, obj);
            rVar.m0(Q4);
        }
        k2.s.i((r8.a) Q4, rVar);
        boolean i13 = rVar.i(gVar) | rVar.i(dVar) | rVar.g(B2) | rVar.g(B);
        Object Q5 = rVar.Q();
        if (i13 || Q5 == obj2) {
            Object gVar2 = new g(gVar, dVar, B2, B, null);
            rVar.m0(gVar2);
            Q5 = gVar2;
        }
        k2.s.h(gVar, rVar, (r8.e) Q5);
        u2 u2Var = (u2) z0Var.getValue();
        if (u2Var == null) {
            return dVar.f569c;
        }
        return u2Var;
    }
}
