package k3;

import a8.u0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ d0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c0(d0 d0Var, int i10) {
        super(1);
        this.Q = i10;
        this.R = d0Var;
    }

    /* JADX WARN: Type inference failed for: r8v2, types: [s8.k, r8.a] */
    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                d0 d0Var = this.R;
                d0Var.f5774d = true;
                d0Var.f5775f.a();
                return c8.a0.f1343a;
            default:
                h3.e eVar = (h3.e) obj;
                d0 d0Var2 = this.R;
                b bVar = d0Var2.f5772b;
                float f10 = d0Var2.f5780k;
                float f11 = d0Var2.f5781l;
                u0 G = eVar.G();
                long u10 = G.u();
                G.n().m();
                try {
                    ((h3.c) G.R).t(f10, f11, 0L);
                    bVar.a(eVar);
                    a1.a.s(G, u10);
                    return c8.a0.f1343a;
                } catch (Throwable th) {
                    a1.a.s(G, u10);
                    throw th;
                }
        }
    }
}
