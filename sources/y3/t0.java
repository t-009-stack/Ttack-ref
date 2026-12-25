package y3;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 extends ViewGroup {
    public final HashMap P;
    public final HashMap Q;

    public t0(Context context) {
        super(context);
        setClipChildren(false);
        this.P = new HashMap();
        this.Q = new HashMap();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<x4.h, x3.f0> getHolderToLayoutNode() {
        return this.P;
    }

    public final HashMap<x3.f0, x4.h> getLayoutNodeToHolder() {
        return this.Q;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
        for (x4.h hVar : this.P.keySet()) {
            hVar.layout(hVar.getLeft(), hVar.getTop(), hVar.getRight(), hVar.getBottom());
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z3;
        int i12;
        boolean z10 = false;
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            u3.a.a("widthMeasureSpec should be EXACTLY");
        }
        if (View.MeasureSpec.getMode(i11) == 1073741824) {
            z10 = true;
        }
        if (!z10) {
            u3.a.a("heightMeasureSpec should be EXACTLY");
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
        for (x4.h hVar : this.P.keySet()) {
            int i13 = hVar.f9466n0;
            if (i13 != Integer.MIN_VALUE && (i12 = hVar.f9467o0) != Integer.MIN_VALUE) {
                hVar.measure(i13, i12);
            }
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            x3.f0 f0Var = (x3.f0) this.P.get(childAt);
            if (childAt.isLayoutRequested() && f0Var != null) {
                x3.f0.X(f0Var, false, 7);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
    }
}
