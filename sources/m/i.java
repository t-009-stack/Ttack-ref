package m;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements l.o {
    public final Context P;
    public Context Q;
    public l.i R;
    public final LayoutInflater S;
    public l.n T;
    public ActionMenuView V;
    public h W;
    public Drawable X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f6362a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f6363b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f6364c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f6365d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f6366e0;

    /* renamed from: g0, reason: collision with root package name */
    public f f6368g0;

    /* renamed from: h0, reason: collision with root package name */
    public f f6369h0;

    /* renamed from: i0, reason: collision with root package name */
    public i0.h f6370i0;

    /* renamed from: j0, reason: collision with root package name */
    public g f6371j0;
    public final int U = 2131492866;

    /* renamed from: f0, reason: collision with root package name */
    public final SparseBooleanArray f6367f0 = new SparseBooleanArray();

    /* renamed from: k0, reason: collision with root package name */
    public final h3.c f6372k0 = new h3.c(15, this);

    public i(Context context) {
        this.P = context;
        this.S = LayoutInflater.from(context);
    }

    @Override // l.o
    public final void a(l.i iVar, boolean z3) {
        d();
        f fVar = this.f6369h0;
        if (fVar != null && fVar.b()) {
            fVar.f5973i.dismiss();
        }
        l.n nVar = this.T;
        if (nVar != null) {
            nVar.a(iVar, z3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r7v4, types: [l.p] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    public final View b(l.j jVar, View view, ActionMenuView actionMenuView) {
        View view2;
        ActionMenuItemView actionMenuItemView;
        View view3 = jVar.f5965z;
        if (view3 != null) {
            view2 = view3;
        } else {
            view2 = null;
        }
        int i10 = 8;
        if (view2 == null || ((jVar.f5964y & 8) != 0 && view3 != null)) {
            if (view instanceof l.p) {
                actionMenuItemView = (l.p) view;
            } else {
                actionMenuItemView = (l.p) this.S.inflate(this.U, (ViewGroup) actionMenuView, false);
            }
            actionMenuItemView.b(jVar);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker(this.V);
            if (this.f6371j0 == null) {
                this.f6371j0 = new g(this);
            }
            actionMenuItemView2.setPopupCallback(this.f6371j0);
            view2 = actionMenuItemView;
        }
        if (!jVar.B) {
            i10 = 0;
        }
        view2.setVisibility(i10);
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        actionMenuView.getClass();
        if (!(layoutParams instanceof k)) {
            view2.setLayoutParams(ActionMenuView.i(layoutParams));
        }
        return view2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l.o
    public final void c() {
        int i10;
        l.j jVar;
        ActionMenuView actionMenuView = this.V;
        ArrayList arrayList = null;
        boolean z3 = false;
        if (actionMenuView != null) {
            l.i iVar = this.R;
            if (iVar != null) {
                iVar.i();
                ArrayList k10 = this.R.k();
                int size = k10.size();
                i10 = 0;
                for (int i11 = 0; i11 < size; i11++) {
                    l.j jVar2 = (l.j) k10.get(i11);
                    if ((jVar2.f5963x & 32) == 32) {
                        View childAt = actionMenuView.getChildAt(i10);
                        if (childAt instanceof l.p) {
                            jVar = ((l.p) childAt).getItemData();
                        } else {
                            jVar = null;
                        }
                        View b10 = b(jVar2, childAt, actionMenuView);
                        if (jVar2 != jVar) {
                            b10.setPressed(false);
                            b10.jumpDrawablesToCurrentState();
                        }
                        if (b10 != childAt) {
                            ViewGroup viewGroup = (ViewGroup) b10.getParent();
                            if (viewGroup != null) {
                                viewGroup.removeView(b10);
                            }
                            this.V.addView(b10, i10);
                        }
                        i10++;
                    }
                }
            } else {
                i10 = 0;
            }
            while (i10 < actionMenuView.getChildCount()) {
                if (actionMenuView.getChildAt(i10) == this.W) {
                    i10++;
                } else {
                    actionMenuView.removeViewAt(i10);
                }
            }
        }
        this.V.requestLayout();
        l.i iVar2 = this.R;
        if (iVar2 != null) {
            iVar2.i();
            ArrayList arrayList2 = iVar2.f5928i;
            int size2 = arrayList2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                ((l.j) arrayList2.get(i12)).getClass();
            }
        }
        l.i iVar3 = this.R;
        if (iVar3 != null) {
            iVar3.i();
            arrayList = iVar3.f5929j;
        }
        if (this.Z && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z3 = !((l.j) arrayList.get(0)).B;
            } else if (size3 > 0) {
                z3 = true;
            }
        }
        if (z3) {
            if (this.W == null) {
                this.W = new h(this, this.P);
            }
            ViewGroup viewGroup2 = (ViewGroup) this.W.getParent();
            if (viewGroup2 != this.V) {
                if (viewGroup2 != null) {
                    viewGroup2.removeView(this.W);
                }
                ActionMenuView actionMenuView2 = this.V;
                h hVar = this.W;
                actionMenuView2.getClass();
                k h6 = ActionMenuView.h();
                h6.f6374c = true;
                actionMenuView2.addView(hVar, h6);
            }
        } else {
            h hVar2 = this.W;
            if (hVar2 != null) {
                ViewParent parent = hVar2.getParent();
                ActionMenuView actionMenuView3 = this.V;
                if (parent == actionMenuView3) {
                    actionMenuView3.removeView(this.W);
                }
            }
        }
        this.V.setOverflowReserved(this.Z);
    }

    public final boolean d() {
        ActionMenuView actionMenuView;
        i0.h hVar = this.f6370i0;
        if (hVar != null && (actionMenuView = this.V) != null) {
            actionMenuView.removeCallbacks(hVar);
            this.f6370i0 = null;
            return true;
        }
        f fVar = this.f6368g0;
        if (fVar != null) {
            if (fVar.b()) {
                fVar.f5973i.dismiss();
            }
            return true;
        }
        return false;
    }

    @Override // l.o
    public final void e(l.n nVar) {
        throw null;
    }

    @Override // l.o
    public final boolean f(l.j jVar) {
        return false;
    }

    @Override // l.o
    public final void g(Context context, l.i iVar) {
        this.Q = context;
        LayoutInflater.from(context);
        this.R = iVar;
        Resources resources = context.getResources();
        if (!this.f6362a0) {
            this.Z = true;
        }
        int i10 = 2;
        this.f6363b0 = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i11 = configuration.screenWidthDp;
        int i12 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp <= 600 && i11 <= 600 && ((i11 <= 960 || i12 <= 720) && (i11 <= 720 || i12 <= 960))) {
            if (i11 < 500 && ((i11 <= 640 || i12 <= 480) && (i11 <= 480 || i12 <= 640))) {
                if (i11 >= 360) {
                    i10 = 3;
                }
            } else {
                i10 = 4;
            }
        } else {
            i10 = 5;
        }
        this.f6365d0 = i10;
        int i13 = this.f6363b0;
        if (this.Z) {
            if (this.W == null) {
                h hVar = new h(this, this.P);
                this.W = hVar;
                if (this.Y) {
                    hVar.setImageDrawable(this.X);
                    this.X = null;
                    this.Y = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.W.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i13 -= this.W.getMeasuredWidth();
        } else {
            this.W = null;
        }
        this.f6364c0 = i13;
        float f10 = resources.getDisplayMetrics().density;
    }

    @Override // l.o
    public final boolean h() {
        int i10;
        ArrayList arrayList;
        int i11;
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        i iVar = this;
        l.i iVar2 = iVar.R;
        if (iVar2 != null) {
            arrayList = iVar2.k();
            i10 = arrayList.size();
        } else {
            i10 = 0;
            arrayList = null;
        }
        int i12 = iVar.f6365d0;
        int i13 = iVar.f6364c0;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ActionMenuView actionMenuView = iVar.V;
        int i14 = 0;
        boolean z13 = false;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            i11 = 2;
            z3 = true;
            if (i14 >= i10) {
                break;
            }
            l.j jVar = (l.j) arrayList.get(i14);
            int i17 = jVar.f5964y;
            if ((i17 & 2) == 2) {
                i15++;
            } else if ((i17 & 1) == 1) {
                i16++;
            } else {
                z13 = true;
            }
            if (iVar.f6366e0 && jVar.B) {
                i12 = 0;
            }
            i14++;
        }
        if (iVar.Z && (z13 || i16 + i15 > i12)) {
            i12--;
        }
        int i18 = i12 - i15;
        SparseBooleanArray sparseBooleanArray = iVar.f6367f0;
        sparseBooleanArray.clear();
        int i19 = 0;
        int i20 = 0;
        while (i19 < i10) {
            l.j jVar2 = (l.j) arrayList.get(i19);
            int i21 = jVar2.f5964y;
            if ((i21 & 2) == i11) {
                z10 = z3;
            } else {
                z10 = false;
            }
            int i22 = jVar2.f5942b;
            if (z10) {
                View b10 = iVar.b(jVar2, null, actionMenuView);
                b10.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = b10.getMeasuredWidth();
                i13 -= measuredWidth;
                if (i20 == 0) {
                    i20 = measuredWidth;
                }
                if (i22 != 0) {
                    sparseBooleanArray.put(i22, z3);
                }
                jVar2.d(z3);
            } else if ((i21 & 1) == z3) {
                boolean z14 = sparseBooleanArray.get(i22);
                if ((i18 > 0 || z14) && i13 > 0) {
                    z11 = z3;
                } else {
                    z11 = false;
                }
                if (z11) {
                    View b11 = iVar.b(jVar2, null, actionMenuView);
                    b11.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = b11.getMeasuredWidth();
                    i13 -= measuredWidth2;
                    if (i20 == 0) {
                        i20 = measuredWidth2;
                    }
                    if (i13 + i20 > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    z11 &= z12;
                }
                if (z11 && i22 != 0) {
                    sparseBooleanArray.put(i22, true);
                } else if (z14) {
                    sparseBooleanArray.put(i22, false);
                    for (int i23 = 0; i23 < i19; i23++) {
                        l.j jVar3 = (l.j) arrayList.get(i23);
                        if (jVar3.f5942b == i22) {
                            if ((jVar3.f5963x & 32) == 32) {
                                i18++;
                            }
                            jVar3.d(false);
                        }
                    }
                }
                if (z11) {
                    i18--;
                }
                jVar2.d(z11);
            } else {
                jVar2.d(false);
                i19++;
                i11 = 2;
                iVar = this;
                z3 = true;
            }
            i19++;
            i11 = 2;
            iVar = this;
            z3 = true;
        }
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // l.o
    public final boolean i(l.s sVar) {
        boolean z3;
        if (sVar.hasVisibleItems()) {
            l.s sVar2 = sVar;
            while (true) {
                l.i iVar = sVar2.f5985w;
                if (iVar == this.R) {
                    break;
                }
                sVar2 = (l.s) iVar;
            }
            l.j jVar = sVar2.f5986x;
            ActionMenuView actionMenuView = this.V;
            View view = null;
            if (actionMenuView != null) {
                int childCount = actionMenuView.getChildCount();
                int i10 = 0;
                while (true) {
                    if (i10 >= childCount) {
                        break;
                    }
                    View childAt = actionMenuView.getChildAt(i10);
                    if ((childAt instanceof l.p) && ((l.p) childAt).getItemData() == jVar) {
                        view = childAt;
                        break;
                    }
                    i10++;
                }
            }
            if (view != null) {
                sVar.f5986x.getClass();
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
                f fVar = new f(this, this.Q, sVar, view);
                this.f6369h0 = fVar;
                fVar.f5971g = z3;
                l.k kVar = fVar.f5973i;
                if (kVar != null) {
                    kVar.o(z3);
                }
                f fVar2 = this.f6369h0;
                if (!fVar2.b()) {
                    if (fVar2.e != null) {
                        fVar2.d(0, 0, false, false);
                    } else {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                }
                l.n nVar = this.T;
                if (nVar != null) {
                    nVar.d(sVar);
                }
                return true;
            }
        }
        return false;
    }

    public final boolean j() {
        l.i iVar;
        if (this.Z) {
            f fVar = this.f6368g0;
            if ((fVar == null || !fVar.b()) && (iVar = this.R) != null && this.V != null && this.f6370i0 == null) {
                iVar.i();
                if (!iVar.f5929j.isEmpty()) {
                    i0.h hVar = new i0.h(6, this, new f(this, this.Q, this.R, this.W), false);
                    this.f6370i0 = hVar;
                    this.V.post(hVar);
                    l.n nVar = this.T;
                    if (nVar != null) {
                        nVar.d(null);
                        return true;
                    }
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // l.o
    public final boolean k(l.j jVar) {
        return false;
    }
}
