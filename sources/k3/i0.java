package k3;

import a8.u0;
import k2.j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 extends j3.b {
    public final j1 e = k2.s.x(new e3.e(0));

    /* renamed from: f, reason: collision with root package name */
    public final j1 f5821f = k2.s.x(Boolean.FALSE);

    /* renamed from: g, reason: collision with root package name */
    public final d0 f5822g;

    /* renamed from: h, reason: collision with root package name */
    public final j1 f5823h;

    /* renamed from: i, reason: collision with root package name */
    public float f5824i;

    /* renamed from: j, reason: collision with root package name */
    public f3.m f5825j;

    public i0(b bVar) {
        d0 d0Var = new d0(bVar);
        d0Var.f5775f = new a1.c0(3, this);
        this.f5822g = d0Var;
        this.f5823h = new j1(c8.a0.f1343a, k2.f.S);
        this.f5824i = 1.0f;
    }

    @Override // j3.b
    public final void a(float f10) {
        this.f5824i = f10;
    }

    @Override // j3.b
    public final void b(f3.m mVar) {
        this.f5825j = mVar;
    }

    @Override // j3.b
    public final long d() {
        return ((e3.e) this.e.getValue()).f3053a;
    }

    @Override // j3.b
    public final void e(x3.h0 h0Var) {
        h3.b bVar = h0Var.P;
        f3.m mVar = this.f5825j;
        d0 d0Var = this.f5822g;
        if (mVar == null) {
            mVar = (f3.m) d0Var.f5776g.getValue();
        }
        if (((Boolean) this.f5821f.getValue()).booleanValue() && h0Var.getLayoutDirection() == u4.m.Q) {
            long V = bVar.V();
            u0 u0Var = bVar.Q;
            long u10 = u0Var.u();
            u0Var.n().m();
            try {
                ((h3.c) u0Var.R).t(-1.0f, 1.0f, V);
                d0Var.e(h0Var, this.f5824i, mVar);
            } finally {
                a1.a.s(u0Var, u10);
            }
        } else {
            d0Var.e(h0Var, this.f5824i, mVar);
        }
        this.f5823h.getValue();
    }
}
