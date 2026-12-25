package l;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import l5.w;
import m.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends k implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public final Context Q;
    public final int R;
    public final int S;
    public final boolean T;
    public final Handler U;

    /* renamed from: c0, reason: collision with root package name */
    public View f5907c0;

    /* renamed from: d0, reason: collision with root package name */
    public View f5908d0;

    /* renamed from: e0, reason: collision with root package name */
    public int f5909e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f5910f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f5911g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f5912h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f5913i0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f5915k0;

    /* renamed from: l0, reason: collision with root package name */
    public n f5916l0;

    /* renamed from: m0, reason: collision with root package name */
    public ViewTreeObserver f5917m0;

    /* renamed from: n0, reason: collision with root package name */
    public PopupWindow.OnDismissListener f5918n0;

    /* renamed from: o0, reason: collision with root package name */
    public boolean f5919o0;
    public final ArrayList V = new ArrayList();
    public final ArrayList W = new ArrayList();
    public final c X = new c(this, 0);
    public final f3.d Y = new f3.d(1, this);
    public final h3.c Z = new h3.c(9, this);

    /* renamed from: a0, reason: collision with root package name */
    public int f5905a0 = 0;

    /* renamed from: b0, reason: collision with root package name */
    public int f5906b0 = 0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f5914j0 = false;

    public f(Context context, View view, int i10, boolean z3) {
        this.Q = context;
        this.f5907c0 = view;
        this.S = i10;
        this.T = z3;
        WeakHashMap weakHashMap = w.f6235a;
        this.f5909e0 = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.R = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(2131099671));
        this.U = new Handler();
    }

    @Override // l.o
    public final void a(i iVar, boolean z3) {
        int i10;
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i11 = 0;
        while (true) {
            if (i11 < size) {
                if (iVar == ((e) arrayList.get(i11)).f5903b) {
                    break;
                } else {
                    i11++;
                }
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 >= 0) {
            int i12 = i11 + 1;
            if (i12 < arrayList.size()) {
                ((e) arrayList.get(i12)).f5903b.c(false);
            }
            e eVar = (e) arrayList.remove(i11);
            i iVar2 = eVar.f5903b;
            m0 m0Var = eVar.f5902a;
            m.r rVar = m0Var.f6395k0;
            CopyOnWriteArrayList copyOnWriteArrayList = iVar2.f5938s;
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                o oVar = (o) weakReference.get();
                if (oVar == null || oVar == this) {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            if (this.f5919o0) {
                rVar.setExitTransition(null);
                rVar.setAnimationStyle(0);
            }
            m0Var.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.f5909e0 = ((e) arrayList.get(size2 - 1)).f5904c;
            } else {
                View view = this.f5907c0;
                WeakHashMap weakHashMap = w.f6235a;
                if (view.getLayoutDirection() == 1) {
                    i10 = 0;
                } else {
                    i10 = 1;
                }
                this.f5909e0 = i10;
            }
            if (size2 == 0) {
                dismiss();
                n nVar = this.f5916l0;
                if (nVar != null) {
                    nVar.a(iVar, true);
                }
                ViewTreeObserver viewTreeObserver = this.f5917m0;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.f5917m0.removeGlobalOnLayoutListener(this.X);
                    }
                    this.f5917m0 = null;
                }
                this.f5908d0.removeOnAttachStateChangeListener(this.Y);
                this.f5918n0.onDismiss();
                return;
            }
            if (z3) {
                ((e) arrayList.get(0)).f5903b.c(false);
            }
        }
    }

    @Override // l.q
    public final void b() {
        if (!j()) {
            ArrayList arrayList = this.V;
            int size = arrayList.size();
            boolean z3 = false;
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                u((i) obj);
            }
            arrayList.clear();
            View view = this.f5907c0;
            this.f5908d0 = view;
            if (view != null) {
                if (this.f5917m0 == null) {
                    z3 = true;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.f5917m0 = viewTreeObserver;
                if (z3) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.X);
                }
                this.f5908d0.addOnAttachStateChangeListener(this.Y);
            }
        }
    }

    @Override // l.o
    public final void c() {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            ListAdapter adapter = ((e) obj).f5902a.R.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((g) adapter).notifyDataSetChanged();
        }
    }

    @Override // l.q
    public final ListView d() {
        ArrayList arrayList = this.W;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((e) arrayList.get(arrayList.size() - 1)).f5902a.R;
    }

    @Override // l.q
    public final void dismiss() {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        if (size > 0) {
            e[] eVarArr = (e[]) arrayList.toArray(new e[size]);
            for (int i10 = size - 1; i10 >= 0; i10--) {
                e eVar = eVarArr[i10];
                if (eVar.f5902a.f6395k0.isShowing()) {
                    eVar.f5902a.dismiss();
                }
            }
        }
    }

    @Override // l.o
    public final void e(n nVar) {
        this.f5916l0 = nVar;
    }

    @Override // l.o
    public final boolean h() {
        return false;
    }

    @Override // l.o
    public final boolean i(s sVar) {
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            e eVar = (e) obj;
            if (sVar == eVar.f5903b) {
                eVar.f5902a.R.requestFocus();
                return true;
            }
        }
        if (!sVar.hasVisibleItems()) {
            return false;
        }
        l(sVar);
        n nVar = this.f5916l0;
        if (nVar != null) {
            nVar.d(sVar);
        }
        return true;
    }

    @Override // l.q
    public final boolean j() {
        ArrayList arrayList = this.W;
        if (arrayList.size() <= 0 || !((e) arrayList.get(0)).f5902a.f6395k0.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // l.k
    public final void l(i iVar) {
        iVar.b(this, this.Q);
        if (j()) {
            u(iVar);
        } else {
            this.V.add(iVar);
        }
    }

    @Override // l.k
    public final void n(View view) {
        if (this.f5907c0 != view) {
            this.f5907c0 = view;
            int i10 = this.f5905a0;
            WeakHashMap weakHashMap = w.f6235a;
            this.f5906b0 = Gravity.getAbsoluteGravity(i10, view.getLayoutDirection());
        }
    }

    @Override // l.k
    public final void o(boolean z3) {
        this.f5914j0 = z3;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        e eVar;
        ArrayList arrayList = this.W;
        int size = arrayList.size();
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                eVar = (e) arrayList.get(i10);
                if (!eVar.f5902a.f6395k0.isShowing()) {
                    break;
                } else {
                    i10++;
                }
            } else {
                eVar = null;
                break;
            }
        }
        if (eVar != null) {
            eVar.f5903b.c(false);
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
        if (this.f5905a0 != i10) {
            this.f5905a0 = i10;
            View view = this.f5907c0;
            WeakHashMap weakHashMap = w.f6235a;
            this.f5906b0 = Gravity.getAbsoluteGravity(i10, view.getLayoutDirection());
        }
    }

    @Override // l.k
    public final void q(int i10) {
        this.f5910f0 = true;
        this.f5912h0 = i10;
    }

    @Override // l.k
    public final void r(PopupWindow.OnDismissListener onDismissListener) {
        this.f5918n0 = onDismissListener;
    }

    @Override // l.k
    public final void s(boolean z3) {
        this.f5915k0 = z3;
    }

    @Override // l.k
    public final void t(int i10) {
        this.f5911g0 = true;
        this.f5913i0 = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0157, code lost:
    
        if (((r9.getWidth() + r10[0]) + r5) > r11.right) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0159, code lost:
    
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x015c, code lost:
    
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0161, code lost:
    
        if ((r10[0] - r5) < 0) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0192  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(l.i r18) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l.f.u(l.i):void");
    }
}
