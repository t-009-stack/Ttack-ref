package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g2 extends j8.i implements r8.e {
    public final /* synthetic */ int T = 0;
    public /* synthetic */ boolean U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(a8.j0 j0Var, boolean z3, h8.c cVar) {
        super(2, cVar);
        this.V = j0Var;
        this.U = z3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        switch (this.T) {
            case 0:
                g2 g2Var = (g2) m((h8.c) obj2, (d9.x) obj);
                c8.a0 a0Var = c8.a0.f1343a;
                g2Var.o(a0Var);
                return a0Var;
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                g2 g2Var2 = (g2) m((h8.c) obj2, bool);
                c8.a0 a0Var2 = c8.a0.f1343a;
                g2Var2.o(a0Var2);
                return a0Var2;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new g2((a8.j0) this.V, this.U, cVar);
            default:
                g2 g2Var = new g2((h2.j8) this.V, cVar);
                g2Var.U = ((Boolean) obj).booleanValue();
                return g2Var;
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        v1 v1Var;
        int i10 = this.T;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj2 = this.V;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                if (h2.f1709m == ((a8.j0) obj2)) {
                    h2 h2Var = h2.f1698a;
                    if (this.U) {
                        v1Var = v1.Q;
                    } else {
                        v1Var = v1.S;
                    }
                    h2.f1703g.setValue(v1Var);
                }
                return a0Var;
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                if (!this.U) {
                    ((h2.j8) obj2).a();
                }
                return a0Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(h2.j8 j8Var, h8.c cVar) {
        super(2, cVar);
        this.V = j8Var;
    }
}
