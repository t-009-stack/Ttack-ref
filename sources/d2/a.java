package d2;

import h2.s5;
import h2.t5;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements r8.c {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ r8.a R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ a(r8.a aVar, boolean z3, f3.f fVar, f3.m mVar) {
        this.R = aVar;
        this.Q = z3;
        this.S = fVar;
        this.T = mVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                f3.f fVar = (f3.f) this.S;
                f3.m mVar = (f3.m) this.T;
                x3.h0 h0Var = (x3.h0) obj;
                h0Var.a();
                h3.b bVar = h0Var.P;
                if (((Boolean) this.R.a()).booleanValue()) {
                    if (this.Q) {
                        long V = bVar.V();
                        a8.u0 u0Var = bVar.Q;
                        long u10 = u0Var.u();
                        u0Var.n().m();
                        try {
                            ((h3.c) u0Var.R).t(-1.0f, 1.0f, V);
                            bVar.e(fVar, mVar);
                        } finally {
                            a1.a.s(u0Var, u10);
                        }
                    } else {
                        bVar.e(fVar, mVar);
                    }
                }
                return c8.a0.f1343a;
            default:
                r8.a aVar = (r8.a) this.S;
                r8.c cVar = (r8.c) this.T;
                return new s5(this.Q, this.R, aVar, (t5) obj, cVar);
        }
    }

    public /* synthetic */ a(boolean z3, r8.a aVar, r8.a aVar2, r8.c cVar) {
        this.Q = z3;
        this.R = aVar;
        this.S = aVar2;
        this.T = cVar;
    }
}
