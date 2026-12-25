package d1;

import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c1 extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f2468a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.c f2469b;

    /* renamed from: c, reason: collision with root package name */
    public final o1 f2470c;

    public c1(r8.c cVar, r8.c cVar2, o1 o1Var) {
        this.f2468a = cVar;
        this.f2469b = cVar2;
        this.f2470c = o1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return false;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new e1(this.f2468a, this.f2469b, this.f2470c);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        e1 e1Var = (e1) qVar;
        e1Var.getClass();
        o1 o1Var = e1Var.f2473f0;
        View view = e1Var.f2474g0;
        u4.c cVar = e1Var.f2475h0;
        e1Var.f2471d0 = this.f2468a;
        e1Var.f2472e0 = this.f2469b;
        o1 o1Var2 = this.f2470c;
        e1Var.f2473f0 = o1Var2;
        View x10 = x3.l.x(e1Var);
        u4.c cVar2 = x3.l.v(e1Var).f9305o0;
        if (e1Var.f2476i0 != null) {
            f4.z zVar = f1.f2502a;
            if (!Float.isNaN(Float.NaN) || !Float.isNaN(Float.NaN)) {
                o1Var2.getClass();
            }
            if (!u4.f.b(Float.NaN, Float.NaN) || !u4.f.b(Float.NaN, Float.NaN) || !o1Var2.equals(o1Var) || !x10.equals(view) || !s8.j.b(cVar2, cVar)) {
                e1Var.P0();
            }
        }
        e1Var.Q0();
    }

    public final int hashCode() {
        return this.f2470c.hashCode() + ((this.f2469b.hashCode() + a1.a.f(a1.a.b(Float.NaN, a1.a.b(Float.NaN, a1.a.g(9205357640488583168L, a1.a.f(a1.a.b(Float.NaN, this.f2468a.hashCode() * 961, 31), 31, true), 31), 31), 31), 31, true)) * 31);
    }
}
