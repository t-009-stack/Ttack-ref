package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l3 implements r8.c {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ l3(s1.q0 q0Var, d3.v vVar, boolean z3, d2.v1 v1Var, n4.p pVar) {
        this.R = q0Var;
        this.S = vVar;
        this.Q = z3;
        this.T = v1Var;
        this.U = pVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        float f10;
        switch (this.P) {
            case 0:
                k2.j1 j1Var = ((b1.p0) this.R).f656c;
                k2.z0 z0Var = (k2.z0) this.S;
                k2.u2 u2Var = (k2.u2) this.T;
                k2.u2 u2Var2 = (k2.u2) this.U;
                f3.l0 l0Var = (f3.l0) obj;
                boolean z3 = this.Q;
                float f11 = 0.8f;
                float f12 = 1.0f;
                if (!z3) {
                    f10 = ((Number) u2Var.getValue()).floatValue();
                } else if (((Boolean) j1Var.getValue()).booleanValue()) {
                    f10 = 1.0f;
                } else {
                    f10 = 0.8f;
                }
                l0Var.g(f10);
                if (!z3) {
                    f11 = ((Number) u2Var.getValue()).floatValue();
                } else if (((Boolean) j1Var.getValue()).booleanValue()) {
                    f11 = 1.0f;
                }
                l0Var.h(f11);
                if (!z3) {
                    f12 = ((Number) u2Var2.getValue()).floatValue();
                } else if (!((Boolean) j1Var.getValue()).booleanValue()) {
                    f12 = 0.0f;
                }
                l0Var.d(f12);
                l0Var.n(((f3.r0) z0Var.getValue()).f3581a);
                return c8.a0.f1343a;
            default:
                s1.q0 q0Var = (s1.q0) this.R;
                d3.v vVar = (d3.v) this.S;
                d2.v1 v1Var = (d2.v1) this.T;
                n4.p pVar = (n4.p) this.U;
                e3.b bVar = (e3.b) obj;
                if (!q0Var.b()) {
                    d3.v.a(vVar);
                } else {
                    y3.e2 e2Var = q0Var.f8396c;
                    if (e2Var != null) {
                        ((y3.f1) e2Var).b();
                    }
                }
                if (q0Var.b() && this.Q) {
                    if (q0Var.a() != s1.f0.Q) {
                        s1.h1 d10 = q0Var.d();
                        if (d10 != null) {
                            long j7 = bVar.f3041a;
                            l0.a aVar = q0Var.f8397d;
                            s1.v vVar2 = q0Var.f8414v;
                            int v10 = pVar.v(d10.b(j7, true));
                            vVar2.g(n4.v.a((n4.v) aVar.Q, null, i4.f0.b(v10, v10), 5));
                            if (q0Var.f8394a.f8431a.Q.length() > 0) {
                                q0Var.f8403k.setValue(s1.f0.R);
                            }
                        }
                    } else {
                        v1Var.g(bVar);
                    }
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ l3(boolean z3, b1.p0 p0Var, k2.z0 z0Var, b1.o1 o1Var, b1.o1 o1Var2) {
        this.Q = z3;
        this.R = p0Var;
        this.S = z0Var;
        this.T = o1Var;
        this.U = o1Var2;
    }
}
