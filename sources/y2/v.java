package y2;

import v3.c1;
import v3.m0;
import v3.o0;
import v3.p0;
import x3.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends q implements w {

    /* renamed from: d0, reason: collision with root package name */
    public float f9670d0;

    @Override // x3.w
    public final o0 d(p0 p0Var, m0 m0Var, long j7) {
        c1 e = m0Var.e(j7);
        return p0Var.x0(e.P, e.Q, d8.w.P, new a1.f(5, e, this));
    }

    public final String toString() {
        return a1.a.n(new StringBuilder("ZIndexModifier(zIndex="), this.f9670d0, ')');
    }
}
