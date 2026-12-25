package l5;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class a1 extends f2.g {

    /* renamed from: g, reason: collision with root package name */
    public final WindowInsetsController f6180g;

    /* renamed from: h, reason: collision with root package name */
    public final Window f6181h;

    public a1(Window window, h3.c cVar) {
        WindowInsetsController insetsController;
        insetsController = window.getInsetsController();
        this.f6180g = insetsController;
        this.f6181h = window;
    }

    @Override // f2.g
    public final void J() {
        this.f6180g.hide(519);
    }

    @Override // f2.g
    public final void R(boolean z3) {
        Window window = this.f6181h;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f6180g.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f6180g.setSystemBarsAppearance(0, 16);
    }

    @Override // f2.g
    public final void S(boolean z3) {
        Window window = this.f6181h;
        if (z3) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f6180g.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f6180g.setSystemBarsAppearance(0, 8);
    }

    @Override // f2.g
    public final void V() {
        this.f6180g.show(519);
    }
}
