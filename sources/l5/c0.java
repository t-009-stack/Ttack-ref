package l5;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 implements View.OnApplyWindowInsetsListener {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f6189a;

    /* renamed from: b, reason: collision with root package name */
    public y0 f6190b;

    public c0(View view, a0 a0Var) {
        y0 y0Var;
        m0 i0Var;
        this.f6189a = a0Var;
        WeakHashMap weakHashMap = w.f6235a;
        y0 a10 = s.a(view);
        if (a10 != null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                i0Var = new l0(a10);
            } else if (i10 >= 31) {
                i0Var = new k0(a10);
            } else if (i10 >= 30) {
                i0Var = new j0(a10);
            } else {
                i0Var = new i0(a10);
            }
            y0Var = i0Var.b();
        } else {
            y0Var = null;
        }
        this.f6190b = y0Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        long j7;
        int[] iArr;
        boolean z3;
        boolean z10;
        if (!view.isLaidOut()) {
            this.f6190b = y0.c(view, windowInsets);
            return d0.j(view, windowInsets);
        }
        y0 c10 = y0.c(view, windowInsets);
        u0 u0Var = c10.f6240a;
        if (this.f6190b == null) {
            WeakHashMap weakHashMap = w.f6235a;
            this.f6190b = s.a(view);
        }
        if (this.f6190b == null) {
            this.f6190b = c10;
            return d0.j(view, windowInsets);
        }
        a0 k10 = d0.k(view);
        if (k10 != null && Objects.equals((y0) k10.Q, c10)) {
            return d0.j(view, windowInsets);
        }
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        y0 y0Var = this.f6190b;
        int i10 = 1;
        while (i10 <= 512) {
            e5.b g5 = u0Var.g(i10);
            e5.b g10 = y0Var.f6240a.g(i10);
            int i11 = g5.f3067a;
            int i12 = g5.f3070d;
            int i13 = g5.f3069c;
            int i14 = g5.f3068b;
            int i15 = g10.f3067a;
            int i16 = g10.f3070d;
            int i17 = g10.f3069c;
            int i18 = g10.f3068b;
            if (i11 <= i15 && i14 <= i18 && i13 <= i17 && i12 <= i16) {
                iArr = iArr2;
                z3 = false;
            } else {
                iArr = iArr2;
                z3 = true;
            }
            if (i11 >= i15 && i14 >= i18 && i13 >= i17 && i12 >= i16) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z3 != z10) {
                if (z3) {
                    iArr[0] = iArr[0] | i10;
                } else {
                    iArr3[0] = iArr3[0] | i10;
                }
            }
            i10 <<= 1;
            iArr2 = iArr;
        }
        int i19 = iArr2[0];
        int i20 = iArr3[0];
        int i21 = i19 | i20;
        if (i21 == 0) {
            this.f6190b = c10;
            return d0.j(view, windowInsets);
        }
        y0 y0Var2 = this.f6190b;
        if ((i19 & 8) != 0) {
            interpolator = d0.e;
        } else if ((i20 & 8) != 0) {
            interpolator = d0.f6192f;
        } else if ((i19 & 519) != 0) {
            interpolator = d0.f6193g;
        } else if ((i20 & 519) != 0) {
            interpolator = d0.f6194h;
        } else {
            interpolator = null;
        }
        if ((i21 & 8) != 0) {
            j7 = 160;
        } else {
            j7 = 250;
        }
        h0 h0Var = new h0(i21, interpolator, j7);
        h0Var.f6203a.e(0.0f);
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(h0Var.f6203a.b());
        e5.b g11 = u0Var.g(i21);
        e5.b g12 = y0Var2.f6240a.g(i21);
        int min = Math.min(g11.f3067a, g12.f3067a);
        int i22 = g11.f3068b;
        int i23 = g12.f3068b;
        int min2 = Math.min(i22, i23);
        int i24 = g11.f3069c;
        int i25 = g12.f3069c;
        int min3 = Math.min(i24, i25);
        int i26 = g11.f3070d;
        int i27 = g12.f3070d;
        l0.a aVar = new l0.a(2, e5.b.c(min, min2, min3, Math.min(i26, i27)), e5.b.c(Math.max(g11.f3067a, g12.f3067a), Math.max(i22, i23), Math.max(i24, i25), Math.max(i26, i27)));
        d0.g(view, h0Var, c10, false);
        duration.addUpdateListener(new b0(h0Var, c10, y0Var2, i21, view));
        duration.addListener(new y(h0Var, view, 1));
        h hVar = new h(view, new l.d(view, h0Var, aVar, duration));
        view.getViewTreeObserver().addOnPreDrawListener(hVar);
        view.addOnAttachStateChangeListener(hVar);
        this.f6190b = c10;
        return d0.j(view, windowInsets);
    }
}
