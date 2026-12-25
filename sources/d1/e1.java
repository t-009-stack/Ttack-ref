package d1;

import android.view.View;
import android.widget.Magnifier;
import com.oxprobabillity.hardtack.xa;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e1 extends y2.q implements x3.o, x3.n, x3.v1, x3.g1 {

    /* renamed from: d0, reason: collision with root package name */
    public r8.c f2471d0;

    /* renamed from: e0, reason: collision with root package name */
    public r8.c f2472e0;

    /* renamed from: f0, reason: collision with root package name */
    public o1 f2473f0;

    /* renamed from: g0, reason: collision with root package name */
    public View f2474g0;

    /* renamed from: h0, reason: collision with root package name */
    public u4.c f2475h0;

    /* renamed from: i0, reason: collision with root package name */
    public a1.p1 f2476i0;

    /* renamed from: k0, reason: collision with root package name */
    public k2.f0 f2478k0;

    /* renamed from: m0, reason: collision with root package name */
    public u4.l f2480m0;

    /* renamed from: n0, reason: collision with root package name */
    public f9.c f2481n0;

    /* renamed from: j0, reason: collision with root package name */
    public final k2.j1 f2477j0 = new k2.j1(null, k2.f.S);

    /* renamed from: l0, reason: collision with root package name */
    public long f2479l0 = 9205357640488583168L;

    public e1(r8.c cVar, r8.c cVar2, o1 o1Var) {
        this.f2471d0 = cVar;
        this.f2472e0 = cVar2;
        this.f2473f0 = o1Var;
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
        a0Var.a(f1.f2502a, new d1(this, 1));
    }

    @Override // y2.q
    public final void G0() {
        K();
        this.f2481n0 = f9.j.a(0, 7, null);
        d9.z.r(C0(), null, d9.y.S, new xa(this, null, 10), 1);
    }

    @Override // y2.q
    public final void H0() {
        a1.p1 p1Var = this.f2476i0;
        if (p1Var != null) {
            ((Magnifier) p1Var.Q).dismiss();
        }
        this.f2476i0 = null;
    }

    @Override // x3.g1
    public final void K() {
        x3.l.r(this, new d1(this, 0));
    }

    @Override // x3.o
    public final void O(x3.c1 c1Var) {
        this.f2477j0.setValue(c1Var);
    }

    public final long O0() {
        if (this.f2478k0 == null) {
            this.f2478k0 = k2.s.q(new d1(this, 2));
        }
        k2.f0 f0Var = this.f2478k0;
        if (f0Var != null) {
            return ((e3.b) f0Var.getValue()).f3041a;
        }
        return 9205357640488583168L;
    }

    public final void P0() {
        a1.p1 p1Var = this.f2476i0;
        if (p1Var != null) {
            ((Magnifier) p1Var.Q).dismiss();
        }
        View view = this.f2474g0;
        if (view == null) {
            view = x3.l.x(this);
        }
        this.f2474g0 = view;
        u4.c cVar = this.f2475h0;
        if (cVar == null) {
            cVar = x3.l.v(this).f9305o0;
        }
        this.f2475h0 = cVar;
        this.f2473f0.getClass();
        this.f2476i0 = new a1.p1(14, new Magnifier(view));
        R0();
    }

    public final void Q0() {
        u4.c cVar = this.f2475h0;
        if (cVar == null) {
            cVar = x3.l.v(this).f9305o0;
            this.f2475h0 = cVar;
        }
        long j7 = ((e3.b) this.f2471d0.g(cVar)).f3041a;
        if ((j7 & 9223372034707292159L) != 9205357640488583168L && (9223372034707292159L & O0()) != 9205357640488583168L) {
            this.f2479l0 = e3.b.f(O0(), j7);
            if (this.f2476i0 == null) {
                P0();
            }
            a1.p1 p1Var = this.f2476i0;
            if (p1Var != null) {
                long j9 = this.f2479l0;
                Magnifier magnifier = (Magnifier) p1Var.Q;
                if (!Float.isNaN(Float.NaN)) {
                    magnifier.setZoom(Float.NaN);
                }
                if ((9223372034707292159L & 9205357640488583168L) != 9205357640488583168L) {
                    magnifier.show(Float.intBitsToFloat((int) (j9 >> 32)), Float.intBitsToFloat((int) (j9 & 4294967295L)), Float.intBitsToFloat((int) (9205357640488583168L >> 32)), Float.intBitsToFloat((int) (4294967295L & 9205357640488583168L)));
                } else {
                    magnifier.show(Float.intBitsToFloat((int) (j9 >> 32)), Float.intBitsToFloat((int) (j9 & 4294967295L)));
                }
            }
            R0();
            return;
        }
        this.f2479l0 = 9205357640488583168L;
        a1.p1 p1Var2 = this.f2476i0;
        if (p1Var2 != null) {
            ((Magnifier) p1Var2.Q).dismiss();
        }
    }

    public final void R0() {
        u4.c cVar;
        a1.p1 p1Var = this.f2476i0;
        if (p1Var == null || (cVar = this.f2475h0) == null) {
            return;
        }
        long L = p1Var.L();
        u4.l lVar = this.f2480m0;
        if (lVar == null || L != lVar.f8678a) {
            this.f2472e0.g(new u4.h(cVar.x(f2.b.G(p1Var.L()))));
            this.f2480m0 = new u4.l(p1Var.L());
        }
    }

    @Override // x3.n
    public final void t(x3.h0 h0Var) {
        h0Var.a();
        f9.c cVar = this.f2481n0;
        if (cVar != null) {
            cVar.r(c8.a0.f1343a);
        }
    }
}
