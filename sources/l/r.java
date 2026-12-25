package l;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import java.util.WeakHashMap;
import l5.w;
import m.l0;
import m.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends k implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public final Context Q;
    public final i R;
    public final g S;
    public final boolean T;
    public final int U;
    public final int V;
    public final m0 W;
    public PopupWindow.OnDismissListener Z;

    /* renamed from: a0, reason: collision with root package name */
    public View f5976a0;

    /* renamed from: b0, reason: collision with root package name */
    public View f5977b0;

    /* renamed from: c0, reason: collision with root package name */
    public n f5978c0;

    /* renamed from: d0, reason: collision with root package name */
    public ViewTreeObserver f5979d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f5980e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f5981f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f5982g0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f5984i0;
    public final c X = new c(this, 1);
    public final f3.d Y = new f3.d(2, this);

    /* renamed from: h0, reason: collision with root package name */
    public int f5983h0 = 0;

    public r(Context context, i iVar, View view, int i10, boolean z3) {
        this.Q = context;
        this.R = iVar;
        this.T = z3;
        this.S = new g(iVar, LayoutInflater.from(context), z3, 2131492883);
        this.V = i10;
        Resources resources = context.getResources();
        this.U = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131099671));
        this.f5976a0 = view;
        this.W = new m0(context, i10);
        iVar.b(this, context);
    }

    @Override // l.o
    public final void a(i iVar, boolean z3) {
        if (iVar == this.R) {
            dismiss();
            n nVar = this.f5978c0;
            if (nVar != null) {
                nVar.a(iVar, z3);
            }
        }
    }

    @Override // l.q
    public final void b() {
        View view;
        boolean z3;
        Rect rect;
        if (j()) {
            return;
        }
        if (!this.f5980e0 && (view = this.f5976a0) != null) {
            this.f5977b0 = view;
            m0 m0Var = this.W;
            m.r rVar = m0Var.f6395k0;
            m.r rVar2 = m0Var.f6395k0;
            rVar.setOnDismissListener(this);
            m0Var.f6386b0 = this;
            m0Var.f6394j0 = true;
            rVar2.setFocusable(true);
            View view2 = this.f5977b0;
            if (this.f5979d0 == null) {
                z3 = true;
            } else {
                z3 = false;
            }
            ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
            this.f5979d0 = viewTreeObserver;
            if (z3) {
                viewTreeObserver.addOnGlobalLayoutListener(this.X);
            }
            view2.addOnAttachStateChangeListener(this.Y);
            m0Var.f6385a0 = view2;
            m0Var.Y = this.f5983h0;
            boolean z10 = this.f5981f0;
            Context context = this.Q;
            g gVar = this.S;
            if (!z10) {
                this.f5982g0 = k.m(gVar, context, this.U);
                this.f5981f0 = true;
            }
            int i10 = this.f5982g0;
            Rect rect2 = m0Var.f6392h0;
            Drawable background = rVar2.getBackground();
            if (background != null) {
                background.getPadding(rect2);
                m0Var.S = rect2.left + rect2.right + i10;
            } else {
                m0Var.S = i10;
            }
            rVar2.setInputMethodMode(2);
            Rect rect3 = this.P;
            if (rect3 != null) {
                rect = new Rect(rect3);
            } else {
                rect = null;
            }
            m0Var.f6393i0 = rect;
            m0Var.b();
            l0 l0Var = m0Var.R;
            l0Var.setOnKeyListener(this);
            if (this.f5984i0) {
                i iVar = this.R;
                if (iVar.f5931l != null) {
                    FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(2131492882, (ViewGroup) l0Var, false);
                    TextView textView = (TextView) frameLayout.findViewById(R.id.title);
                    if (textView != null) {
                        textView.setText(iVar.f5931l);
                    }
                    frameLayout.setEnabled(false);
                    l0Var.addHeaderView(frameLayout, null, false);
                }
            }
            m0Var.a(gVar);
            m0Var.b();
            return;
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override // l.o
    public final void c() {
        this.f5981f0 = false;
        g gVar = this.S;
        if (gVar != null) {
            gVar.notifyDataSetChanged();
        }
    }

    @Override // l.q
    public final ListView d() {
        return this.W.R;
    }

    @Override // l.q
    public final void dismiss() {
        if (j()) {
            this.W.dismiss();
        }
    }

    @Override // l.o
    public final void e(n nVar) {
        this.f5978c0 = nVar;
    }

    @Override // l.o
    public final boolean h() {
        return false;
    }

    @Override // l.o
    public final boolean i(s sVar) {
        boolean z3;
        int i10;
        if (sVar.hasVisibleItems()) {
            m mVar = new m(this.Q, sVar, this.f5977b0, this.T, this.V, 0);
            n nVar = this.f5978c0;
            mVar.f5972h = nVar;
            k kVar = mVar.f5973i;
            if (kVar != null) {
                kVar.e(nVar);
            }
            int size = sVar.f5925f.size();
            int i11 = 0;
            while (true) {
                if (i11 < size) {
                    MenuItem item = sVar.getItem(i11);
                    if (item.isVisible() && item.getIcon() != null) {
                        z3 = true;
                        break;
                    }
                    i11++;
                } else {
                    z3 = false;
                    break;
                }
            }
            mVar.f5971g = z3;
            k kVar2 = mVar.f5973i;
            if (kVar2 != null) {
                kVar2.o(z3);
            }
            mVar.f5974j = this.Z;
            this.Z = null;
            this.R.c(false);
            m0 m0Var = this.W;
            int i12 = m0Var.T;
            if (!m0Var.V) {
                i10 = 0;
            } else {
                i10 = m0Var.U;
            }
            int i13 = this.f5983h0;
            View view = this.f5976a0;
            WeakHashMap weakHashMap = w.f6235a;
            if ((Gravity.getAbsoluteGravity(i13, view.getLayoutDirection()) & 7) == 5) {
                i12 += this.f5976a0.getWidth();
            }
            if (!mVar.b()) {
                if (mVar.e != null) {
                    mVar.d(i12, i10, true, true);
                }
            }
            n nVar2 = this.f5978c0;
            if (nVar2 != null) {
                nVar2.d(sVar);
            }
            return true;
        }
        return false;
    }

    @Override // l.q
    public final boolean j() {
        if (!this.f5980e0 && this.W.f6395k0.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // l.k
    public final void n(View view) {
        this.f5976a0 = view;
    }

    @Override // l.k
    public final void o(boolean z3) {
        this.S.R = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f5980e0 = true;
        this.R.c(true);
        ViewTreeObserver viewTreeObserver = this.f5979d0;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f5979d0 = this.f5977b0.getViewTreeObserver();
            }
            this.f5979d0.removeGlobalOnLayoutListener(this.X);
            this.f5979d0 = null;
        }
        this.f5977b0.removeOnAttachStateChangeListener(this.Y);
        PopupWindow.OnDismissListener onDismissListener = this.Z;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i10 == 82) {
            dismiss();
            return true;
        }
        return false;
    }

    @Override // l.k
    public final void p(int i10) {
        this.f5983h0 = i10;
    }

    @Override // l.k
    public final void q(int i10) {
        this.W.T = i10;
    }

    @Override // l.k
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.Z = onDismissListener;
    }

    @Override // l.k
    public final void s(boolean z3) {
        this.f5984i0 = z3;
    }

    @Override // l.k
    public final void t(int i10) {
        m0 m0Var = this.W;
        m0Var.U = i10;
        m0Var.V = true;
    }

    @Override // l.k
    public final void l(i iVar) {
    }
}
