package androidx.appcompat.widget;

import a8.u0;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.x;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.d;
import l.i;
import l.j;
import l5.w;
import m.f;
import m.i1;
import m.j1;
import m.k1;
import m.l1;
import m.m1;
import m.n1;
import m.p;
import m.p0;
import m.q;
import m.q1;
import m.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class Toolbar extends ViewGroup {
    public j1 A0;
    public boolean B0;
    public final x C0;
    public ActionMenuView P;
    public u Q;
    public u R;
    public p S;
    public q T;
    public final Drawable U;
    public final CharSequence V;
    public p W;

    /* renamed from: a0, reason: collision with root package name */
    public View f365a0;

    /* renamed from: b0, reason: collision with root package name */
    public Context f366b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f367c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f368d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f369e0;

    /* renamed from: f0, reason: collision with root package name */
    public final int f370f0;

    /* renamed from: g0, reason: collision with root package name */
    public final int f371g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f372h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f373i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f374j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f375k0;

    /* renamed from: l0, reason: collision with root package name */
    public p0 f376l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f377m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f378n0;

    /* renamed from: o0, reason: collision with root package name */
    public final int f379o0;

    /* renamed from: p0, reason: collision with root package name */
    public CharSequence f380p0;

    /* renamed from: q0, reason: collision with root package name */
    public CharSequence f381q0;

    /* renamed from: r0, reason: collision with root package name */
    public ColorStateList f382r0;

    /* renamed from: s0, reason: collision with root package name */
    public ColorStateList f383s0;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f384t0;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f385u0;
    public final ArrayList v0;

    /* renamed from: w0, reason: collision with root package name */
    public final ArrayList f386w0;

    /* renamed from: x0, reason: collision with root package name */
    public final int[] f387x0;

    /* renamed from: y0, reason: collision with root package name */
    public final h3.c f388y0;

    /* renamed from: z0, reason: collision with root package name */
    public n1 f389z0;

    public Toolbar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130903442);
        this.f379o0 = 8388627;
        this.v0 = new ArrayList();
        this.f386w0 = new ArrayList();
        this.f387x0 = new int[2];
        this.f388y0 = new h3.c(18, this);
        this.C0 = new x(7, this);
        u0 D = u0.D(getContext(), attributeSet, i.a.f4548s, 2130903442);
        TypedArray typedArray = (TypedArray) D.Q;
        this.f368d0 = typedArray.getResourceId(28, 0);
        this.f369e0 = typedArray.getResourceId(19, 0);
        this.f379o0 = typedArray.getInteger(0, 8388627);
        this.f370f0 = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f375k0 = dimensionPixelOffset;
        this.f374j0 = dimensionPixelOffset;
        this.f373i0 = dimensionPixelOffset;
        this.f372h0 = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f372h0 = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f373i0 = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f374j0 = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f375k0 = dimensionPixelOffset5;
        }
        this.f371g0 = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        p0 p0Var = this.f376l0;
        p0Var.f6431h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            p0Var.e = dimensionPixelSize;
            p0Var.f6425a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            p0Var.f6429f = dimensionPixelSize2;
            p0Var.f6426b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            p0Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f377m0 = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f378n0 = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.U = D.q(4);
        this.V = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f366b0 = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable q8 = D.q(16);
        if (q8 != null) {
            setNavigationIcon(q8);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable q10 = D.q(11);
        if (q10 != null) {
            setLogo(q10);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(D.o(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(D.o(20));
        }
        if (typedArray.hasValue(14)) {
            getMenuInflater().inflate(typedArray.getResourceId(14, 0), getMenu());
        }
        D.I();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [m.k1, android.view.ViewGroup$MarginLayoutParams] */
    public static k1 g() {
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.f6380b = 0;
        marginLayoutParams.f6379a = 8388627;
        return marginLayoutParams;
    }

    private MenuInflater getMenuInflater() {
        return new d(getContext());
    }

    public static k1 h(ViewGroup.LayoutParams layoutParams) {
        boolean z3 = layoutParams instanceof k1;
        if (z3) {
            k1 k1Var = (k1) layoutParams;
            k1 k1Var2 = new k1(k1Var);
            k1Var2.f6380b = 0;
            k1Var2.f6380b = k1Var.f6380b;
            return k1Var2;
        }
        if (z3) {
            k1 k1Var3 = new k1((k1) layoutParams);
            k1Var3.f6380b = 0;
            return k1Var3;
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            k1 k1Var4 = new k1(marginLayoutParams);
            k1Var4.f6380b = 0;
            ((ViewGroup.MarginLayoutParams) k1Var4).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) k1Var4).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) k1Var4).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) k1Var4).bottomMargin = marginLayoutParams.bottomMargin;
            return k1Var4;
        }
        k1 k1Var5 = new k1(layoutParams);
        k1Var5.f6380b = 0;
        return k1Var5;
    }

    public static int j(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginEnd() + marginLayoutParams.getMarginStart();
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i10, ArrayList arrayList) {
        boolean z3;
        WeakHashMap weakHashMap = w.f6235a;
        if (getLayoutDirection() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i10, getLayoutDirection());
        arrayList.clear();
        if (z3) {
            for (int i11 = childCount - 1; i11 >= 0; i11--) {
                View childAt = getChildAt(i11);
                k1 k1Var = (k1) childAt.getLayoutParams();
                if (k1Var.f6380b == 0 && q(childAt)) {
                    int i12 = k1Var.f6379a;
                    WeakHashMap weakHashMap2 = w.f6235a;
                    int layoutDirection = getLayoutDirection();
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i12, layoutDirection) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = layoutDirection == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt2 = getChildAt(i13);
            k1 k1Var2 = (k1) childAt2.getLayoutParams();
            if (k1Var2.f6380b == 0 && q(childAt2)) {
                int i14 = k1Var2.f6379a;
                WeakHashMap weakHashMap3 = w.f6235a;
                int layoutDirection2 = getLayoutDirection();
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i14, layoutDirection2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = layoutDirection2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z3) {
        k1 k1Var;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            k1Var = g();
        } else if (!checkLayoutParams(layoutParams)) {
            k1Var = h(layoutParams);
        } else {
            k1Var = (k1) layoutParams;
        }
        k1Var.f6380b = 1;
        if (z3 && this.f365a0 != null) {
            view.setLayoutParams(k1Var);
            this.f386w0.add(view);
        } else {
            addView(view, k1Var);
        }
    }

    public final void c() {
        if (this.W == null) {
            p pVar = new p(getContext());
            this.W = pVar;
            pVar.setImageDrawable(this.U);
            this.W.setContentDescription(this.V);
            k1 g5 = g();
            g5.f6379a = (this.f370f0 & 112) | 8388611;
            g5.f6380b = 2;
            this.W.setLayoutParams(g5);
            this.W.setOnClickListener(new i1(this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (super.checkLayoutParams(layoutParams) && (layoutParams instanceof k1)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [m.p0, java.lang.Object] */
    public final void d() {
        if (this.f376l0 == null) {
            ?? obj = new Object();
            obj.f6425a = 0;
            obj.f6426b = 0;
            obj.f6427c = Integer.MIN_VALUE;
            obj.f6428d = Integer.MIN_VALUE;
            obj.e = 0;
            obj.f6429f = 0;
            obj.f6430g = false;
            obj.f6431h = false;
            this.f376l0 = obj;
        }
    }

    public final void e() {
        if (this.P == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext(), null);
            this.P = actionMenuView;
            actionMenuView.setPopupTheme(this.f367c0);
            this.P.setOnMenuItemClickListener(this.f388y0);
            this.P.getClass();
            k1 g5 = g();
            g5.f6379a = (this.f370f0 & 112) | 8388613;
            this.P.setLayoutParams(g5);
            b(this.P, false);
        }
        ActionMenuView actionMenuView2 = this.P;
        if (actionMenuView2.f338h0 == null) {
            i iVar = (i) actionMenuView2.getMenu();
            if (this.A0 == null) {
                this.A0 = new j1(this);
            }
            this.P.setExpandedActionViewsExclusive(true);
            iVar.b(this.A0, this.f366b0);
        }
    }

    public final void f() {
        if (this.S == null) {
            this.S = new p(getContext());
            k1 g5 = g();
            g5.f6379a = (this.f370f0 & 112) | 8388611;
            this.S.setLayoutParams(g5);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return h(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        p pVar = this.W;
        if (pVar != null) {
            return pVar.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        p pVar = this.W;
        if (pVar != null) {
            return pVar.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        p0 p0Var = this.f376l0;
        if (p0Var != null) {
            if (p0Var.f6430g) {
                return p0Var.f6425a;
            }
            return p0Var.f6426b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i10 = this.f378n0;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        p0 p0Var = this.f376l0;
        if (p0Var != null) {
            return p0Var.f6425a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        p0 p0Var = this.f376l0;
        if (p0Var != null) {
            return p0Var.f6426b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        p0 p0Var = this.f376l0;
        if (p0Var != null) {
            if (p0Var.f6430g) {
                return p0Var.f6426b;
            }
            return p0Var.f6425a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i10 = this.f377m0;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        return getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        i iVar;
        ActionMenuView actionMenuView = this.P;
        if (actionMenuView != null && (iVar = actionMenuView.f338h0) != null && iVar.hasVisibleItems()) {
            return Math.max(getContentInsetEnd(), Math.max(this.f378n0, 0));
        }
        return getContentInsetEnd();
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = w.f6235a;
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetEnd();
        }
        return getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = w.f6235a;
        if (getLayoutDirection() == 1) {
            return getCurrentContentInsetStart();
        }
        return getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        if (getNavigationIcon() != null) {
            return Math.max(getContentInsetStart(), Math.max(this.f377m0, 0));
        }
        return getContentInsetStart();
    }

    public Drawable getLogo() {
        q qVar = this.T;
        if (qVar != null) {
            return qVar.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        q qVar = this.T;
        if (qVar != null) {
            return qVar.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.P.getMenu();
    }

    public CharSequence getNavigationContentDescription() {
        p pVar = this.S;
        if (pVar != null) {
            return pVar.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        p pVar = this.S;
        if (pVar != null) {
            return pVar.getDrawable();
        }
        return null;
    }

    public m.i getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.P.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f366b0;
    }

    public int getPopupTheme() {
        return this.f367c0;
    }

    public CharSequence getSubtitle() {
        return this.f381q0;
    }

    public final TextView getSubtitleTextView() {
        return this.R;
    }

    public CharSequence getTitle() {
        return this.f380p0;
    }

    public int getTitleMarginBottom() {
        return this.f375k0;
    }

    public int getTitleMarginEnd() {
        return this.f373i0;
    }

    public int getTitleMarginStart() {
        return this.f372h0;
    }

    public int getTitleMarginTop() {
        return this.f374j0;
    }

    public final TextView getTitleTextView() {
        return this.Q;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [m.n1, java.lang.Object] */
    public m.x getWrapper() {
        boolean z3;
        Drawable drawable;
        if (this.f389z0 == null) {
            ?? obj = new Object();
            obj.f6412l = 0;
            obj.f6402a = this;
            obj.f6408h = getTitle();
            obj.f6409i = getSubtitle();
            if (obj.f6408h != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            obj.f6407g = z3;
            obj.f6406f = getNavigationIcon();
            String str = null;
            u0 D = u0.D(getContext(), null, i.a.f4531a, 2130903045);
            TypedArray typedArray = (TypedArray) D.Q;
            obj.f6413m = D.q(15);
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                obj.f6407g = true;
                obj.f6408h = text;
                if ((obj.f6403b & 8) != 0) {
                    setTitle(text);
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                obj.f6409i = text2;
                if ((obj.f6403b & 8) != 0) {
                    setSubtitle(text2);
                }
            }
            Drawable q8 = D.q(20);
            if (q8 != null) {
                obj.e = q8;
                obj.c();
            }
            Drawable q10 = D.q(17);
            if (q10 != null) {
                obj.f6405d = q10;
                obj.c();
            }
            if (obj.f6406f == null && (drawable = obj.f6413m) != null) {
                obj.f6406f = drawable;
                if ((obj.f6403b & 4) != 0) {
                    setNavigationIcon(drawable);
                } else {
                    setNavigationIcon((Drawable) null);
                }
            }
            obj.a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View inflate = LayoutInflater.from(getContext()).inflate(resourceId, (ViewGroup) this, false);
                View view = obj.f6404c;
                if (view != null && (obj.f6403b & 16) != 0) {
                    removeView(view);
                }
                obj.f6404c = inflate;
                if (inflate != null && (obj.f6403b & 16) != 0) {
                    addView(inflate);
                }
                obj.a(obj.f6403b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                layoutParams.height = layoutDimension;
                setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int max = Math.max(dimensionPixelOffset, 0);
                int max2 = Math.max(dimensionPixelOffset2, 0);
                d();
                this.f376l0.a(max, max2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = getContext();
                this.f368d0 = resourceId2;
                u uVar = this.Q;
                if (uVar != null) {
                    uVar.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = getContext();
                this.f369e0 = resourceId3;
                u uVar2 = this.R;
                if (uVar2 != null) {
                    uVar2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                setPopupTheme(resourceId4);
            }
            D.I();
            if (2131623937 != obj.f6412l) {
                obj.f6412l = 2131623937;
                if (TextUtils.isEmpty(getNavigationContentDescription())) {
                    int i10 = obj.f6412l;
                    if (i10 != 0) {
                        str = getContext().getString(i10);
                    }
                    obj.f6410j = str;
                    obj.b();
                }
            }
            obj.f6410j = getNavigationContentDescription();
            setNavigationOnClickListener(new i1((n1) obj));
            this.f389z0 = obj;
        }
        return this.f389z0;
    }

    public final int i(View view, int i10) {
        int i11;
        k1 k1Var = (k1) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        if (i10 > 0) {
            i11 = (measuredHeight - i10) / 2;
        } else {
            i11 = 0;
        }
        int i12 = k1Var.f6379a & 112;
        if (i12 != 16 && i12 != 48 && i12 != 80) {
            i12 = this.f379o0 & 112;
        }
        if (i12 != 48) {
            if (i12 != 80) {
                int paddingTop = getPaddingTop();
                int paddingBottom = getPaddingBottom();
                int height = getHeight();
                int i13 = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
                int i14 = ((ViewGroup.MarginLayoutParams) k1Var).topMargin;
                if (i13 < i14) {
                    i13 = i14;
                } else {
                    int i15 = (((height - paddingBottom) - measuredHeight) - i13) - paddingTop;
                    int i16 = ((ViewGroup.MarginLayoutParams) k1Var).bottomMargin;
                    if (i15 < i16) {
                        i13 = Math.max(0, i13 - (i16 - i15));
                    }
                }
                return paddingTop + i13;
            }
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) k1Var).bottomMargin) - i11;
        }
        return getPaddingTop() - i11;
    }

    public final boolean l(View view) {
        if (view.getParent() != this && !this.f386w0.contains(view)) {
            return false;
        }
        return true;
    }

    public final int m(View view, int i10, int i11, int[] iArr) {
        k1 k1Var = (k1) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) k1Var).leftMargin - iArr[0];
        int max = Math.max(0, i12) + i10;
        iArr[0] = Math.max(0, -i12);
        int i13 = i(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max, i13, max + measuredWidth, view.getMeasuredHeight() + i13);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) k1Var).rightMargin + max;
    }

    public final int n(View view, int i10, int i11, int[] iArr) {
        k1 k1Var = (k1) view.getLayoutParams();
        int i12 = ((ViewGroup.MarginLayoutParams) k1Var).rightMargin - iArr[1];
        int max = i10 - Math.max(0, i12);
        iArr[1] = Math.max(0, -i12);
        int i13 = i(view, i11);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(max - measuredWidth, i13, max, view.getMeasuredHeight() + i13);
        return max - (measuredWidth + ((ViewGroup.MarginLayoutParams) k1Var).leftMargin);
    }

    public final int o(int i10, int i11, int i12, int i13, View view, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = marginLayoutParams.leftMargin - iArr[0];
        int i15 = marginLayoutParams.rightMargin - iArr[1];
        int max = Math.max(0, i15) + Math.max(0, i14);
        iArr[0] = Math.max(0, -i14);
        iArr[1] = Math.max(0, -i15);
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + max + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, marginLayoutParams.height));
        return view.getMeasuredWidth() + max;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.C0);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f385u0 = false;
        }
        if (!this.f385u0) {
            boolean onHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !onHoverEvent) {
                this.f385u0 = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f385u0 = false;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x028f A[LOOP:0: B:39:0x028d->B:40:0x028f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x02a7 A[LOOP:1: B:43:0x02a5->B:44:0x02a7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x02c7 A[LOOP:2: B:47:0x02c5->B:48:0x02c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x031a A[LOOP:3: B:56:0x0318->B:57:0x031a, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0218  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean a10 = q1.a(this);
        int i19 = !a10 ? 1 : 0;
        int i20 = 0;
        if (q(this.S)) {
            p(this.S, i10, 0, i11, this.f371g0);
            i12 = j(this.S) + this.S.getMeasuredWidth();
            i13 = Math.max(0, k(this.S) + this.S.getMeasuredHeight());
            i14 = View.combineMeasuredStates(0, this.S.getMeasuredState());
        } else {
            i12 = 0;
            i13 = 0;
            i14 = 0;
        }
        if (q(this.W)) {
            p(this.W, i10, 0, i11, this.f371g0);
            i12 = j(this.W) + this.W.getMeasuredWidth();
            i13 = Math.max(i13, k(this.W) + this.W.getMeasuredHeight());
            i14 = View.combineMeasuredStates(i14, this.W.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int max = Math.max(currentContentInsetStart, i12);
        int max2 = Math.max(0, currentContentInsetStart - i12);
        int[] iArr = this.f387x0;
        iArr[a10 ? 1 : 0] = max2;
        if (q(this.P)) {
            p(this.P, i10, max, i11, this.f371g0);
            i15 = j(this.P) + this.P.getMeasuredWidth();
            i13 = Math.max(i13, k(this.P) + this.P.getMeasuredHeight());
            i14 = View.combineMeasuredStates(i14, this.P.getMeasuredState());
        } else {
            i15 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int max3 = Math.max(currentContentInsetEnd, i15) + max;
        iArr[i19] = Math.max(0, currentContentInsetEnd - i15);
        if (q(this.f365a0)) {
            max3 = o(i10, max3, i11, 0, this.f365a0, iArr) + max3;
            i13 = Math.max(i13, k(this.f365a0) + this.f365a0.getMeasuredHeight());
            i14 = View.combineMeasuredStates(i14, this.f365a0.getMeasuredState());
        }
        int i21 = max3;
        if (q(this.T)) {
            i21 += o(i10, i21, i11, 0, this.T, iArr);
            i13 = Math.max(i13, k(this.T) + this.T.getMeasuredHeight());
            i14 = View.combineMeasuredStates(i14, this.T.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i22 = 0; i22 < childCount; i22++) {
            View childAt = getChildAt(i22);
            if (((k1) childAt.getLayoutParams()).f6380b == 0 && q(childAt)) {
                i21 += o(i10, i21, i11, 0, childAt, iArr);
                i13 = Math.max(i13, k(childAt) + childAt.getMeasuredHeight());
                i14 = View.combineMeasuredStates(i14, childAt.getMeasuredState());
            } else {
                i21 = i21;
            }
        }
        int i23 = i21;
        int i24 = this.f374j0 + this.f375k0;
        int i25 = this.f372h0 + this.f373i0;
        if (q(this.Q)) {
            o(i10, i23 + i25, i11, i24, this.Q, iArr);
            int j7 = j(this.Q) + this.Q.getMeasuredWidth();
            i16 = k(this.Q) + this.Q.getMeasuredHeight();
            i17 = View.combineMeasuredStates(i14, this.Q.getMeasuredState());
            i18 = j7;
        } else {
            i16 = 0;
            i17 = i14;
            i18 = 0;
        }
        if (q(this.R)) {
            i18 = Math.max(i18, o(i10, i23 + i25, i11, i24 + i16, this.R, iArr));
            i16 += k(this.R) + this.R.getMeasuredHeight();
            i17 = View.combineMeasuredStates(i17, this.R.getMeasuredState());
        }
        int max4 = Math.max(i13, i16);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i23 + i18;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + max4;
        int resolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, (-16777216) & i17);
        int resolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, i17 << 16);
        if (this.B0) {
            int childCount2 = getChildCount();
            for (int i26 = 0; i26 < childCount2; i26++) {
                View childAt2 = getChildAt(i26);
                if (!q(childAt2) || childAt2.getMeasuredWidth() <= 0 || childAt2.getMeasuredHeight() <= 0) {
                }
            }
            setMeasuredDimension(resolveSizeAndState, i20);
        }
        i20 = resolveSizeAndState2;
        setMeasuredDimension(resolveSizeAndState, i20);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        i iVar;
        MenuItem findItem;
        if (!(parcelable instanceof m1)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        m1 m1Var = (m1) parcelable;
        super.onRestoreInstanceState(m1Var.P);
        ActionMenuView actionMenuView = this.P;
        if (actionMenuView != null) {
            iVar = actionMenuView.f338h0;
        } else {
            iVar = null;
        }
        int i10 = m1Var.R;
        if (i10 != 0 && this.A0 != null && iVar != null && (findItem = iVar.findItem(i10)) != null) {
            findItem.expandActionView();
        }
        if (m1Var.S) {
            x xVar = this.C0;
            removeCallbacks(xVar);
            post(xVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        d();
        p0 p0Var = this.f376l0;
        boolean z3 = true;
        if (i10 != 1) {
            z3 = false;
        }
        if (z3 == p0Var.f6430g) {
            return;
        }
        p0Var.f6430g = z3;
        if (p0Var.f6431h) {
            if (z3) {
                int i11 = p0Var.f6428d;
                if (i11 == Integer.MIN_VALUE) {
                    i11 = p0Var.e;
                }
                p0Var.f6425a = i11;
                int i12 = p0Var.f6427c;
                if (i12 == Integer.MIN_VALUE) {
                    i12 = p0Var.f6429f;
                }
                p0Var.f6426b = i12;
                return;
            }
            int i13 = p0Var.f6427c;
            if (i13 == Integer.MIN_VALUE) {
                i13 = p0Var.e;
            }
            p0Var.f6425a = i13;
            int i14 = p0Var.f6428d;
            if (i14 == Integer.MIN_VALUE) {
                i14 = p0Var.f6429f;
            }
            p0Var.f6426b = i14;
            return;
        }
        p0Var.f6425a = p0Var.e;
        p0Var.f6426b = p0Var.f6429f;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [t5.b, android.os.Parcelable, m.m1] */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z3;
        m.i iVar;
        f fVar;
        j jVar;
        ?? bVar = new t5.b(super.onSaveInstanceState());
        j1 j1Var = this.A0;
        if (j1Var != null && (jVar = j1Var.Q) != null) {
            bVar.R = jVar.f5941a;
        }
        ActionMenuView actionMenuView = this.P;
        if (actionMenuView != null && (iVar = actionMenuView.f341k0) != null && (fVar = iVar.f6368g0) != null && fVar.b()) {
            z3 = true;
        } else {
            z3 = false;
        }
        bVar.S = z3;
        return bVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f384t0 = false;
        }
        if (!this.f384t0) {
            boolean onTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !onTouchEvent) {
                this.f384t0 = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f384t0 = false;
        return true;
    }

    public final void p(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i12, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i13 >= 0) {
            if (mode != 0) {
                i13 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i13);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i13, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean q(View view) {
        if (view != null && view.getParent() == this && view.getVisibility() != 8) {
            return true;
        }
        return false;
    }

    public void setCollapseContentDescription(int i10) {
        setCollapseContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setCollapseIcon(int i10) {
        setCollapseIcon(j.a.a(getContext(), i10));
    }

    public void setCollapsible(boolean z3) {
        this.B0 = z3;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f378n0) {
            this.f378n0 = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i10) {
        if (i10 < 0) {
            i10 = Integer.MIN_VALUE;
        }
        if (i10 != this.f377m0) {
            this.f377m0 = i10;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i10) {
        setLogo(j.a.a(getContext(), i10));
    }

    public void setLogoDescription(int i10) {
        setLogoDescription(getContext().getText(i10));
    }

    public void setNavigationContentDescription(int i10) {
        setNavigationContentDescription(i10 != 0 ? getContext().getText(i10) : null);
    }

    public void setNavigationIcon(int i10) {
        setNavigationIcon(j.a.a(getContext(), i10));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        f();
        this.S.setOnClickListener(onClickListener);
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.P.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i10) {
        if (this.f367c0 != i10) {
            this.f367c0 = i10;
            if (i10 == 0) {
                this.f366b0 = getContext();
            } else {
                this.f366b0 = new ContextThemeWrapper(getContext(), i10);
            }
        }
    }

    public void setSubtitle(int i10) {
        setSubtitle(getContext().getText(i10));
    }

    public void setSubtitleTextColor(int i10) {
        setSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setTitle(int i10) {
        setTitle(getContext().getText(i10));
    }

    public void setTitleMarginBottom(int i10) {
        this.f375k0 = i10;
        requestLayout();
    }

    public void setTitleMarginEnd(int i10) {
        this.f373i0 = i10;
        requestLayout();
    }

    public void setTitleMarginStart(int i10) {
        this.f372h0 = i10;
        requestLayout();
    }

    public void setTitleMarginTop(int i10) {
        this.f374j0 = i10;
        requestLayout();
    }

    public void setTitleTextColor(int i10) {
        setTitleTextColor(ColorStateList.valueOf(i10));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [m.k1, android.view.ViewGroup$LayoutParams, android.view.ViewGroup$MarginLayoutParams] */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        ?? marginLayoutParams = new ViewGroup.MarginLayoutParams(context, attributeSet);
        marginLayoutParams.f6379a = 0;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.a.f4532b);
        marginLayoutParams.f6379a = obtainStyledAttributes.getInt(0, 0);
        obtainStyledAttributes.recycle();
        marginLayoutParams.f6380b = 0;
        return marginLayoutParams;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        p pVar = this.W;
        if (pVar != null) {
            pVar.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.W.setImageDrawable(drawable);
        } else {
            p pVar = this.W;
            if (pVar != null) {
                pVar.setImageDrawable(this.U);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.T == null) {
                this.T = new q(getContext(), 0);
            }
            if (!l(this.T)) {
                b(this.T, true);
            }
        } else {
            q qVar = this.T;
            if (qVar != null && l(qVar)) {
                removeView(this.T);
                this.f386w0.remove(this.T);
            }
        }
        q qVar2 = this.T;
        if (qVar2 != null) {
            qVar2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.T == null) {
            this.T = new q(getContext(), 0);
        }
        q qVar = this.T;
        if (qVar != null) {
            qVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            f();
        }
        p pVar = this.S;
        if (pVar != null) {
            pVar.setContentDescription(charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            f();
            if (!l(this.S)) {
                b(this.S, true);
            }
        } else {
            p pVar = this.S;
            if (pVar != null && l(pVar)) {
                removeView(this.S);
                this.f386w0.remove(this.S);
            }
        }
        p pVar2 = this.S;
        if (pVar2 != null) {
            pVar2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.R == null) {
                Context context = getContext();
                u uVar = new u(context, null);
                this.R = uVar;
                uVar.setSingleLine();
                this.R.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f369e0;
                if (i10 != 0) {
                    this.R.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f383s0;
                if (colorStateList != null) {
                    this.R.setTextColor(colorStateList);
                }
            }
            if (!l(this.R)) {
                b(this.R, true);
            }
        } else {
            u uVar2 = this.R;
            if (uVar2 != null && l(uVar2)) {
                removeView(this.R);
                this.f386w0.remove(this.R);
            }
        }
        u uVar3 = this.R;
        if (uVar3 != null) {
            uVar3.setText(charSequence);
        }
        this.f381q0 = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.f383s0 = colorStateList;
        u uVar = this.R;
        if (uVar != null) {
            uVar.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            if (this.Q == null) {
                Context context = getContext();
                u uVar = new u(context, null);
                this.Q = uVar;
                uVar.setSingleLine();
                this.Q.setEllipsize(TextUtils.TruncateAt.END);
                int i10 = this.f368d0;
                if (i10 != 0) {
                    this.Q.setTextAppearance(context, i10);
                }
                ColorStateList colorStateList = this.f382r0;
                if (colorStateList != null) {
                    this.Q.setTextColor(colorStateList);
                }
            }
            if (!l(this.Q)) {
                b(this.Q, true);
            }
        } else {
            u uVar2 = this.Q;
            if (uVar2 != null && l(uVar2)) {
                removeView(this.Q);
                this.f386w0.remove(this.Q);
            }
        }
        u uVar3 = this.Q;
        if (uVar3 != null) {
            uVar3.setText(charSequence);
        }
        this.f380p0 = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f382r0 = colorStateList;
        u uVar = this.Q;
        if (uVar != null) {
            uVar.setTextColor(colorStateList);
        }
    }

    public void setOnMenuItemClickListener(l1 l1Var) {
    }
}
