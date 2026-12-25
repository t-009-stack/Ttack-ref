package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class em extends j8.i implements r8.e {
    public final /* synthetic */ hl T;
    public final /* synthetic */ float U;
    public final /* synthetic */ float V;
    public final /* synthetic */ k2.g1 W;
    public final /* synthetic */ k2.g1 X;
    public final /* synthetic */ k2.g1 Y;
    public final /* synthetic */ k2.g1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em(hl hlVar, float f10, float f11, k2.g1 g1Var, k2.g1 g1Var2, k2.g1 g1Var3, k2.g1 g1Var4, h8.c cVar) {
        super(2, cVar);
        this.T = hlVar;
        this.U = f10;
        this.V = f11;
        this.W = g1Var;
        this.X = g1Var2;
        this.Y = g1Var3;
        this.Z = g1Var4;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        em emVar = (em) m((h8.c) obj2, (d9.x) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        emVar.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new em(this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        boolean z3;
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        int i10 = jm.f1860d;
        double h6 = this.W.h();
        double d10 = this.U;
        double d11 = h6 / d10;
        double h10 = this.X.h() / d10;
        double h11 = this.Y.h() / d10;
        double h12 = this.Z.h() / d10;
        double d12 = this.V;
        if (d11 >= 100.0d && h10 >= 100.0d) {
            hl hlVar = this.T;
            c9 c9Var = hlVar.f1753n;
            if (d11 == hlVar.f1751l && h10 == hlVar.f1752m) {
                z3 = true;
            } else {
                z3 = false;
            }
            hlVar.f1751l = d11;
            hlVar.f1752m = h10;
            if (d11 > h10) {
                double d13 = (h11 + 40) / d11;
                double d14 = 0.92d - d13;
                hlVar.f1753n = new c9(d13, 0.2d, d14, 0.62d);
                hlVar.f1754o = (d14 / 2) + d13;
                hlVar.f1755p = 0.5d;
            } else {
                double d15 = (d12 + 40) / h10;
                hlVar.f1753n = new c9(0.14d, d15, 0.72d, Math.max(0.2d, (1 - ((h12 + 48) / h10)) - d15));
                hlVar.f1754o = 0.5d;
                hlVar.f1755p = 0.42d;
            }
            if (!s8.j.b(hlVar.f1753n, c9Var) || !z3) {
                if (hlVar.d()) {
                    hlVar.g(hlVar.f1747h.h());
                } else {
                    hlVar.f1743c.setValue(bl.a(hlVar.c(), null, null, null, 0.0d, hlVar.f1754o, hlVar.f1755p, 15));
                }
            }
        }
        return c8.a0.f1343a;
    }
}
