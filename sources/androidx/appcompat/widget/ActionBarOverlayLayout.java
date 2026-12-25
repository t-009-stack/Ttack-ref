package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.widget.OverScroller;
import androidx.core.widget.NestedScrollView;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import l5.e;
import l5.f;
import l5.p;
import l5.w;
import m.d;
import m.n1;
import m.q1;
import m.x;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements e, f {

    /* renamed from: q0, reason: collision with root package name */
    public static final int[] f321q0 = {2130903043, R.attr.windowContentOverlay};
    public int P;
    public ContentFrameLayout Q;
    public ActionBarContainer R;
    public x S;
    public Drawable T;
    public boolean U;
    public boolean V;
    public boolean W;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f322a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f323b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f324c0;

    /* renamed from: d0, reason: collision with root package name */
    public final Rect f325d0;

    /* renamed from: e0, reason: collision with root package name */
    public final Rect f326e0;

    /* renamed from: f0, reason: collision with root package name */
    public final Rect f327f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Rect f328g0;

    /* renamed from: h0, reason: collision with root package name */
    public final Rect f329h0;

    /* renamed from: i0, reason: collision with root package name */
    public final Rect f330i0;

    /* renamed from: j0, reason: collision with root package name */
    public final Rect f331j0;

    /* renamed from: k0, reason: collision with root package name */
    public OverScroller f332k0;

    /* renamed from: l0, reason: collision with root package name */
    public ViewPropertyAnimator f333l0;

    /* renamed from: m0, reason: collision with root package name */
    public final m.b f334m0;

    /* renamed from: n0, reason: collision with root package name */
    public final m.c f335n0;

    /* renamed from: o0, reason: collision with root package name */
    public final m.c f336o0;

    /* renamed from: p0, reason: collision with root package name */
    public final d7.a f337p0;

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f325d0 = new Rect();
        this.f326e0 = new Rect();
        this.f327f0 = new Rect();
        this.f328g0 = new Rect();
        this.f329h0 = new Rect();
        this.f330i0 = new Rect();
        this.f331j0 = new Rect();
        this.f334m0 = new m.b(0, this);
        this.f335n0 = new m.c(this, 0);
        this.f336o0 = new m.c(this, 1);
        h(context);
        this.f337p0 = new d7.a(2);
    }

    public static boolean f(View view, Rect rect, boolean z3) {
        boolean z10;
        m.e eVar = (m.e) view.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int i11 = rect.left;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
            z10 = true;
        } else {
            z10 = false;
        }
        int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int i13 = rect.top;
        if (i12 != i13) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
            z10 = true;
        }
        int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int i15 = rect.right;
        if (i14 != i15) {
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
            z10 = true;
        }
        if (z3) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z10;
    }

    @Override // l5.e
    public final void a(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // l5.e
    public final void b(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // l5.f
    public final void c(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        e(nestedScrollView, i10, i11, i12, i13, i14);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof m.e;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i10;
        super.draw(canvas);
        if (this.T != null && !this.U) {
            if (this.R.getVisibility() == 0) {
                i10 = (int) (this.R.getTranslationY() + this.R.getBottom() + 0.5f);
            } else {
                i10 = 0;
            }
            this.T.setBounds(0, i10, getWidth(), this.T.getIntrinsicHeight() + i10);
            this.T.draw(canvas);
        }
    }

    @Override // l5.e
    public final void e(NestedScrollView nestedScrollView, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(nestedScrollView, i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        j();
        WeakHashMap weakHashMap = w.f6235a;
        getWindowSystemUiVisibility();
        boolean f10 = f(this.R, rect, false);
        Rect rect2 = this.f328g0;
        rect2.set(rect);
        Method method = q1.f6432a;
        Rect rect3 = this.f325d0;
        if (method != null) {
            try {
                method.invoke(this, rect2, rect3);
            } catch (Exception e) {
                Log.d("ViewUtils", "Could not invoke computeFitSystemWindows", e);
            }
        }
        Rect rect4 = this.f329h0;
        if (!rect4.equals(rect2)) {
            rect4.set(rect2);
            f10 = true;
        }
        Rect rect5 = this.f326e0;
        if (!rect5.equals(rect3)) {
            rect5.set(rect3);
            f10 = true;
        }
        if (f10) {
            requestLayout();
        }
        return true;
    }

    public final void g() {
        removeCallbacks(this.f335n0);
        removeCallbacks(this.f336o0);
        ViewPropertyAnimator viewPropertyAnimator = this.f333l0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.R;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        d7.a aVar = this.f337p0;
        return aVar.f2921c | aVar.f2920b;
    }

    public CharSequence getTitle() {
        j();
        return ((n1) this.S).f6402a.getTitle();
    }

    public final void h(Context context) {
        boolean z3;
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(f321q0);
        boolean z10 = false;
        this.P = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.T = drawable;
        if (drawable == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        setWillNotDraw(z3);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z10 = true;
        }
        this.U = z10;
        this.f332k0 = new OverScroller(context);
    }

    @Override // l5.e
    public final boolean i(View view, View view2, int i10, int i11) {
        if (i11 == 0 && onStartNestedScroll(view, view2, i10)) {
            return true;
        }
        return false;
    }

    public final void j() {
        x wrapper;
        if (this.Q == null) {
            this.Q = (ContentFrameLayout) findViewById(2131296296);
            this.R = (ActionBarContainer) findViewById(2131296297);
            KeyEvent.Callback findViewById = findViewById(2131296295);
            if (findViewById instanceof x) {
                wrapper = (x) findViewById;
            } else if (findViewById instanceof Toolbar) {
                wrapper = ((Toolbar) findViewById).getWrapper();
            } else {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
            }
            this.S = wrapper;
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        h(getContext());
        WeakHashMap weakHashMap = w.f6235a;
        p.a(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        getPaddingRight();
        int paddingTop = getPaddingTop();
        getPaddingBottom();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                m.e eVar = (m.e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z3;
        j();
        measureChildWithMargins(this.R, i10, 0, i11, 0);
        m.e eVar = (m.e) this.R.getLayoutParams();
        int i12 = 0;
        int max = Math.max(0, this.R.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.R.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.R.getMeasuredState());
        WeakHashMap weakHashMap = w.f6235a;
        if ((getWindowSystemUiVisibility() & 256) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            i12 = this.P;
            if (this.W && this.R.getTabContainer() != null) {
                i12 += this.P;
            }
        } else if (this.R.getVisibility() != 8) {
            i12 = this.R.getMeasuredHeight();
        }
        Rect rect = this.f325d0;
        Rect rect2 = this.f327f0;
        rect2.set(rect);
        Rect rect3 = this.f328g0;
        Rect rect4 = this.f330i0;
        rect4.set(rect3);
        if (!this.V && !z3) {
            rect2.top += i12;
            rect2.bottom = rect2.bottom;
        } else {
            rect4.top += i12;
            rect4.bottom = rect4.bottom;
        }
        f(this.Q, rect2, true);
        Rect rect5 = this.f331j0;
        if (!rect5.equals(rect4)) {
            rect5.set(rect4);
            this.Q.a(rect4);
        }
        measureChildWithMargins(this.Q, i10, 0, i11, 0);
        m.e eVar2 = (m.e) this.Q.getLayoutParams();
        int max3 = Math.max(max, this.Q.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.Q.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.Q.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i10, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i11, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z3) {
        if (this.f322a0 && z3) {
            this.f332k0.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, Integer.MAX_VALUE);
            if (this.f332k0.getFinalY() > this.R.getHeight()) {
                g();
                this.f336o0.run();
            } else {
                g();
                this.f335n0.run();
            }
            this.f323b0 = true;
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f324c0 + i11;
        this.f324c0 = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f337p0.f2920b = i10;
        this.f324c0 = getActionBarHideOffset();
        g();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) != 0 && this.R.getVisibility() == 0) {
            return this.f322a0;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (this.f322a0 && !this.f323b0) {
            if (this.f324c0 <= this.R.getHeight()) {
                g();
                postDelayed(this.f335n0, 600L);
            } else {
                g();
                postDelayed(this.f336o0, 600L);
            }
        }
    }

    @Override // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        j();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
    }

    public void setActionBarHideOffset(int i10) {
        g();
        this.R.setTranslationY(-Math.max(0, Math.min(i10, this.R.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        if (getWindowToken() == null) {
        } else {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z3) {
        this.W = z3;
    }

    public void setHideOnContentScrollEnabled(boolean z3) {
        if (z3 != this.f322a0) {
            this.f322a0 = z3;
            if (!z3) {
                g();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i10) {
        j();
        n1 n1Var = (n1) this.S;
        n1Var.f6405d = i10 != 0 ? j.a.a(n1Var.f6402a.getContext(), i10) : null;
        n1Var.c();
    }

    public void setLogo(int i10) {
        Drawable drawable;
        j();
        n1 n1Var = (n1) this.S;
        if (i10 != 0) {
            drawable = j.a.a(n1Var.f6402a.getContext(), i10);
        } else {
            drawable = null;
        }
        n1Var.e = drawable;
        n1Var.c();
    }

    public void setOverlayMode(boolean z3) {
        boolean z10;
        this.V = z3;
        if (z3 && getContext().getApplicationInfo().targetSdkVersion < 19) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.U = z10;
    }

    public void setWindowCallback(Window.Callback callback) {
        j();
        ((n1) this.S).f6411k = callback;
    }

    public void setWindowTitle(CharSequence charSequence) {
        j();
        n1 n1Var = (n1) this.S;
        if (!n1Var.f6407g) {
            n1Var.f6408h = charSequence;
            if ((n1Var.f6403b & 8) != 0) {
                n1Var.f6402a.setTitle(charSequence);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ViewGroup.MarginLayoutParams(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        j();
        n1 n1Var = (n1) this.S;
        n1Var.f6405d = drawable;
        n1Var.c();
    }

    public void setShowingForActionMode(boolean z3) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // l5.e
    public final void d(int i10, int i11, int[] iArr, int i12) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }
}
