package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import e0.g;
import l.h;
import l.i;
import l.j;
import m.d0;
import m.e0;
import m.f;
import m.k;
import m.l;
import m.q1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ActionMenuView extends e0 implements h {

    /* renamed from: h0, reason: collision with root package name */
    public i f338h0;

    /* renamed from: i0, reason: collision with root package name */
    public Context f339i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f340j0;

    /* renamed from: k0, reason: collision with root package name */
    public m.i f341k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f342l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f343m0;

    /* renamed from: n0, reason: collision with root package name */
    public final int f344n0;

    /* renamed from: o0, reason: collision with root package name */
    public final int f345o0;

    /* renamed from: p0, reason: collision with root package name */
    public l f346p0;

    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setBaselineAligned(false);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f344n0 = (int) (56.0f * f10);
        this.f345o0 = (int) (f10 * 4.0f);
        this.f339i0 = context;
        this.f340j0 = 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [m.k, m.d0] */
    public static k h() {
        ?? d0Var = new d0(-2);
        d0Var.f6374c = false;
        d0Var.f6324b = 16;
        return d0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [m.k, m.d0] */
    public static k i(ViewGroup.LayoutParams layoutParams) {
        k kVar;
        if (layoutParams != null) {
            if (layoutParams instanceof k) {
                k kVar2 = (k) layoutParams;
                ?? d0Var = new d0(kVar2);
                d0Var.f6374c = kVar2.f6374c;
                kVar = d0Var;
            } else {
                kVar = new d0(layoutParams);
            }
            if (kVar.f6324b <= 0) {
                kVar.f6324b = 16;
            }
            return kVar;
        }
        return h();
    }

    @Override // l.h
    public final boolean a(j jVar) {
        return this.f338h0.p(jVar, null, 0);
    }

    @Override // m.e0, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof k;
    }

    @Override // m.e0
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ d0 generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    @Override // m.e0
    /* renamed from: e */
    public final d0 generateLayoutParams(AttributeSet attributeSet) {
        return new d0(getContext(), attributeSet);
    }

    @Override // m.e0
    /* renamed from: f */
    public final /* bridge */ /* synthetic */ d0 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    @Override // m.e0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // m.e0, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public Menu getMenu() {
        if (this.f338h0 == null) {
            Context context = getContext();
            i iVar = new i(context);
            this.f338h0 = iVar;
            iVar.e = new h3.c(16, this);
            m.i iVar2 = new m.i(context);
            this.f341k0 = iVar2;
            iVar2.Z = true;
            iVar2.f6362a0 = true;
            iVar2.T = new g(18);
            this.f338h0.b(iVar2, this.f339i0);
            m.i iVar3 = this.f341k0;
            iVar3.V = this;
            this.f338h0 = iVar3.R;
        }
        return this.f338h0;
    }

    public Drawable getOverflowIcon() {
        getMenu();
        m.i iVar = this.f341k0;
        m.h hVar = iVar.W;
        if (hVar != null) {
            return hVar.getDrawable();
        }
        if (iVar.Y) {
            return iVar.X;
        }
        return null;
    }

    public int getPopupTheme() {
        return this.f340j0;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public final boolean j(int i10) {
        boolean z3 = false;
        if (i10 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i10 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i10);
        if (i10 < getChildCount() && (childAt instanceof m.j)) {
            z3 = ((m.j) childAt).a();
        }
        if (i10 > 0 && (childAt2 instanceof m.j)) {
            return ((m.j) childAt2).c() | z3;
        }
        return z3;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m.i iVar = this.f341k0;
        if (iVar != null) {
            iVar.c();
            f fVar = this.f341k0.f6368g0;
            if (fVar != null && fVar.b()) {
                this.f341k0.d();
                this.f341k0.j();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m.i iVar = this.f341k0;
        if (iVar != null) {
            iVar.d();
            f fVar = iVar.f6369h0;
            if (fVar != null && fVar.b()) {
                fVar.f5973i.dismiss();
            }
        }
    }

    @Override // m.e0, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z3, int i10, int i11, int i12, int i13) {
        int i14;
        int width;
        int i15;
        if (!this.f342l0) {
            super.onLayout(z3, i10, i11, i12, i13);
            return;
        }
        int childCount = getChildCount();
        int i16 = (i13 - i11) / 2;
        int dividerWidth = getDividerWidth();
        int i17 = i12 - i10;
        int paddingRight = (i17 - getPaddingRight()) - getPaddingLeft();
        boolean a10 = q1.a(this);
        int i18 = 0;
        int i19 = 0;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            if (childAt.getVisibility() != 8) {
                k kVar = (k) childAt.getLayoutParams();
                if (kVar.f6374c) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (j(i20)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (a10) {
                        i15 = getPaddingLeft() + ((ViewGroup.MarginLayoutParams) kVar).leftMargin;
                        width = i15 + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) kVar).rightMargin;
                        i15 = width - measuredWidth;
                    }
                    int i21 = i16 - (measuredHeight / 2);
                    childAt.layout(i15, i21, width, measuredHeight + i21);
                    paddingRight -= measuredWidth;
                    i18 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) kVar).leftMargin) + ((ViewGroup.MarginLayoutParams) kVar).rightMargin;
                    j(i20);
                    i19++;
                }
            }
        }
        if (childCount == 1 && i18 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i22 = (i17 / 2) - (measuredWidth2 / 2);
            int i23 = i16 - (measuredHeight2 / 2);
            childAt2.layout(i22, i23, measuredWidth2 + i22, measuredHeight2 + i23);
            return;
        }
        int i24 = i19 - (i18 ^ 1);
        if (i24 > 0) {
            i14 = paddingRight / i24;
        } else {
            i14 = 0;
        }
        int max = Math.max(0, i14);
        if (a10) {
            int width2 = getWidth() - getPaddingRight();
            for (int i25 = 0; i25 < childCount; i25++) {
                View childAt3 = getChildAt(i25);
                k kVar2 = (k) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !kVar2.f6374c) {
                    int i26 = width2 - ((ViewGroup.MarginLayoutParams) kVar2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i27 = i16 - (measuredHeight3 / 2);
                    childAt3.layout(i26 - measuredWidth3, i27, i26, measuredHeight3 + i27);
                    width2 = i26 - ((measuredWidth3 + ((ViewGroup.MarginLayoutParams) kVar2).leftMargin) + max);
                }
            }
            return;
        }
        int paddingLeft = getPaddingLeft();
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt4 = getChildAt(i28);
            k kVar3 = (k) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !kVar3.f6374c) {
                int i29 = paddingLeft + ((ViewGroup.MarginLayoutParams) kVar3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i30 = i16 - (measuredHeight4 / 2);
                childAt4.layout(i29, i30, i29 + measuredWidth4, measuredHeight4 + i30);
                paddingLeft = measuredWidth4 + ((ViewGroup.MarginLayoutParams) kVar3).rightMargin + max + i29;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v41 */
    @Override // m.e0, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z3;
        int i12;
        boolean z10;
        int i13;
        boolean z11;
        int i14;
        int i15;
        ?? r11;
        boolean z12;
        int i16;
        int i17;
        ActionMenuItemView actionMenuItemView;
        boolean z13;
        int i18;
        boolean z14;
        i iVar;
        boolean z15 = this.f342l0;
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f342l0 = z3;
        if (z15 != z3) {
            this.f343m0 = 0;
        }
        int size = View.MeasureSpec.getSize(i10);
        if (this.f342l0 && (iVar = this.f338h0) != null && size != this.f343m0) {
            this.f343m0 = size;
            iVar.o(true);
        }
        int childCount = getChildCount();
        if (this.f342l0 && childCount > 0) {
            int mode = View.MeasureSpec.getMode(i11);
            int size2 = View.MeasureSpec.getSize(i10);
            int size3 = View.MeasureSpec.getSize(i11);
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i11, paddingBottom, -2);
            int i19 = size2 - paddingRight;
            int i20 = this.f344n0;
            int i21 = i19 / i20;
            int i22 = i19 % i20;
            if (i21 == 0) {
                setMeasuredDimension(i19, 0);
                return;
            }
            int i23 = (i22 / i21) + i20;
            int childCount2 = getChildCount();
            int i24 = 0;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            boolean z16 = false;
            int i28 = 0;
            long j7 = 0;
            while (true) {
                i12 = this.f345o0;
                if (i27 >= childCount2) {
                    break;
                }
                View childAt = getChildAt(i27);
                int i29 = size3;
                int i30 = paddingBottom;
                if (childAt.getVisibility() == 8) {
                    i17 = i23;
                } else {
                    boolean z17 = childAt instanceof ActionMenuItemView;
                    i25++;
                    if (z17) {
                        childAt.setPadding(i12, 0, i12, 0);
                    }
                    k kVar = (k) childAt.getLayoutParams();
                    kVar.f6378h = false;
                    kVar.e = 0;
                    kVar.f6375d = 0;
                    kVar.f6376f = false;
                    ((ViewGroup.MarginLayoutParams) kVar).leftMargin = 0;
                    ((ViewGroup.MarginLayoutParams) kVar).rightMargin = 0;
                    if (z17 && !TextUtils.isEmpty(((ActionMenuItemView) childAt).getText())) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    kVar.f6377g = z12;
                    if (kVar.f6374c) {
                        i16 = 1;
                    } else {
                        i16 = i21;
                    }
                    k kVar2 = (k) childAt.getLayoutParams();
                    int i31 = i21;
                    i17 = i23;
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - i30, View.MeasureSpec.getMode(childMeasureSpec));
                    if (z17) {
                        actionMenuItemView = (ActionMenuItemView) childAt;
                    } else {
                        actionMenuItemView = null;
                    }
                    if (actionMenuItemView != null && !TextUtils.isEmpty(actionMenuItemView.getText())) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z18 = z13;
                    if (i16 > 0 && (!z13 || i16 >= 2)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i17 * i16, Integer.MIN_VALUE), makeMeasureSpec);
                        int measuredWidth = childAt.getMeasuredWidth();
                        i18 = measuredWidth / i17;
                        if (measuredWidth % i17 != 0) {
                            i18++;
                        }
                        if (z18 && i18 < 2) {
                            i18 = 2;
                        }
                    } else {
                        i18 = 0;
                    }
                    if (!kVar2.f6374c && z18) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    kVar2.f6376f = z14;
                    kVar2.f6375d = i18;
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i18 * i17, 1073741824), makeMeasureSpec);
                    i26 = Math.max(i26, i18);
                    if (kVar.f6376f) {
                        i28++;
                    }
                    if (kVar.f6374c) {
                        z16 = true;
                    }
                    i21 = i31 - i18;
                    i24 = Math.max(i24, childAt.getMeasuredHeight());
                    if (i18 == 1) {
                        j7 |= 1 << i27;
                    }
                }
                i27++;
                size3 = i29;
                paddingBottom = i30;
                i23 = i17;
            }
            int i32 = size3;
            int i33 = i21;
            int i34 = i23;
            if (z16 && i25 == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i35 = i33;
            boolean z19 = false;
            while (i28 > 0 && i35 > 0) {
                int i36 = Integer.MAX_VALUE;
                long j9 = 0;
                int i37 = 0;
                int i38 = 0;
                while (i38 < childCount2) {
                    int i39 = i24;
                    k kVar3 = (k) getChildAt(i38).getLayoutParams();
                    boolean z20 = z10;
                    if (kVar3.f6376f) {
                        int i40 = kVar3.f6375d;
                        if (i40 < i36) {
                            j9 = 1 << i38;
                            i36 = i40;
                            i37 = 1;
                        } else if (i40 == i36) {
                            j9 |= 1 << i38;
                            i37++;
                        }
                    }
                    i38++;
                    z10 = z20;
                    i24 = i39;
                }
                i13 = i24;
                boolean z21 = z10;
                j7 |= j9;
                if (i37 > i35) {
                    break;
                }
                int i41 = i36 + 1;
                int i42 = 0;
                while (i42 < childCount2) {
                    View childAt2 = getChildAt(i42);
                    k kVar4 = (k) childAt2.getLayoutParams();
                    boolean z22 = z16;
                    long j10 = 1 << i42;
                    if ((j9 & j10) == 0) {
                        if (kVar4.f6375d == i41) {
                            j7 |= j10;
                        }
                    } else {
                        if (z21 && kVar4.f6377g) {
                            r11 = 1;
                            r11 = 1;
                            if (i35 == 1) {
                                childAt2.setPadding(i12 + i34, 0, i12, 0);
                            }
                        } else {
                            r11 = 1;
                        }
                        kVar4.f6375d += r11;
                        kVar4.f6378h = r11;
                        i35--;
                    }
                    i42++;
                    z16 = z22;
                }
                z10 = z21;
                i24 = i13;
                z19 = true;
            }
            i13 = i24;
            if (!z16 && i25 == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (i35 > 0 && j7 != 0 && (i35 < i25 - 1 || z11 || i26 > 1)) {
                float bitCount = Long.bitCount(j7);
                if (!z11) {
                    if ((j7 & 1) != 0 && !((k) getChildAt(0).getLayoutParams()).f6377g) {
                        bitCount -= 0.5f;
                    }
                    int i43 = childCount2 - 1;
                    if ((j7 & (1 << i43)) != 0 && !((k) getChildAt(i43).getLayoutParams()).f6377g) {
                        bitCount -= 0.5f;
                    }
                }
                if (bitCount > 0.0f) {
                    i15 = (int) ((i35 * i34) / bitCount);
                } else {
                    i15 = 0;
                }
                boolean z23 = z19;
                for (int i44 = 0; i44 < childCount2; i44++) {
                    if ((j7 & (1 << i44)) != 0) {
                        View childAt3 = getChildAt(i44);
                        k kVar5 = (k) childAt3.getLayoutParams();
                        if (childAt3 instanceof ActionMenuItemView) {
                            kVar5.e = i15;
                            kVar5.f6378h = true;
                            if (i44 == 0 && !kVar5.f6377g) {
                                ((ViewGroup.MarginLayoutParams) kVar5).leftMargin = (-i15) / 2;
                            }
                            z23 = true;
                        } else if (kVar5.f6374c) {
                            kVar5.e = i15;
                            kVar5.f6378h = true;
                            ((ViewGroup.MarginLayoutParams) kVar5).rightMargin = (-i15) / 2;
                            z23 = true;
                        } else {
                            if (i44 != 0) {
                                ((ViewGroup.MarginLayoutParams) kVar5).leftMargin = i15 / 2;
                            }
                            if (i44 != childCount2 - 1) {
                                ((ViewGroup.MarginLayoutParams) kVar5).rightMargin = i15 / 2;
                            }
                        }
                    }
                }
                z19 = z23;
            }
            if (z19) {
                for (int i45 = 0; i45 < childCount2; i45++) {
                    View childAt4 = getChildAt(i45);
                    k kVar6 = (k) childAt4.getLayoutParams();
                    if (kVar6.f6378h) {
                        childAt4.measure(View.MeasureSpec.makeMeasureSpec((kVar6.f6375d * i34) + kVar6.e, 1073741824), childMeasureSpec);
                    }
                }
            }
            if (mode != 1073741824) {
                i14 = i13;
            } else {
                i14 = i32;
            }
            setMeasuredDimension(i19, i14);
            return;
        }
        for (int i46 = 0; i46 < childCount; i46++) {
            k kVar7 = (k) getChildAt(i46).getLayoutParams();
            ((ViewGroup.MarginLayoutParams) kVar7).rightMargin = 0;
            ((ViewGroup.MarginLayoutParams) kVar7).leftMargin = 0;
        }
        super.onMeasure(i10, i11);
    }

    public void setExpandedActionViewsExclusive(boolean z3) {
        this.f341k0.f6366e0 = z3;
    }

    public void setOnMenuItemClickListener(l lVar) {
        this.f346p0 = lVar;
    }

    public void setOverflowIcon(Drawable drawable) {
        getMenu();
        m.i iVar = this.f341k0;
        m.h hVar = iVar.W;
        if (hVar != null) {
            hVar.setImageDrawable(drawable);
        } else {
            iVar.Y = true;
            iVar.X = drawable;
        }
    }

    public void setPopupTheme(int i10) {
        if (this.f340j0 != i10) {
            this.f340j0 = i10;
            if (i10 == 0) {
                this.f339i0 = getContext();
            } else {
                this.f339i0 = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setPresenter(m.i iVar) {
        this.f341k0 = iVar;
        iVar.V = this;
        this.f338h0 = iVar.R;
    }

    @Override // m.e0, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d0(getContext(), attributeSet);
    }

    public void setOverflowReserved(boolean z3) {
    }
}
