package y3;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends y2.q implements c4.a, x3.v1, p3.e, x3.w, x3.a2, x3.j {

    /* renamed from: d0, reason: collision with root package name */
    public final a1.h f9743d0 = new a1.h(21, this);

    /* renamed from: e0, reason: collision with root package name */
    public final /* synthetic */ t f9744e0;

    public k(t tVar) {
        this.f9744e0 = tVar;
    }

    @Override // p3.e
    public final boolean T(KeyEvent keyEvent) {
        d3.f fVar;
        int i10;
        boolean z3;
        int[] iArr = d3.h.f2821a;
        long b10 = p3.c.b(keyEvent);
        boolean z10 = true;
        int i11 = 2;
        if (p3.a.a(b10, p3.a.f7545b)) {
            fVar = new d3.f(2);
        } else if (p3.a.a(b10, p3.a.f7546c)) {
            fVar = new d3.f(1);
        } else if (p3.a.a(b10, p3.a.f7558p)) {
            if (keyEvent.isShiftPressed()) {
                i10 = 2;
            } else {
                i10 = 1;
            }
            fVar = new d3.f(i10);
        } else if (p3.a.a(b10, p3.a.f7549g)) {
            fVar = new d3.f(4);
        } else if (p3.a.a(b10, p3.a.f7548f)) {
            fVar = new d3.f(3);
        } else if (!p3.a.a(b10, p3.a.f7547d) && !p3.a.a(b10, p3.a.C)) {
            if (!p3.a.a(b10, p3.a.e) && !p3.a.a(b10, p3.a.D)) {
                if (!p3.a.a(b10, p3.a.f7550h) && !p3.a.a(b10, p3.a.f7560r) && !p3.a.a(b10, p3.a.E)) {
                    if (!p3.a.a(b10, p3.a.f7544a) && !p3.a.a(b10, p3.a.f7563u)) {
                        fVar = null;
                    } else {
                        fVar = new d3.f(8);
                    }
                } else {
                    fVar = new d3.f(7);
                }
            } else {
                fVar = new d3.f(6);
            }
        } else {
            fVar = new d3.f(5);
        }
        if (fVar != null) {
            int i12 = fVar.f2820a;
            if (p3.c.c(keyEvent) == 2) {
                t tVar = this.f9744e0;
                d3.c0 g5 = ((d3.p) tVar.getFocusOwner()).g();
                if (g5 == null || !g5.f2813d0 || !tVar.s(i12)) {
                    Boolean f10 = ((d3.p) tVar.getFocusOwner()).f(i12, tVar.getEmbeddedViewFocusRect(), new a1.h(20, fVar));
                    if (f10 != null) {
                        z3 = f10.booleanValue();
                    } else {
                        z3 = true;
                    }
                    if (!z3) {
                        if (i12 != 1 && i12 != 2) {
                            z10 = false;
                        }
                        if (z10) {
                            Integer c10 = d3.h.c(i12);
                            if (c10 != null) {
                                i11 = c10.intValue();
                            }
                            FocusFinder focusFinder = FocusFinder.getInstance();
                            View rootView = tVar.getRootView();
                            s8.j.d("null cannot be cast to non-null type android.view.ViewGroup", rootView);
                            View findNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, tVar.getView(), i11);
                            if (findNextFocus == null || findNextFocus.equals(tVar)) {
                                return ((d3.p) tVar.getFocusOwner()).i(i12);
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        v3.c1 e = m0Var.e(j7);
        return p0Var.Q(e.P, e.Q, d8.w.P, this.f9743d0, new a1.g0(e, 5));
    }

    @Override // p3.e
    public final boolean h(KeyEvent keyEvent) {
        return false;
    }

    @Override // x3.a2
    public final Object l() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // c4.a
    public final Object q(x3.c1 c1Var, c3.b bVar, j8.c cVar) {
        e3.c cVar2;
        long N = c1Var.N(0L);
        e3.c cVar3 = (e3.c) bVar.a();
        if (cVar3 != null) {
            cVar2 = cVar3.j(N);
        } else {
            cVar2 = null;
        }
        if (cVar2 != null) {
            this.f9744e0.requestRectangleOnScreen(new Rect((int) cVar2.f3042a, (int) cVar2.f3043b, (int) cVar2.f3044c, (int) cVar2.f3045d), false);
        }
        return c8.a0.f1343a;
    }

    @Override // x3.v1
    public final void D(f4.a0 a0Var) {
    }
}
