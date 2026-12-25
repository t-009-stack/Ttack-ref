package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n3 implements r8.e {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public n3(g7 g7Var, y0.v vVar, l lVar, boolean z3) {
        this.R = g7Var;
        this.S = vVar;
        this.T = lVar;
        this.Q = z3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        long j7;
        long j9;
        boolean z10;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                k3 k3Var = (k3) this.S;
                r8.e eVar = (r8.e) this.R;
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    boolean z11 = this.Q;
                    if (eVar != null) {
                        rVar.c0(-864613220);
                        k2.c0 c0Var = s0.f4347a;
                        if (z11) {
                            j9 = k3Var.f4231b;
                        } else {
                            j9 = k3Var.e;
                        }
                        k2.s.a(c0Var.a(new f3.s(j9)), s2.i.c(1241781204, new d(4, eVar), rVar), rVar, 56);
                        rVar.q(false);
                    } else {
                        rVar.c0(-864293207);
                        rVar.q(false);
                    }
                    k2.c0 c0Var2 = s0.f4347a;
                    if (z11) {
                        j7 = k3Var.f4230a;
                    } else {
                        j7 = k3Var.f4233d;
                    }
                    k2.s.a(c0Var2.a(new f3.s(j7)), s2.i.c(-893579015, new g(eVar, (s2.d) this.T, 4), rVar), rVar, 56);
                    rVar.c0(-863072055);
                    rVar.q(false);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    k2.s.a(s0.f4347a.a(new f3.s(((g7) this.R).f4154f)), s2.i.c(-596940007, new s7((y0.v) this.S, (l) this.T, this.Q), rVar2), rVar2, 56);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
        }
    }

    public n3(r8.e eVar, k3 k3Var, boolean z3, s2.d dVar) {
        this.R = eVar;
        this.S = k3Var;
        this.Q = z3;
        this.T = dVar;
    }
}
