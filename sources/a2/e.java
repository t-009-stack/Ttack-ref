package a2;

import d3.a0;
import d3.g;
import d3.x;
import r3.h0;
import r3.l0;
import x3.a1;
import x3.k;
import x3.l;
import x3.m;
import x3.r1;
import x3.y1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e extends k implements r1, g, x {

    /* renamed from: f0, reason: collision with root package name */
    public r8.a f110f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f111g0;

    /* renamed from: h0, reason: collision with root package name */
    public final l0 f112h0;

    public e(r8.a aVar) {
        this.f110f0 = aVar;
        l0 a10 = h0.a(new d(0, this));
        O0(a10);
        this.f112h0 = a10;
    }

    @Override // d3.g
    public final void d0(a0 a0Var) {
        this.f111g0 = a0Var.b();
    }

    @Override // x3.r1
    public final void e0() {
        this.f112h0.e0();
    }

    @Override // x3.r1
    public final long m() {
        m mVar = b.f107a;
        u4.c cVar = l.v(this).f9305o0;
        mVar.getClass();
        int i10 = y1.f9441b;
        return a1.c(cVar.P(mVar.f9354a), cVar.P(mVar.f9355b), cVar.P(mVar.f9356c), cVar.P(mVar.f9357d));
    }

    @Override // x3.r1
    public final void y(r3.l lVar, r3.m mVar, long j7) {
        this.f112h0.y(lVar, mVar, j7);
    }
}
