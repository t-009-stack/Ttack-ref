package b;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.m0;
import b1.e2;
import com.oxprobabillity.hardtack.jp;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class n extends Dialog implements androidx.lifecycle.t, d0, b6.c, e6.e {
    public androidx.lifecycle.v P;
    public final b2.s Q;
    public final c8.o R;
    public final c8.o S;

    public n(ContextThemeWrapper contextThemeWrapper) {
        super(contextThemeWrapper, 0);
        this.Q = new b2.s(new g6.a(this, new jp(4, this)));
        final int i10 = 0;
        this.R = z.c.I(new r8.a(this) { // from class: b.m
            public final /* synthetic */ n Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [b6.f, java.lang.Object] */
            @Override // r8.a
            public final Object a() {
                switch (i10) {
                    case 0:
                        ?? obj = new Object();
                        this.Q.c().e(obj);
                        return obj;
                    default:
                        return new b0(new a3.a(4, this.Q));
                }
            }
        });
        final int i11 = 1;
        this.S = z.c.I(new r8.a(this) { // from class: b.m
            public final /* synthetic */ n Q;

            {
                this.Q = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v1, types: [b6.f, java.lang.Object] */
            @Override // r8.a
            public final Object a() {
                switch (i11) {
                    case 0:
                        ?? obj = new Object();
                        this.Q.c().e(obj);
                        return obj;
                    default:
                        return new b0(new a3.a(4, this.Q));
                }
            }
        });
    }

    public static void d(n nVar) {
        super.onBackPressed();
    }

    @Override // b.d0
    public final b0 a() {
        return (b0) this.S.getValue();
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        s8.j.f("view", view);
        e();
        super.addContentView(view, layoutParams);
    }

    @Override // e6.e
    public final b2.s b() {
        return (b2.s) this.Q.R;
    }

    @Override // b6.c
    public final e2 c() {
        return a().b();
    }

    public final void e() {
        Window window = getWindow();
        s8.j.c(window);
        View decorView = window.getDecorView();
        s8.j.e("getDecorView(...)", decorView);
        m0.g(decorView, this);
        Window window2 = getWindow();
        s8.j.c(window2);
        View decorView2 = window2.getDecorView();
        s8.j.e("getDecorView(...)", decorView2);
        decorView2.setTag(2131296490, this);
        Window window3 = getWindow();
        s8.j.c(window3);
        View decorView3 = window3.getDecorView();
        s8.j.e("getDecorView(...)", decorView3);
        decorView3.setTag(2131296491, this);
        Window window4 = getWindow();
        s8.j.c(window4);
        View decorView4 = window4.getDecorView();
        s8.j.e("getDecorView(...)", decorView4);
        decorView4.setTag(2131296489, this);
    }

    @Override // androidx.lifecycle.t
    public final androidx.lifecycle.v g() {
        androidx.lifecycle.v vVar = this.P;
        if (vVar == null) {
            androidx.lifecycle.v vVar2 = new androidx.lifecycle.v(this, true);
            this.P = vVar2;
            return vVar2;
        }
        return vVar;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((b6.a) this.R.getValue()).a();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            b0 a10 = a();
            onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            s8.j.e("getOnBackInvokedDispatcher(...)", onBackInvokedDispatcher);
            a10.c(onBackInvokedDispatcher);
        }
        this.Q.w(bundle);
        androidx.lifecycle.v vVar = this.P;
        if (vVar == null) {
            vVar = new androidx.lifecycle.v(this, true);
            this.P = vVar;
        }
        vVar.d(androidx.lifecycle.n.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle onSaveInstanceState = super.onSaveInstanceState();
        s8.j.e("onSaveInstanceState(...)", onSaveInstanceState);
        this.Q.x(onSaveInstanceState);
        return onSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        androidx.lifecycle.v vVar = this.P;
        if (vVar == null) {
            vVar = new androidx.lifecycle.v(this, true);
            this.P = vVar;
        }
        vVar.d(androidx.lifecycle.n.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        androidx.lifecycle.v vVar = this.P;
        if (vVar == null) {
            vVar = new androidx.lifecycle.v(this, true);
            this.P = vVar;
        }
        vVar.d(androidx.lifecycle.n.ON_DESTROY);
        this.P = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(int i10) {
        e();
        super.setContentView(i10);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        s8.j.f("view", view);
        e();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        s8.j.f("view", view);
        e();
        super.setContentView(view, layoutParams);
    }
}
