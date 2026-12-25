package l1;

import k2.g1;
import v3.c1;
import v3.m0;
import v3.o0;
import v3.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 extends y2.q implements x3.w {

    /* renamed from: d0, reason: collision with root package name */
    public float f5994d0;

    /* renamed from: e0, reason: collision with root package name */
    public g1 f5995e0;

    @Override // x3.w
    public final o0 d(p0 p0Var, m0 m0Var, long j7) {
        int i10;
        int j9;
        g1 g1Var = this.f5995e0;
        if (g1Var != null && ((Number) g1Var.getValue()).intValue() != Integer.MAX_VALUE) {
            i10 = Math.round(((Number) g1Var.getValue()).floatValue() * this.f5994d0);
        } else {
            i10 = Integer.MAX_VALUE;
        }
        if (i10 != Integer.MAX_VALUE) {
            j9 = i10;
        } else {
            j9 = u4.a.j(j7);
        }
        int i11 = u4.a.i(j7);
        if (i10 == Integer.MAX_VALUE) {
            i10 = u4.a.h(j7);
        }
        c1 e = m0Var.e(u4.b.a(j9, i10, i11, u4.a.g(j7)));
        return p0Var.x0(e.P, e.Q, d8.w.P, new c2.q(e, 10));
    }
}
