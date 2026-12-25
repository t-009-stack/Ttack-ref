package l5;

import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z0 extends f2.g {

    /* renamed from: g, reason: collision with root package name */
    public final Window f6242g;

    /* renamed from: h, reason: collision with root package name */
    public final h3.c f6243h;

    public z0(Window window, h3.c cVar) {
        this.f6242g = window;
        this.f6243h = cVar;
    }

    @Override // f2.g
    public final void J() {
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((519 & i10) != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 8) {
                            ((h3.c) this.f6243h.Q).m();
                        }
                    } else {
                        Z(2);
                    }
                } else {
                    Z(4);
                }
            }
        }
    }

    @Override // f2.g
    public final void R(boolean z3) {
        if (z3) {
            Window window = this.f6242g;
            window.clearFlags(134217728);
            window.addFlags(Integer.MIN_VALUE);
            Z(16);
            return;
        }
        a0(16);
    }

    @Override // f2.g
    public final void S(boolean z3) {
        if (z3) {
            Window window = this.f6242g;
            window.clearFlags(67108864);
            window.addFlags(Integer.MIN_VALUE);
            Z(8192);
            return;
        }
        a0(8192);
    }

    @Override // f2.g
    public final void V() {
        for (int i10 = 1; i10 <= 512; i10 <<= 1) {
            if ((519 & i10) != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 == 8) {
                            ((h3.c) this.f6243h.Q).w();
                        }
                    } else {
                        a0(2);
                    }
                } else {
                    a0(4);
                    this.f6242g.clearFlags(1024);
                }
            }
        }
    }

    public final void Z(int i10) {
        View decorView = this.f6242g.getDecorView();
        decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
    }

    public final void a0(int i10) {
        View decorView = this.f6242g.getDecorView();
        decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
    }
}
