package l;

import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import m.c0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements View.OnTouchListener, View.OnAttachStateChangeListener {
    public final float P;
    public final int Q;
    public final int R;
    public final View S;
    public c0 T;
    public c0 U;
    public boolean V;
    public int W;
    public final int[] X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ View Z;

    public a(View view) {
        this.X = new int[2];
        this.S = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.P = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.Q = tapTimeout;
        this.R = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        c0 c0Var = this.U;
        View view = this.S;
        if (c0Var != null) {
            view.removeCallbacks(c0Var);
        }
        c0 c0Var2 = this.T;
        if (c0Var2 != null) {
            view.removeCallbacks(c0Var2);
        }
    }

    public final k b() {
        m.f fVar;
        switch (this.Y) {
            case 0:
                b bVar = ((ActionMenuItemView) this.Z).f301a0;
                if (bVar != null && (fVar = ((m.g) bVar).f6355a.f6369h0) != null) {
                    return fVar.a();
                }
                return null;
            default:
                m.f fVar2 = ((m.h) this.Z).R.f6368g0;
                if (fVar2 == null) {
                    return null;
                }
                return fVar2.a();
        }
    }

    public final boolean c() {
        k b10;
        switch (this.Y) {
            case 0:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.Z;
                h hVar = actionMenuItemView.V;
                if (hVar != null && hVar.a(actionMenuItemView.S) && (b10 = b()) != null && b10.j()) {
                    return true;
                }
                return false;
            default:
                ((m.h) this.Z).R.j();
                return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
    
        if (r14 != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009f, code lost:
    
        if (r4 != 3) goto L69;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0124  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.V = false;
        this.W = -1;
        c0 c0Var = this.T;
        if (c0Var != null) {
            this.S.removeCallbacks(c0Var);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(ActionMenuItemView actionMenuItemView) {
        this((View) actionMenuItemView);
        this.Y = 0;
        this.Z = actionMenuItemView;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a(m.h hVar, m.h hVar2) {
        this(hVar2);
        this.Y = 1;
        this.Z = hVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
