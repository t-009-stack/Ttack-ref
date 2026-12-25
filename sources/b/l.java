package b;

import a8.n0;
import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Trace;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.g0;
import androidx.lifecycle.i0;
import androidx.lifecycle.m0;
import androidx.lifecycle.o0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v0;
import androidx.lifecycle.w0;
import b1.e2;
import com.oxprobabillity.hardtack.MainActivity;
import com.oxprobabillity.hardtack.jp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class l extends Activity implements w0, androidx.lifecycle.j, e6.e, d0, b6.c, f.g, androidx.lifecycle.t {
    public final androidx.lifecycle.v P = new androidx.lifecycle.v(this, true);
    public final n0 Q;
    public final h3.c R;
    public final b2.s S;
    public v0 T;
    public final i U;
    public final c8.o V;
    public final AtomicInteger W;
    public final k X;
    public final CopyOnWriteArrayList Y;
    public final CopyOnWriteArrayList Z;

    /* renamed from: a0, reason: collision with root package name */
    public final CopyOnWriteArrayList f538a0;

    /* renamed from: b0, reason: collision with root package name */
    public final CopyOnWriteArrayList f539b0;

    /* renamed from: c0, reason: collision with root package name */
    public final CopyOnWriteArrayList f540c0;

    /* renamed from: d0, reason: collision with root package name */
    public final CopyOnWriteArrayList f541d0;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f542e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f543f0;

    /* renamed from: g0, reason: collision with root package name */
    public final c8.o f544g0;

    /* renamed from: h0, reason: collision with root package name */
    public final c8.o f545h0;

    public l() {
        n0 n0Var = new n0(1);
        this.Q = n0Var;
        final MainActivity mainActivity = (MainActivity) this;
        this.R = new h3.c(new c(mainActivity, 1));
        g6.a aVar = new g6.a(this, new jp(4, this));
        b2.s sVar = new b2.s(aVar);
        this.S = sVar;
        this.U = new i(mainActivity);
        this.V = z.c.I(new androidx.lifecycle.n0(mainActivity, 3));
        this.W = new AtomicInteger();
        this.X = new k(mainActivity);
        this.Y = new CopyOnWriteArrayList();
        this.Z = new CopyOnWriteArrayList();
        this.f538a0 = new CopyOnWriteArrayList();
        this.f539b0 = new CopyOnWriteArrayList();
        this.f540c0 = new CopyOnWriteArrayList();
        this.f541d0 = new CopyOnWriteArrayList();
        this.f544g0 = z.c.I(new androidx.lifecycle.n0(mainActivity, 4));
        androidx.lifecycle.v vVar = this.P;
        if (vVar != null) {
            final int i10 = 0;
            vVar.a(new androidx.lifecycle.r() { // from class: b.e
                @Override // androidx.lifecycle.r
                public final void g(androidx.lifecycle.t tVar, androidx.lifecycle.n nVar) {
                    Window window;
                    View peekDecorView;
                    int i11 = i10;
                    MainActivity mainActivity2 = mainActivity;
                    switch (i11) {
                        case 0:
                            if (nVar == androidx.lifecycle.n.ON_STOP && (window = mainActivity2.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                                peekDecorView.cancelPendingInputEvents();
                                return;
                            }
                            return;
                        default:
                            if (nVar == androidx.lifecycle.n.ON_DESTROY) {
                                mainActivity2.Q.f236b = null;
                                if (!mainActivity2.isChangingConfigurations()) {
                                    LinkedHashMap linkedHashMap = mainActivity2.e().f501a;
                                    Iterator it = linkedHashMap.values().iterator();
                                    while (it.hasNext()) {
                                        ((s0) it.next()).a();
                                    }
                                    linkedHashMap.clear();
                                }
                                i iVar = mainActivity2.U;
                                MainActivity mainActivity3 = iVar.S;
                                mainActivity3.getWindow().getDecorView().removeCallbacks(iVar);
                                mainActivity3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                                return;
                            }
                            return;
                    }
                }
            });
            final int i11 = 1;
            this.P.a(new androidx.lifecycle.r() { // from class: b.e
                @Override // androidx.lifecycle.r
                public final void g(androidx.lifecycle.t tVar, androidx.lifecycle.n nVar) {
                    Window window;
                    View peekDecorView;
                    int i112 = i11;
                    MainActivity mainActivity2 = mainActivity;
                    switch (i112) {
                        case 0:
                            if (nVar == androidx.lifecycle.n.ON_STOP && (window = mainActivity2.getWindow()) != null && (peekDecorView = window.peekDecorView()) != null) {
                                peekDecorView.cancelPendingInputEvents();
                                return;
                            }
                            return;
                        default:
                            if (nVar == androidx.lifecycle.n.ON_DESTROY) {
                                mainActivity2.Q.f236b = null;
                                if (!mainActivity2.isChangingConfigurations()) {
                                    LinkedHashMap linkedHashMap = mainActivity2.e().f501a;
                                    Iterator it = linkedHashMap.values().iterator();
                                    while (it.hasNext()) {
                                        ((s0) it.next()).a();
                                    }
                                    linkedHashMap.clear();
                                }
                                i iVar = mainActivity2.U;
                                MainActivity mainActivity3 = iVar.S;
                                mainActivity3.getWindow().getDecorView().removeCallbacks(iVar);
                                mainActivity3.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(iVar);
                                return;
                            }
                            return;
                    }
                }
            });
            this.P.a(new e6.b(3, mainActivity));
            aVar.a();
            androidx.lifecycle.o oVar = this.P.f495c;
            if (oVar != androidx.lifecycle.o.Q && oVar != androidx.lifecycle.o.R) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (((b2.s) sVar.R).m() == null) {
                o0 o0Var = new o0((b2.s) sVar.R, mainActivity);
                ((b2.s) sVar.R).D("androidx.lifecycle.internal.SavedStateHandlesProvider", o0Var);
                this.P.a(new e6.b(2, o0Var));
            }
            ((b2.s) sVar.R).D("android:support:activity-result", new f(0, mainActivity));
            g gVar = new g(mainActivity);
            l lVar = (l) n0Var.f236b;
            if (lVar != null) {
                gVar.a(lVar);
            }
            ((CopyOnWriteArraySet) n0Var.f235a).add(gVar);
            z.c.I(new androidx.lifecycle.n0(mainActivity, 5));
            this.f545h0 = z.c.I(new androidx.lifecycle.n0(mainActivity, 1));
            return;
        }
        throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
    }

    public static void d(MainActivity mainActivity) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e) {
            if (s8.j.b(e.getMessage(), "Can not perform this action after onSaveInstanceState")) {
            } else {
                throw e;
            }
        } catch (NullPointerException e10) {
            if (!s8.j.b(e10.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e10;
            }
        }
    }

    @Override // b.d0
    public final b0 a() {
        return (b0) this.f545h0.getValue();
    }

    @Override // android.app.Activity
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        View decorView = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView);
        this.U.a(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // e6.e
    public final b2.s b() {
        return (b2.s) this.S.R;
    }

    @Override // b6.c
    public final e2 c() {
        return a().b();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        s8.j.f("event", keyEvent);
        s8.j.e("getDecorView(...)", getWindow().getDecorView());
        WeakHashMap weakHashMap = l5.w.f6235a;
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        s8.j.f("event", keyEvent);
        s8.j.e("getDecorView(...)", getWindow().getDecorView());
        WeakHashMap weakHashMap = l5.w.f6235a;
        return super.dispatchKeyShortcutEvent(keyEvent);
    }

    public final v0 e() {
        if (getApplication() != null) {
            if (this.T == null) {
                h hVar = (h) getLastNonConfigurationInstance();
                if (hVar != null) {
                    this.T = hVar.f530a;
                }
                if (this.T == null) {
                    this.T = new v0(0);
                }
            }
            v0 v0Var = this.T;
            s8.j.c(v0Var);
            return v0Var;
        }
        throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
    }

    public final void f() {
        View decorView = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView);
        m0.g(decorView, this);
        View decorView2 = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView2);
        decorView2.setTag(2131296492, this);
        View decorView3 = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView3);
        decorView3.setTag(2131296491, this);
        View decorView4 = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView4);
        decorView4.setTag(2131296490, this);
        View decorView5 = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView5);
        decorView5.setTag(2131296412, this);
        View decorView6 = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView6);
        decorView6.setTag(2131296489, this);
    }

    @Override // androidx.lifecycle.t
    public final androidx.lifecycle.v g() {
        return this.P;
    }

    public final void h(Bundle bundle) {
        super.onCreate(bundle);
        int i10 = i0.P;
        g0.b(this);
    }

    public final void i(Bundle bundle) {
        s8.j.f("outState", bundle);
        androidx.lifecycle.o oVar = androidx.lifecycle.o.P;
        androidx.lifecycle.v vVar = this.P;
        vVar.getClass();
        androidx.lifecycle.o oVar2 = androidx.lifecycle.o.R;
        vVar.c("setCurrentState");
        vVar.e(oVar2);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        if (!this.X.a(i10, i11, intent)) {
            super.onActivityResult(i10, i11, intent);
        }
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        ((b6.a) this.f544g0.getValue()).a();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        s8.j.f("newConfig", configuration);
        super.onConfigurationChanged(configuration);
        Iterator it = this.Y.iterator();
        s8.j.e("iterator(...)", it);
        while (it.hasNext()) {
            ((k5.a) it.next()).accept(configuration);
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        this.S.w(bundle);
        n0 n0Var = this.Q;
        n0Var.getClass();
        n0Var.f236b = this;
        Iterator it = ((CopyOnWriteArraySet) n0Var.f235a).iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(this);
        }
        h(bundle);
        int i10 = i0.P;
        g0.b(this);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i10, Menu menu) {
        s8.j.f("menu", menu);
        if (i10 == 0) {
            super.onCreatePanelMenu(i10, menu);
            getMenuInflater();
            Iterator it = ((CopyOnWriteArrayList) this.R.Q).iterator();
            if (it.hasNext()) {
                throw a1.a.k(it);
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        s8.j.f("item", menuItem);
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 0) {
            Iterator it = ((CopyOnWriteArrayList) this.R.Q).iterator();
            if (it.hasNext()) {
                throw a1.a.k(it);
            }
            return false;
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3) {
        if (this.f542e0) {
            return;
        }
        Iterator it = this.f539b0.iterator();
        s8.j.e("iterator(...)", it);
        while (it.hasNext()) {
            ((k5.a) it.next()).accept(new a4.a(15));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        s8.j.f("intent", intent);
        super.onNewIntent(intent);
        Iterator it = this.f538a0.iterator();
        s8.j.e("iterator(...)", it);
        while (it.hasNext()) {
            ((k5.a) it.next()).accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onPanelClosed(int i10, Menu menu) {
        s8.j.f("menu", menu);
        Iterator it = ((CopyOnWriteArrayList) this.R.Q).iterator();
        if (!it.hasNext()) {
            super.onPanelClosed(i10, menu);
            return;
        }
        throw a1.a.k(it);
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3) {
        if (this.f543f0) {
            return;
        }
        Iterator it = this.f540c0.iterator();
        s8.j.e("iterator(...)", it);
        while (it.hasNext()) {
            ((k5.a) it.next()).accept(new a4.a(16));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean onPreparePanel(int i10, View view, Menu menu) {
        s8.j.f("menu", menu);
        if (i10 == 0) {
            super.onPreparePanel(i10, view, menu);
            Iterator it = ((CopyOnWriteArrayList) this.R.Q).iterator();
            if (it.hasNext()) {
                throw a1.a.k(it);
            }
            return true;
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        s8.j.f("permissions", strArr);
        s8.j.f("grantResults", iArr);
        if (!this.X.a(i10, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            super.onRequestPermissionsResult(i10, strArr, iArr);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, b.h] */
    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        h hVar;
        v0 v0Var = this.T;
        if (v0Var == null && (hVar = (h) getLastNonConfigurationInstance()) != null) {
            v0Var = hVar.f530a;
        }
        if (v0Var == null) {
            return null;
        }
        ?? obj = new Object();
        obj.f530a = v0Var;
        return obj;
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        s8.j.f("outState", bundle);
        androidx.lifecycle.v vVar = this.P;
        if (vVar != null) {
            androidx.lifecycle.o oVar = androidx.lifecycle.o.R;
            vVar.c("setCurrentState");
            vVar.e(oVar);
        }
        i(bundle);
        this.S.x(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator it = this.Z.iterator();
        s8.j.e("iterator(...)", it);
        while (it.hasNext()) {
            ((k5.a) it.next()).accept(Integer.valueOf(i10));
        }
    }

    @Override // android.app.Activity
    public final void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator it = this.f541d0.iterator();
        s8.j.e("iterator(...)", it);
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    @Override // android.app.Activity
    public final void reportFullyDrawn() {
        try {
            if (k6.a.a()) {
                Trace.beginSection(f2.d.E("reportFullyDrawn() for ComponentActivity"));
            }
            super.reportFullyDrawn();
            u uVar = (u) this.V.getValue();
            synchronized (uVar.f549a) {
                try {
                    uVar.f550b = true;
                    ArrayList arrayList = uVar.f551c;
                    int size = arrayList.size();
                    int i10 = 0;
                    while (i10 < size) {
                        Object obj = arrayList.get(i10);
                        i10++;
                        ((r8.a) obj).a();
                    }
                    uVar.f551c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.app.Activity
    public final void setContentView(int i10) {
        f();
        View decorView = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView);
        this.U.a(decorView);
        super.setContentView(i10);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i10) {
        s8.j.f("intent", intent);
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13) {
        s8.j.f("intent", intentSender);
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13);
    }

    @Override // android.app.Activity
    public final void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        s8.j.f("intent", intent);
        super.startActivityForResult(intent, i10, bundle);
    }

    @Override // android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        s8.j.f("intent", intentSender);
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        f();
        View decorView = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView);
        this.U.a(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z3, Configuration configuration) {
        s8.j.f("newConfig", configuration);
        this.f542e0 = true;
        try {
            super.onMultiWindowModeChanged(z3, configuration);
            this.f542e0 = false;
            Iterator it = this.f539b0.iterator();
            s8.j.e("iterator(...)", it);
            while (it.hasNext()) {
                ((k5.a) it.next()).accept(new a4.a(15));
            }
        } catch (Throwable th) {
            this.f542e0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void onPictureInPictureModeChanged(boolean z3, Configuration configuration) {
        s8.j.f("newConfig", configuration);
        this.f543f0 = true;
        try {
            super.onPictureInPictureModeChanged(z3, configuration);
            this.f543f0 = false;
            Iterator it = this.f540c0.iterator();
            s8.j.e("iterator(...)", it);
            while (it.hasNext()) {
                ((k5.a) it.next()).accept(new a4.a(16));
            }
        } catch (Throwable th) {
            this.f543f0 = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        f();
        View decorView = getWindow().getDecorView();
        s8.j.e("getDecorView(...)", decorView);
        this.U.a(decorView);
        super.setContentView(view, layoutParams);
    }
}
