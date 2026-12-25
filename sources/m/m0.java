package m;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 implements k0, l.q {
    public final Context P;
    public ListAdapter Q;
    public l0 R;
    public int T;
    public int U;
    public boolean V;
    public boolean W;
    public boolean X;
    public h0 Z;

    /* renamed from: a0, reason: collision with root package name */
    public View f6385a0;

    /* renamed from: b0, reason: collision with root package name */
    public l.k f6386b0;

    /* renamed from: g0, reason: collision with root package name */
    public final Handler f6391g0;

    /* renamed from: i0, reason: collision with root package name */
    public Rect f6393i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f6394j0;

    /* renamed from: k0, reason: collision with root package name */
    public final r f6395k0;

    /* renamed from: l0, reason: collision with root package name */
    public h3.c f6396l0;
    public int S = -2;
    public int Y = 0;

    /* renamed from: c0, reason: collision with root package name */
    public final g0 f6387c0 = new g0(this, 1);

    /* renamed from: d0, reason: collision with root package name */
    public final j0 f6388d0 = new j0(this);

    /* renamed from: e0, reason: collision with root package name */
    public final i0 f6389e0 = new i0(this);

    /* renamed from: f0, reason: collision with root package name */
    public final g0 f6390f0 = new g0(this, 0);

    /* renamed from: h0, reason: collision with root package name */
    public final Rect f6392h0 = new Rect();

    /* JADX WARN: Type inference failed for: r1v8, types: [m.r, android.widget.PopupWindow] */
    public m0(Context context, int i10) {
        Drawable drawable;
        int resourceId;
        this.P = context;
        this.f6391g0 = new Handler(context.getMainLooper());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(null, i.a.f4540k, i10, 0);
        this.T = obtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.U = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.V = true;
        }
        obtainStyledAttributes.recycle();
        ?? popupWindow = new PopupWindow(context, (AttributeSet) null, i10, 0);
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(null, i.a.f4544o, i10, 0);
        if (obtainStyledAttributes2.hasValue(2)) {
            popupWindow.setOverlapAnchor(obtainStyledAttributes2.getBoolean(2, false));
        }
        if (obtainStyledAttributes2.hasValue(0) && (resourceId = obtainStyledAttributes2.getResourceId(0, 0)) != 0) {
            drawable = j.a.a(context, resourceId);
        } else {
            drawable = obtainStyledAttributes2.getDrawable(0);
        }
        popupWindow.setBackgroundDrawable(drawable);
        obtainStyledAttributes2.recycle();
        this.f6395k0 = popupWindow;
        popupWindow.setInputMethodMode(1);
    }

    public final void a(ListAdapter listAdapter) {
        h0 h0Var = this.Z;
        if (h0Var == null) {
            this.Z = new h0(0, this);
        } else {
            ListAdapter listAdapter2 = this.Q;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(h0Var);
            }
        }
        this.Q = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.Z);
        }
        l0 l0Var = this.R;
        if (l0Var != null) {
            l0Var.setAdapter(this.Q);
        }
    }

    @Override // l.q
    public final void b() {
        int i10;
        boolean z3;
        int makeMeasureSpec;
        l0 l0Var;
        int i11;
        int i12;
        l0 l0Var2 = this.R;
        Context context = this.P;
        r rVar = this.f6395k0;
        int i13 = 0;
        if (l0Var2 == null) {
            l0 l0Var3 = new l0(context, !this.f6394j0);
            l0Var3.setHoverListener(this);
            this.R = l0Var3;
            l0Var3.setAdapter(this.Q);
            this.R.setOnItemClickListener(this.f6386b0);
            this.R.setFocusable(true);
            this.R.setFocusableInTouchMode(true);
            this.R.setOnItemSelectedListener(new f0(0, this));
            this.R.setOnScrollListener(this.f6389e0);
            rVar.setContentView(this.R);
        }
        Drawable background = rVar.getBackground();
        Rect rect = this.f6392h0;
        if (background != null) {
            background.getPadding(rect);
            int i14 = rect.top;
            i10 = rect.bottom + i14;
            if (!this.V) {
                this.U = -i14;
            }
        } else {
            rect.setEmpty();
            i10 = 0;
        }
        if (rVar.getInputMethodMode() == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        int maxAvailableHeight = rVar.getMaxAvailableHeight(this.f6385a0, this.U, z3);
        int i15 = this.S;
        if (i15 != -2) {
            if (i15 != -1) {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i15, 1073741824);
            } else {
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            }
        } else {
            makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
        }
        int a10 = this.R.a(makeMeasureSpec, maxAvailableHeight);
        if (a10 > 0) {
            i13 = this.R.getPaddingBottom() + this.R.getPaddingTop() + i10;
        }
        int i16 = a10 + i13;
        rVar.getInputMethodMode();
        rVar.setWindowLayoutType(1002);
        if (rVar.isShowing()) {
            View view = this.f6385a0;
            WeakHashMap weakHashMap = l5.w.f6235a;
            if (view.isAttachedToWindow()) {
                int i17 = this.S;
                if (i17 == -1) {
                    i17 = -1;
                } else if (i17 == -2) {
                    i17 = this.f6385a0.getWidth();
                }
                rVar.setOutsideTouchable(true);
                View view2 = this.f6385a0;
                int i18 = this.T;
                int i19 = this.U;
                if (i17 < 0) {
                    i11 = -1;
                } else {
                    i11 = i17;
                }
                if (i16 < 0) {
                    i12 = -1;
                } else {
                    i12 = i16;
                }
                rVar.update(view2, i18, i19, i11, i12);
                return;
            }
            return;
        }
        int i20 = this.S;
        if (i20 == -1) {
            i20 = -1;
        } else if (i20 == -2) {
            i20 = this.f6385a0.getWidth();
        }
        rVar.setWidth(i20);
        rVar.setHeight(i16);
        rVar.setIsClippedToScreen(true);
        rVar.setOutsideTouchable(true);
        rVar.setTouchInterceptor(this.f6388d0);
        if (this.X) {
            rVar.setOverlapAnchor(this.W);
        }
        rVar.setEpicenterBounds(this.f6393i0);
        rVar.showAsDropDown(this.f6385a0, this.T, this.U, this.Y);
        this.R.setSelection(-1);
        if ((!this.f6394j0 || this.R.isInTouchMode()) && (l0Var = this.R) != null) {
            l0Var.setListSelectionHidden(true);
            l0Var.requestLayout();
        }
        if (!this.f6394j0) {
            this.f6391g0.post(this.f6390f0);
        }
    }

    @Override // m.k0
    public final void c(l.i iVar, l.j jVar) {
        h3.c cVar = this.f6396l0;
        if (cVar != null) {
            cVar.c(iVar, jVar);
        }
    }

    @Override // l.q
    public final ListView d() {
        return this.R;
    }

    @Override // l.q
    public final void dismiss() {
        r rVar = this.f6395k0;
        rVar.dismiss();
        rVar.setContentView(null);
        this.R = null;
        this.f6391g0.removeCallbacks(this.f6387c0);
    }

    @Override // m.k0
    public final void e(l.i iVar, MenuItem menuItem) {
        h3.c cVar = this.f6396l0;
        if (cVar != null) {
            cVar.e(iVar, menuItem);
        }
    }

    @Override // l.q
    public final boolean j() {
        return this.f6395k0.isShowing();
    }
}
