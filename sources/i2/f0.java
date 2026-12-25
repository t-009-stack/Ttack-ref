package i2;

import com.oxprobabillity.hardtack.q2;
import f1.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public o f4580d0;

    /* renamed from: e0, reason: collision with root package name */
    public r8.e f4581e0;

    /* renamed from: f0, reason: collision with root package name */
    public n1 f4582f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f4583g0;

    @Override // y2.q
    public final void H0() {
        this.f4583g0 = false;
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        boolean z3;
        v3.c1 e = m0Var.e(j7);
        if (!p0Var.o() || !this.f4583g0) {
            c8.j jVar = (c8.j) this.f4581e0.e(new u4.l((e.Q & 4294967295L) | (e.P << 32)), new u4.a(j7));
            o oVar = this.f4580d0;
            p0 p0Var2 = (p0) jVar.P;
            Object obj = jVar.Q;
            if (!s8.j.b(oVar.d(), p0Var2)) {
                oVar.f4616m.setValue(p0Var2);
                l9.c cVar = oVar.e.f4601b;
                boolean e10 = cVar.e();
                if (e10) {
                    try {
                        m mVar = oVar.f4617n;
                        float d10 = oVar.d().d(obj);
                        if (!Float.isNaN(d10)) {
                            m.a(mVar, d10);
                            oVar.h(null);
                        }
                        oVar.g(obj);
                    } finally {
                        cVar.f(null);
                    }
                }
                if (!e10) {
                    oVar.h(obj);
                }
            }
        }
        if (!p0Var.o() && !this.f4583g0) {
            z3 = false;
        } else {
            z3 = true;
        }
        this.f4583g0 = z3;
        return p0Var.x0(e.P, e.Q, d8.w.P, new q2(p0Var, this, e, 16));
    }
}
