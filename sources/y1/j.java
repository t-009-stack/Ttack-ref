package y1;

import com.oxprobabillity.hardtack.jp;
import d9.p1;
import k2.f0;
import k2.s;
import v3.u;
import x3.j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends x3.k implements x3.i, z1.e {

    /* renamed from: f0, reason: collision with root package name */
    public j1 f9637f0;

    /* renamed from: g0, reason: collision with root package name */
    public j8.i f9638g0;

    /* renamed from: h0, reason: collision with root package name */
    public r8.c f9639h0;

    /* renamed from: i0, reason: collision with root package name */
    public r8.c f9640i0;

    /* renamed from: j0, reason: collision with root package name */
    public p1 f9641j0;

    /* renamed from: k0, reason: collision with root package name */
    public final f0 f9642k0 = s.q(new jp(27, this));

    /* renamed from: l0, reason: collision with root package name */
    public e3.c f9643l0 = e3.c.e;

    /* JADX WARN: Multi-variable type inference failed */
    public j(j1 j1Var, r8.c cVar, r8.c cVar2, r8.c cVar3) {
        this.f9637f0 = j1Var;
        this.f9638g0 = (j8.i) cVar;
        this.f9639h0 = cVar2;
        this.f9640i0 = cVar3;
    }

    @Override // y2.q
    public final void G0() {
        j1 j1Var = this.f9637f0;
        j1Var.f9350b = k.R;
        j1Var.f9349a = this;
    }

    @Override // y2.q
    public final void H0() {
        j1 j1Var = this.f9637f0;
        j1Var.f9350b = k.Q;
        j1Var.f9349a = null;
    }

    @Override // z1.e
    public final e3.c N(u uVar) {
        if (!this.f9666c0) {
            return this.f9643l0;
        }
        e3.c cVar = (e3.c) this.f9640i0.g(uVar);
        if (cVar == null) {
            return this.f9643l0;
        }
        this.f9643l0 = cVar;
        return cVar;
    }

    @Override // z1.e
    public final long u(u uVar) {
        return N(uVar).e();
    }

    @Override // z1.e
    public final v1.c v0() {
        return (v1.c) this.f9642k0.getValue();
    }
}
