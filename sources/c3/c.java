package c3;

import a1.p1;
import x3.g1;
import x3.h0;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends q implements g1, a, x3.n {

    /* renamed from: d0, reason: collision with root package name */
    public final d f1311d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f1312e0;

    /* renamed from: f0, reason: collision with root package name */
    public r8.c f1313f0;

    public c(d dVar, r8.c cVar) {
        this.f1311d0 = dVar;
        this.f1313f0 = cVar;
        dVar.P = this;
    }

    @Override // y2.q
    public final void I0() {
        O0();
    }

    @Override // x3.g1
    public final void K() {
        O0();
    }

    public final void O0() {
        this.f1312e0 = false;
        this.f1311d0.Q = null;
        x3.l.k(this);
    }

    @Override // x3.j
    public final void a() {
        O0();
    }

    @Override // c3.a
    public final u4.c b() {
        return x3.l.v(this).f9305o0;
    }

    @Override // c3.a
    public final long c() {
        return f2.b.G(x3.l.t(this, 4).R);
    }

    @Override // c3.a
    public final u4.m getLayoutDirection() {
        return x3.l.v(this).f9306p0;
    }

    @Override // x3.n
    public final void q0() {
        O0();
    }

    @Override // x3.n
    public final void t(h0 h0Var) {
        boolean z3 = this.f1312e0;
        d dVar = this.f1311d0;
        if (!z3) {
            dVar.Q = null;
            x3.l.r(this, new b(0, this, dVar));
            if (dVar.Q != null) {
                this.f1312e0 = true;
            } else {
                throw e2.a.c("DrawResult not defined, did you forget to call onDraw?");
            }
        }
        p1 p1Var = dVar.Q;
        s8.j.c(p1Var);
        ((r8.c) p1Var.Q).g(h0Var);
    }

    @Override // x3.j
    public final void y0() {
        O0();
    }

    @Override // y2.q
    public final void H0() {
    }
}
