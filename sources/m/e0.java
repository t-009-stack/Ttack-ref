package m;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e0 extends ViewGroup {
    public boolean P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public float V;
    public boolean W;

    /* renamed from: a0, reason: collision with root package name */
    public int[] f6339a0;

    /* renamed from: b0, reason: collision with root package name */
    public int[] f6340b0;

    /* renamed from: c0, reason: collision with root package name */
    public Drawable f6341c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f6342d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f6343e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f6344f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f6345g0;

    public e0(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.P = true;
        this.Q = -1;
        this.R = 0;
        this.T = 8388659;
        a8.u0 D = a8.u0.D(context, attributeSet, i.a.f4538i, i10);
        TypedArray typedArray = (TypedArray) D.Q;
        int i11 = typedArray.getInt(1, -1);
        if (i11 >= 0) {
            setOrientation(i11);
        }
        int i12 = typedArray.getInt(0, -1);
        if (i12 >= 0) {
            setGravity(i12);
        }
        boolean z3 = typedArray.getBoolean(2, true);
        if (!z3) {
            setBaselineAligned(z3);
        }
        this.V = typedArray.getFloat(4, -1.0f);
        this.Q = typedArray.getInt(3, -1);
        this.W = typedArray.getBoolean(7, false);
        setDividerDrawable(D.q(5));
        this.f6344f0 = typedArray.getInt(8, 0);
        this.f6345g0 = typedArray.getDimensionPixelSize(6, 0);
        D.I();
    }

    public final void b(Canvas canvas, int i10) {
        this.f6341c0.setBounds(getPaddingLeft() + this.f6345g0, i10, (getWidth() - getPaddingRight()) - this.f6345g0, this.f6343e0 + i10);
        this.f6341c0.draw(canvas);
    }

    public final void c(Canvas canvas, int i10) {
        this.f6341c0.setBounds(i10, getPaddingTop() + this.f6345g0, this.f6342d0 + i10, (getHeight() - getPaddingBottom()) - this.f6345g0);
        this.f6341c0.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d0;
    }

    @Override // android.view.ViewGroup
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public d0 generateDefaultLayoutParams() {
        int i10 = this.S;
        if (i10 == 0) {
            return new d0(-2);
        }
        if (i10 == 1) {
            return new d0(-1);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public d0 generateLayoutParams(AttributeSet attributeSet) {
        return new d0(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public d0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new d0(layoutParams);
    }

    public final boolean g(int i10) {
        if (i10 == 0) {
            if ((this.f6344f0 & 1) == 0) {
                return false;
            }
            return true;
        }
        if (i10 == getChildCount()) {
            if ((this.f6344f0 & 4) == 0) {
                return false;
            }
            return true;
        }
        if ((this.f6344f0 & 2) != 0) {
            for (int i11 = i10 - 1; i11 >= 0; i11--) {
                if (getChildAt(i11).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public int getBaseline() {
        int i10;
        if (this.Q < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i11 = this.Q;
        if (childCount > i11) {
            View childAt = getChildAt(i11);
            int baseline = childAt.getBaseline();
            if (baseline == -1) {
                if (this.Q == 0) {
                    return -1;
                }
                throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
            }
            int i12 = this.R;
            if (this.S == 1 && (i10 = this.T & 112) != 48) {
                if (i10 != 16) {
                    if (i10 == 80) {
                        i12 = ((getBottom() - getTop()) - getPaddingBottom()) - this.U;
                    }
                } else {
                    i12 += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.U) / 2;
                }
            }
            return i12 + ((ViewGroup.MarginLayoutParams) ((d0) childAt.getLayoutParams())).topMargin + baseline;
        }
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
    }

    public int getBaselineAlignedChildIndex() {
        return this.Q;
    }

    public Drawable getDividerDrawable() {
        return this.f6341c0;
    }

    public int getDividerPadding() {
        return this.f6345g0;
    }

    public int getDividerWidth() {
        return this.f6342d0;
    }

    public int getGravity() {
        return this.T;
    }

    public int getOrientation() {
        return this.S;
    }

    public int getShowDividers() {
        return this.f6344f0;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.V;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i10;
        int left2;
        int bottom;
        if (this.f6341c0 != null) {
            int i11 = 0;
            if (this.S == 1) {
                int virtualChildCount = getVirtualChildCount();
                while (i11 < virtualChildCount) {
                    View childAt = getChildAt(i11);
                    if (childAt != null && childAt.getVisibility() != 8 && g(i11)) {
                        b(canvas, (childAt.getTop() - ((ViewGroup.MarginLayoutParams) ((d0) childAt.getLayoutParams())).topMargin) - this.f6343e0);
                    }
                    i11++;
                }
                if (g(virtualChildCount)) {
                    View childAt2 = getChildAt(virtualChildCount - 1);
                    if (childAt2 == null) {
                        bottom = (getHeight() - getPaddingBottom()) - this.f6343e0;
                    } else {
                        bottom = childAt2.getBottom() + ((ViewGroup.MarginLayoutParams) ((d0) childAt2.getLayoutParams())).bottomMargin;
                    }
                    b(canvas, bottom);
                    return;
                }
                return;
            }
            int virtualChildCount2 = getVirtualChildCount();
            boolean a10 = q1.a(this);
            while (i11 < virtualChildCount2) {
                View childAt3 = getChildAt(i11);
                if (childAt3 != null && childAt3.getVisibility() != 8 && g(i11)) {
                    d0 d0Var = (d0) childAt3.getLayoutParams();
                    if (a10) {
                        left2 = childAt3.getRight() + ((ViewGroup.MarginLayoutParams) d0Var).rightMargin;
                    } else {
                        left2 = (childAt3.getLeft() - ((ViewGroup.MarginLayoutParams) d0Var).leftMargin) - this.f6342d0;
                    }
                    c(canvas, left2);
                }
                i11++;
            }
            if (g(virtualChildCount2)) {
                View childAt4 = getChildAt(virtualChildCount2 - 1);
                if (childAt4 == null) {
                    if (a10) {
                        right = getPaddingLeft();
                    } else {
                        left = getWidth() - getPaddingRight();
                        i10 = this.f6342d0;
                        right = left - i10;
                    }
                } else {
                    d0 d0Var2 = (d0) childAt4.getLayoutParams();
                    if (a10) {
                        left = childAt4.getLeft() - ((ViewGroup.MarginLayoutParams) d0Var2).leftMargin;
                        i10 = this.f6342d0;
                        right = left - i10;
                    } else {
                        right = childAt4.getRight() + ((ViewGroup.MarginLayoutParams) d0Var2).rightMargin;
                    }
                }
                c(canvas, right);
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r23, int r24, int r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.e0.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x04f9  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0527  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r39, int r40) {
        /*
            Method dump skipped, instructions count: 2151
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m.e0.onMeasure(int, int):void");
    }

    public void setBaselineAligned(boolean z3) {
        this.P = z3;
    }

    public void setBaselineAlignedChildIndex(int i10) {
        if (i10 >= 0 && i10 < getChildCount()) {
            this.Q = i10;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f6341c0) {
            return;
        }
        this.f6341c0 = drawable;
        boolean z3 = false;
        if (drawable != null) {
            this.f6342d0 = drawable.getIntrinsicWidth();
            this.f6343e0 = drawable.getIntrinsicHeight();
        } else {
            this.f6342d0 = 0;
            this.f6343e0 = 0;
        }
        if (drawable == null) {
            z3 = true;
        }
        setWillNotDraw(z3);
        requestLayout();
    }

    public void setDividerPadding(int i10) {
        this.f6345g0 = i10;
    }

    public void setGravity(int i10) {
        if (this.T != i10) {
            if ((8388615 & i10) == 0) {
                i10 |= 8388611;
            }
            if ((i10 & 112) == 0) {
                i10 |= 48;
            }
            this.T = i10;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i10) {
        int i11 = i10 & 8388615;
        int i12 = this.T;
        if ((8388615 & i12) != i11) {
            this.T = i11 | ((-8388616) & i12);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z3) {
        this.W = z3;
    }

    public void setOrientation(int i10) {
        if (this.S != i10) {
            this.S = i10;
            requestLayout();
        }
    }

    public void setShowDividers(int i10) {
        if (i10 != this.f6344f0) {
            requestLayout();
        }
        this.f6344f0 = i10;
    }

    public void setVerticalGravity(int i10) {
        int i11 = i10 & 112;
        int i12 = this.T;
        if ((i12 & 112) != i11) {
            this.T = i11 | (i12 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f10) {
        this.V = Math.max(0.0f, f10);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
