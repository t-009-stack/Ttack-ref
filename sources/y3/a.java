package y3;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a extends ViewGroup {
    public WeakReference P;
    public IBinder Q;
    public x2 R;
    public k2.w S;
    public j2 T;
    public boolean U;
    public boolean V;
    public boolean W;

    public a(Context context) {
        super(context, null, 0);
        setClipChildren(false);
        setClipToPadding(false);
        setImportantForAccessibility(1);
        f3.d dVar = new f3.d(3, this);
        addOnAttachStateChangeListener(dVar);
        b1.z zVar = new b1.z(23);
        f2.f.r(this).f8501a.add(zVar);
        this.T = new j2(this, dVar, zVar, 0);
    }

    private final void setParentContext(k2.w wVar) {
        if (this.S != wVar) {
            this.S = wVar;
            if (wVar != null) {
                this.P = null;
            }
            x2 x2Var = this.R;
            if (x2Var != null) {
                x2Var.a();
                this.R = null;
                if (isAttachedToWindow()) {
                    e();
                }
            }
        }
    }

    private final void setPreviousAttachedWindowToken(IBinder iBinder) {
        if (this.Q != iBinder) {
            this.Q = iBinder;
            this.P = null;
        }
    }

    public abstract void a(int i10, k2.r rVar);

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        b();
        super.addView(view);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        b();
        return super.addViewInLayout(view, i10, layoutParams);
    }

    public final void b() {
        if (this.V) {
            return;
        }
        throw new UnsupportedOperationException("Cannot add views to " + getClass().getSimpleName() + "; only Compose content is supported");
    }

    public final void c() {
        if (this.S == null && !isAttachedToWindow()) {
            throw new IllegalStateException("createComposition requires either a parent reference or the View to be attachedto a window. Attach the View or call setParentCompositionReference.");
        }
        e();
    }

    public final void d() {
        x2 x2Var = this.R;
        if (x2Var != null) {
            x2Var.a();
        }
        this.R = null;
        requestLayout();
    }

    public final void e() {
        if (this.R == null) {
            try {
                this.V = true;
                this.R = z2.a(this, i(), new s2.d(new a1.i(3, this), true, -656146368));
            } finally {
                this.V = false;
            }
        }
    }

    public void f(boolean z3, int i10, int i11, int i12, int i13) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.layout(getPaddingLeft(), getPaddingTop(), (i12 - i10) - getPaddingRight(), (i13 - i11) - getPaddingBottom());
        }
    }

    public void g(int i10, int i11) {
        View childAt = getChildAt(0);
        if (childAt == null) {
            super.onMeasure(i10, i11);
            return;
        }
        childAt.measure(View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - getPaddingLeft()) - getPaddingRight()), View.MeasureSpec.getMode(i10)), View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i11) - getPaddingTop()) - getPaddingBottom()), View.MeasureSpec.getMode(i11)));
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + childAt.getMeasuredWidth(), getPaddingBottom() + getPaddingTop() + childAt.getMeasuredHeight());
    }

    /* renamed from: getAutoClearFocusBehavior-4UtRPd4, reason: not valid java name */
    public final int m1getAutoClearFocusBehavior4UtRPd4() {
        w0 w0Var;
        Object tag = getTag(2131296323);
        if (tag instanceof w0) {
            w0Var = (w0) tag;
        } else {
            w0Var = null;
        }
        if (w0Var != null) {
            return w0Var.f9850a;
        }
        return 1;
    }

    public final boolean getHasComposition() {
        if (this.R != null) {
            return true;
        }
        return false;
    }

    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return true;
    }

    public final boolean getShowLayoutBounds() {
        return this.U;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final k2.w i() {
        k2.x1 x1Var;
        h8.h hVar;
        k2.e eVar;
        androidx.lifecycle.v vVar;
        k2.w wVar;
        k2.w wVar2 = this.S;
        if (wVar2 == null) {
            wVar2 = u2.b(this);
            if (wVar2 == null) {
                Object parent = getParent();
                while (wVar2 == null && (parent instanceof View)) {
                    View view = (View) parent;
                    wVar2 = u2.b(view);
                    parent = f2.f.q(view);
                }
            }
            h8.c cVar = null;
            if (wVar2 != null) {
                if ((wVar2 instanceof k2.x1) && ((k2.v1) ((k2.x1) wVar2).f5713u.getValue()).compareTo(k2.v1.Q) <= 0) {
                    wVar = null;
                } else {
                    wVar = wVar2;
                }
                if (wVar != null) {
                    this.P = new WeakReference(wVar);
                }
            } else {
                wVar2 = null;
            }
            if (wVar2 == null) {
                WeakReference weakReference = this.P;
                if (weakReference == null || (wVar2 = (k2.w) weakReference.get()) == null || ((wVar2 instanceof k2.x1) && ((k2.v1) ((k2.x1) wVar2).f5713u.getValue()).compareTo(k2.v1.Q) <= 0)) {
                    wVar2 = null;
                }
                if (wVar2 == null) {
                    if (!isAttachedToWindow()) {
                        u3.a.b("Cannot locate windowRecomposer; View " + this + " is not attached to a window");
                    }
                    Object parent2 = getParent();
                    View view2 = this;
                    while (parent2 instanceof View) {
                        View view3 = (View) parent2;
                        if (view3.getId() == 16908290) {
                            break;
                        }
                        view2 = view3;
                        parent2 = view3.getParent();
                    }
                    k2.w b10 = u2.b(view2);
                    if (b10 == null) {
                        ((p2) q2.f9781a.get()).getClass();
                        h8.i iVar = h8.i.P;
                        c8.o oVar = p0.f9771b0;
                        if (Looper.myLooper() == Looper.getMainLooper()) {
                            hVar = (h8.h) p0.f9771b0.getValue();
                        } else {
                            hVar = (h8.h) p0.f9772c0.get();
                            if (hVar == null) {
                                throw new IllegalStateException("no AndroidUiDispatcher for this thread");
                            }
                        }
                        h8.h G = hVar.G(iVar);
                        k2.e eVar2 = (k2.e) G.C(k2.f.R);
                        if (eVar2 != null) {
                            k2.e eVar3 = new k2.e(eVar2);
                            k2.t0 t0Var = (k2.t0) eVar3.R;
                            synchronized (t0Var.f5673b) {
                                t0Var.f5672a = false;
                                eVar = eVar3;
                            }
                        } else {
                            eVar = 0;
                        }
                        a9.l lVar = new a9.l();
                        h8.h hVar2 = (y2.s) G.C(y2.c.f9653e0);
                        if (hVar2 == null) {
                            hVar2 = new v1();
                            lVar.Q = hVar2;
                        }
                        if (eVar != 0) {
                            iVar = eVar;
                        }
                        h8.h G2 = G.G(iVar).G(hVar2);
                        k2.x1 x1Var2 = new k2.x1(G2);
                        synchronized (x1Var2.f5696c) {
                            x1Var2.f5712t = true;
                        }
                        i9.d a10 = d9.z.a(G2);
                        androidx.lifecycle.t d10 = androidx.lifecycle.m0.d(view2);
                        if (d10 != null) {
                            vVar = d10.g();
                        } else {
                            vVar = null;
                        }
                        if (vVar != null) {
                            view2.addOnAttachStateChangeListener(new r2(view2, x1Var2));
                            vVar.a(new t2(a10, eVar, x1Var2, lVar, view2));
                            view2.setTag(2131296320, x1Var2);
                            d9.w0 w0Var = d9.w0.P;
                            Handler handler = view2.getHandler();
                            int i10 = e9.e.f3107a;
                            view2.addOnAttachStateChangeListener(new f3.d(4, d9.z.r(w0Var, new e9.d(handler, "windowRecomposer cleanup", false).U, null, new h9.e(x1Var2, view2, cVar, 9), 2)));
                            x1Var = x1Var2;
                        } else {
                            u3.a.c("ViewTreeLifecycleOwner not found from " + view2);
                            throw new RuntimeException();
                        }
                    } else if (b10 instanceof k2.x1) {
                        x1Var = (k2.x1) b10;
                    } else {
                        throw new IllegalStateException("root viewTreeParentCompositionContext is not a Recomposer");
                    }
                    if (((k2.v1) x1Var.f5713u.getValue()).compareTo(k2.v1.Q) > 0) {
                        cVar = x1Var;
                    }
                    if (cVar != null) {
                        this.P = new WeakReference(cVar);
                    }
                    return x1Var;
                }
            }
        }
        return wVar2;
    }

    @Override // android.view.ViewGroup
    public final boolean isTransitionGroup() {
        if (this.W && !super.isTransitionGroup()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        setPreviousAttachedWindowToken(getWindowToken());
        if (getShouldCreateCompositionOnAttachedToWindow()) {
            e();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
        f(z3, i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        e();
        g(i10, i11);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        View childAt = getChildAt(0);
        if (childAt != null) {
            childAt.setLayoutDirection(i10);
        }
    }

    /* renamed from: setAutoClearFocusBehavior-17tfJxM, reason: not valid java name */
    public final void m2setAutoClearFocusBehavior17tfJxM(int i10) {
        setTag(2131296323, new w0(i10));
    }

    public final void setParentCompositionContext(k2.w wVar) {
        setParentContext(wVar);
    }

    public final void setShowLayoutBounds(boolean z3) {
        this.U = z3;
        KeyEvent.Callback childAt = getChildAt(0);
        if (childAt != null) {
            ((t) ((x3.m1) childAt)).setShowLayoutBounds(z3);
        }
    }

    @Override // android.view.ViewGroup
    public void setTransitionGroup(boolean z3) {
        super.setTransitionGroup(z3);
        this.W = true;
    }

    public final void setViewCompositionStrategy(k2 k2Var) {
        j2 j2Var = this.T;
        if (j2Var != null) {
            j2Var.a();
        }
        ((f0) k2Var).getClass();
        f3.d dVar = new f3.d(3, this);
        addOnAttachStateChangeListener(dVar);
        b1.z zVar = new b1.z(23);
        f2.f.r(this).f8501a.add(zVar);
        this.T = new j2(this, dVar, zVar, 0);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        b();
        super.addView(view, i10);
    }

    @Override // android.view.ViewGroup
    public final boolean addViewInLayout(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z3) {
        b();
        return super.addViewInLayout(view, i10, layoutParams, z3);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, int i11) {
        b();
        super.addView(view, i10, i11);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, layoutParams);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        b();
        super.addView(view, i10, layoutParams);
    }

    private static /* synthetic */ void getDisposeViewCompositionStrategy$annotations() {
    }

    public static /* synthetic */ void getShowLayoutBounds$annotations() {
    }
}
