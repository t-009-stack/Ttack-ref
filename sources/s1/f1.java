package s1;

import j1.g2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f1 {

    /* renamed from: g, reason: collision with root package name */
    public static final l0.a f8304g = v2.m.b(new i4.a0(23), new g2(24));

    /* renamed from: a, reason: collision with root package name */
    public final k2.f1 f8305a;

    /* renamed from: b, reason: collision with root package name */
    public final k2.f1 f8306b = new k2.f1(0.0f);

    /* renamed from: c, reason: collision with root package name */
    public final k2.g1 f8307c = new k2.g1(0);

    /* renamed from: d, reason: collision with root package name */
    public e3.c f8308d = e3.c.e;
    public long e = i4.o0.f4776b;

    /* renamed from: f, reason: collision with root package name */
    public final k2.j1 f8309f;

    public f1(f1.n1 n1Var, float f10) {
        this.f8305a = new k2.f1(f10);
        this.f8309f = new k2.j1(n1Var, k2.f.V);
    }

    public final void a(f1.n1 n1Var, e3.c cVar, int i10, int i11) {
        boolean z3;
        float f10;
        float f11;
        float f12 = i11 - i10;
        this.f8306b.i(f12);
        float f13 = cVar.f3042a;
        float f14 = cVar.f3043b;
        e3.c cVar2 = this.f8308d;
        float f15 = cVar2.f3042a;
        k2.f1 f1Var = this.f8305a;
        if (f13 != f15 || f14 != cVar2.f3043b) {
            if (n1Var == f1.n1.P) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                f13 = f14;
            }
            if (z3) {
                f10 = cVar.f3045d;
            } else {
                f10 = cVar.f3044c;
            }
            float h6 = f1Var.h();
            float f16 = i10;
            float f17 = h6 + f16;
            if (f10 > f17 || (f13 < h6 && f10 - f13 > f16)) {
                f11 = f10 - f17;
            } else if (f13 < h6 && f10 - f13 <= f16) {
                f11 = f13 - h6;
            } else {
                f11 = 0.0f;
            }
            f1Var.i(f1Var.h() + f11);
            this.f8308d = cVar;
        }
        f1Var.i(f2.e.k(f1Var.h(), 0.0f, f12));
        this.f8307c.i(i10);
    }
}
