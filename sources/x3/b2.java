package x3;

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b2 implements k2.c {
    public final Object P;
    public final ArrayList Q = new ArrayList();
    public Object R;

    public b2(f0 f0Var) {
        this.P = f0Var;
        this.R = f0Var;
    }

    @Override // k2.c
    public final void b(int i10, Object obj) {
        ((f0) this.R).B(i10, (f0) obj);
    }

    public final void c() {
        this.Q.clear();
        this.R = this.P;
        ((f0) this.P).R();
    }

    @Override // k2.c
    public final void e(Object obj) {
        this.Q.add(this.R);
        this.R = obj;
    }

    @Override // k2.c
    public final void f() {
        g4.b rectManager;
        z2.c cVar;
        g4.b rectManager2;
        f0 f0Var = (f0) this.R;
        z0 z0Var = f0Var.v0;
        if (!f0Var.H()) {
            u3.a.a("onReuse is only expected on attached node");
        }
        x4.w wVar = f0Var.f9295e0;
        if (wVar != null) {
            View view = wVar.Q;
            if (view.getParent() != wVar) {
                wVar.addView(view);
            } else {
                wVar.U.a();
            }
        }
        v3.j0 j0Var = f0Var.f9313x0;
        if (j0Var != null) {
            j0Var.h(false);
        }
        f0Var.f9300j0 = false;
        if (f0Var.G0) {
            f0Var.G0 = false;
        } else {
            y2.q qVar = f0Var.v0.e;
            for (y2.q qVar2 = qVar; qVar2 != null; qVar2 = qVar2.T) {
                if (qVar2.f9666c0) {
                    qVar2.J0();
                }
            }
            for (y2.q qVar3 = qVar; qVar3 != null; qVar3 = qVar3.T) {
                if (qVar3.f9666c0) {
                    qVar3.L0();
                }
            }
            while (qVar != null) {
                if (qVar.f9666c0) {
                    qVar.F0();
                }
                qVar = qVar.T;
            }
        }
        int i10 = f0Var.Q;
        m1 m1Var = f0Var.f9294d0;
        if (m1Var != null && (rectManager2 = ((y3.t) m1Var).getRectManager()) != null) {
            rectManager2.g(f0Var);
        }
        f0Var.Q = f4.p.f3662a.addAndGet(1);
        m1 m1Var2 = f0Var.f9294d0;
        if (m1Var2 != null) {
            y3.t tVar = (y3.t) m1Var2;
            tVar.getLayoutNodes().g(i10);
            tVar.getLayoutNodes().i(f0Var.Q, f0Var);
        }
        for (y2.q qVar4 = z0Var.f9446f; qVar4 != null; qVar4 = qVar4.U) {
            qVar4.E0();
        }
        z0Var.e();
        if (z0Var.d(8)) {
            f0Var.F();
        }
        f0.Y(f0Var);
        m1 m1Var3 = f0Var.f9294d0;
        if (m1Var3 != null && (cVar = ((y3.t) m1Var3).D0) != null) {
            y3.t tVar2 = cVar.R;
            z.j0 j0Var2 = cVar.P;
            y0.x xVar = cVar.W;
            if (xVar.e(i10)) {
                j0Var2.a(tVar2, i10, false);
            }
            f4.n w10 = f0Var.w();
            if (w10 != null && w10.P.b(f4.v.f3692q)) {
                xVar.a(f0Var.Q);
                j0Var2.a(tVar2, f0Var.Q, true);
            }
        }
        m1 m1Var4 = f0Var.f9294d0;
        if (m1Var4 != null && (rectManager = ((y3.t) m1Var4).getRectManager()) != null) {
            rectManager.e(f0Var, true);
        }
    }

    @Override // k2.c
    public final /* bridge */ /* synthetic */ void g(int i10, Object obj) {
    }

    @Override // k2.c
    public final void h() {
        m1 m1Var = ((f0) this.P).f9294d0;
        if (m1Var != null) {
            ((y3.t) m1Var).u();
        }
    }

    @Override // k2.c
    public final void i(int i10, int i11, int i12) {
        ((f0) this.R).L(i10, i11, i12);
    }

    @Override // k2.c
    public final Object j() {
        return this.R;
    }

    @Override // k2.c
    public final void k(int i10, int i11) {
        ((f0) this.R).S(i10, i11);
    }

    @Override // k2.c
    public final void m() {
        this.R = this.Q.remove(r0.size() - 1);
    }
}
