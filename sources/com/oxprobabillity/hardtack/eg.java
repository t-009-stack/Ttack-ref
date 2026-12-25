package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class eg extends j8.i implements r8.e {
    public final /* synthetic */ boolean T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ i3 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(boolean z3, boolean z10, i3 i3Var, h8.c cVar) {
        super(2, cVar);
        this.T = z3;
        this.U = z10;
        this.V = i3Var;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        eg egVar = (eg) m((h8.c) obj2, (d9.x) obj);
        c8.a0 a0Var = c8.a0.f1343a;
        egVar.o(a0Var);
        return a0Var;
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        return new eg(this.T, this.U, this.V, cVar);
    }

    @Override // j8.a
    public final Object o(Object obj) {
        i8.a aVar = i8.a.P;
        za.b.H(obj);
        c8.o oVar = gg.f1669a;
        k2.j1 j1Var = gg.f1671c;
        boolean booleanValue = ((Boolean) j1Var.getValue()).booleanValue();
        boolean z3 = this.U;
        boolean z10 = this.T;
        if (z10 != booleanValue || z3 != ((Boolean) gg.f1672d.getValue()).booleanValue()) {
            j1Var.setValue(Boolean.valueOf(z10));
            gg.f1672d.setValue(Boolean.valueOf(z3));
            this.V.a();
        }
        return c8.a0.f1343a;
    }
}
