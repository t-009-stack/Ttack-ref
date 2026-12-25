package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.WeakHashMap;
import l5.w;
import m.q0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ActionBarContainer extends FrameLayout {
    public boolean P;
    public View Q;
    public View R;
    public Drawable S;
    public Drawable T;
    public Drawable U;
    public final boolean V;
    public boolean W;

    /* renamed from: a0, reason: collision with root package name */
    public final int f316a0;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m.a aVar = new m.a(this);
        WeakHashMap weakHashMap = w.f6235a;
        setBackground(aVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f4531a);
        boolean z3 = false;
        this.S = obtainStyledAttributes.getDrawable(0);
        this.T = obtainStyledAttributes.getDrawable(2);
        this.f316a0 = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == 2131296440) {
            this.V = true;
            this.U = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.V ? !(this.S != null || this.T != null) : this.U == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.S;
        if (drawable != null && drawable.isStateful()) {
            this.S.setState(getDrawableState());
        }
        Drawable drawable2 = this.T;
        if (drawable2 != null && drawable2.isStateful()) {
            this.T.setState(getDrawableState());
        }
        Drawable drawable3 = this.U;
        if (drawable3 != null && drawable3.isStateful()) {
            this.U.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.S;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.T;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.U;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.Q = findViewById(2131296295);
        this.R = findViewById(2131296303);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.P && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
        super.onLayout(z3, i10, i11, i12, i13);
        boolean z10 = true;
        if (this.V) {
            Drawable drawable = this.U;
            if (drawable != null) {
                drawable.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z10 = false;
            }
        } else {
            if (this.S != null) {
                if (this.Q.getVisibility() == 0) {
                    this.S.setBounds(this.Q.getLeft(), this.Q.getTop(), this.Q.getRight(), this.Q.getBottom());
                } else {
                    View view = this.R;
                    if (view != null && view.getVisibility() == 0) {
                        this.S.setBounds(this.R.getLeft(), this.R.getTop(), this.R.getRight(), this.R.getBottom());
                    } else {
                        this.S.setBounds(0, 0, 0, 0);
                    }
                }
            } else {
                z10 = false;
            }
            this.W = false;
        }
        if (z10) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        if (this.Q == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i12 = this.f316a0) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i12, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.Q == null) {
            return;
        }
        View.MeasureSpec.getMode(i11);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.S;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.S);
        }
        this.S = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.Q;
            if (view != null) {
                this.S.setBounds(view.getLeft(), this.Q.getTop(), this.Q.getRight(), this.Q.getBottom());
            }
        }
        boolean z3 = false;
        if (!this.V ? !(this.S != null || this.T != null) : this.U == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.U;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.U);
        }
        this.U = drawable;
        boolean z3 = this.V;
        boolean z10 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z3 && (drawable2 = this.U) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z3 ? !(this.S != null || this.T != null) : this.U == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2 = this.T;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.T);
        }
        this.T = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.W && this.T != null) {
                throw null;
            }
        }
        boolean z3 = false;
        if (!this.V ? !(this.S != null || this.T != null) : this.U == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        invalidate();
        invalidateOutline();
    }

    public void setTransitioning(boolean z3) {
        int i10;
        this.P = z3;
        if (z3) {
            i10 = 393216;
        } else {
            i10 = 262144;
        }
        setDescendantFocusability(i10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        boolean z3;
        super.setVisibility(i10);
        if (i10 == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Drawable drawable = this.S;
        if (drawable != null) {
            drawable.setVisible(z3, false);
        }
        Drawable drawable2 = this.T;
        if (drawable2 != null) {
            drawable2.setVisible(z3, false);
        }
        Drawable drawable3 = this.U;
        if (drawable3 != null) {
            drawable3.setVisible(z3, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.S;
        boolean z3 = this.V;
        if (drawable != drawable2 || z3) {
            if (drawable != this.T || !this.W) {
                if ((drawable == this.U && z3) || super.verifyDrawable(drawable)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }

    public void setTabContainer(q0 q0Var) {
    }
}
