package x4;

import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import d3.c0;
import x3.m1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends y2.q implements d3.u, ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: d0, reason: collision with root package name */
    public View f9476d0;

    /* renamed from: e0, reason: collision with root package name */
    public ViewTreeObserver f9477e0;

    /* renamed from: f0, reason: collision with root package name */
    public final q f9478f0 = new q(this, 0);

    /* renamed from: g0, reason: collision with root package name */
    public final q f9479g0 = new q(this, 1);

    @Override // y2.q
    public final void G0() {
        ViewTreeObserver viewTreeObserver = x3.l.x(this).getViewTreeObserver();
        this.f9477e0 = viewTreeObserver;
        viewTreeObserver.addOnGlobalFocusChangeListener(this);
    }

    @Override // y2.q
    public final void H0() {
        ViewTreeObserver viewTreeObserver = this.f9477e0;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalFocusChangeListener(this);
        }
        this.f9477e0 = null;
        x3.l.x(this).getViewTreeObserver().removeOnGlobalFocusChangeListener(this);
        this.f9476d0 = null;
    }

    public final c0 O0() {
        if (!this.P.f9666c0) {
            u3.a.b("visitLocalDescendants called on an unattached node");
        }
        y2.q qVar = this.P;
        if ((qVar.S & 1024) != 0) {
            boolean z3 = false;
            for (y2.q qVar2 = qVar.U; qVar2 != null; qVar2 = qVar2.U) {
                if ((qVar2.R & 1024) != 0) {
                    y2.q qVar3 = qVar2;
                    m2.e eVar = null;
                    while (qVar3 != null) {
                        if (qVar3 instanceof c0) {
                            c0 c0Var = (c0) qVar3;
                            if (z3) {
                                return c0Var;
                            }
                            z3 = true;
                        } else if ((qVar3.R & 1024) != 0 && (qVar3 instanceof x3.k)) {
                            int i10 = 0;
                            for (y2.q qVar4 = ((x3.k) qVar3).f9352e0; qVar4 != null; qVar4 = qVar4.U) {
                                if ((qVar4.R & 1024) != 0) {
                                    i10++;
                                    if (i10 == 1) {
                                        qVar3 = qVar4;
                                    } else {
                                        if (eVar == null) {
                                            eVar = new m2.e(new y2.q[16]);
                                        }
                                        if (qVar3 != null) {
                                            eVar.b(qVar3);
                                            qVar3 = null;
                                        }
                                        eVar.b(qVar4);
                                    }
                                }
                            }
                            if (i10 == 1) {
                            }
                        }
                        qVar3 = x3.l.e(eVar);
                    }
                }
            }
        }
        throw new IllegalStateException("Could not find focus target of embedded view wrapper");
    }

    @Override // d3.u
    public final void R(d3.r rVar) {
        rVar.d(false);
        rVar.b(this.f9478f0);
        rVar.e(this.f9479g0);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        boolean z3;
        if (x3.l.v(this).f9294d0 != null) {
            View c10 = j.c(this);
            d3.l focusOwner = ((y3.t) x3.l.w(this)).getFocusOwner();
            m1 w10 = x3.l.w(this);
            boolean z10 = true;
            if (view != null && !view.equals(w10)) {
                for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                    if (parent == c10.getParent()) {
                        z3 = true;
                        break;
                    }
                }
            }
            z3 = false;
            if (view2 != null && !view2.equals(w10)) {
                for (ViewParent parent2 = view2.getParent(); parent2 != null; parent2 = parent2.getParent()) {
                    if (parent2 == c10.getParent()) {
                        break;
                    }
                }
            }
            z10 = false;
            if (z3 && z10) {
                this.f9476d0 = view2;
                return;
            }
            if (z10) {
                this.f9476d0 = view2;
                c0 O0 = O0();
                if (!O0.T0().a()) {
                    d3.d.w(O0);
                    return;
                }
                return;
            }
            if (z3) {
                this.f9476d0 = null;
                if (O0().T0().b()) {
                    ((d3.p) focusOwner).c(8, false, false);
                    return;
                }
                return;
            }
            this.f9476d0 = null;
        }
    }
}
