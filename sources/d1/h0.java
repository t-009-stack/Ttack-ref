package d1;

import com.oxprobabillity.hardtack.xa;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 extends y2.q implements x3.n {

    /* renamed from: d0, reason: collision with root package name */
    public final h1.k f2503d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f2504e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f2505f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f2506g0;

    public h0(h1.k kVar) {
        this.f2503d0 = kVar;
    }

    @Override // y2.q
    public final void G0() {
        d9.z.r(C0(), null, null, new xa(this, null, 8), 3);
    }

    @Override // x3.n
    public final void t(x3.h0 h0Var) {
        h0Var.a();
        h3.b bVar = h0Var.P;
        if (this.f2504e0) {
            h3.e.k(h0Var, f3.s.b(0.3f, f3.s.f3582b), bVar.c(), 0.0f, 122);
        } else {
            if (!this.f2505f0 && !this.f2506g0) {
                return;
            }
            h3.e.k(h0Var, f3.s.b(0.1f, f3.s.f3582b), bVar.c(), 0.0f, 122);
        }
    }
}
