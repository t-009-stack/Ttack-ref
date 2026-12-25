package l5;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 {

    /* renamed from: b, reason: collision with root package name */
    public static final y0 f6239b;

    /* renamed from: a, reason: collision with root package name */
    public final u0 f6240a;

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            f6239b = t0.f6232s;
        } else if (i10 >= 30) {
            f6239b = r0.f6231r;
        } else {
            f6239b = u0.f6233b;
        }
    }

    public y0(WindowInsets windowInsets) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            this.f6240a = new t0(this, windowInsets);
            return;
        }
        if (i10 >= 31) {
            this.f6240a = new s0(this, windowInsets);
        } else if (i10 >= 30) {
            this.f6240a = new r0(this, windowInsets);
        } else {
            this.f6240a = new q0(this, windowInsets);
        }
    }

    public static e5.b a(e5.b bVar, int i10, int i11, int i12, int i13) {
        int max = Math.max(0, bVar.f3067a - i10);
        int max2 = Math.max(0, bVar.f3068b - i11);
        int max3 = Math.max(0, bVar.f3069c - i12);
        int max4 = Math.max(0, bVar.f3070d - i13);
        if (max == i10 && max2 == i11 && max3 == i12 && max4 == i13) {
            return bVar;
        }
        return e5.b.c(max, max2, max3, max4);
    }

    public static y0 c(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        y0 y0Var = new y0(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = w.f6235a;
            y0 a10 = s.a(view);
            u0 u0Var = y0Var.f6240a;
            u0Var.t(a10);
            u0Var.d(view.getRootView());
            u0Var.u(view.getWindowSystemUiVisibility());
        }
        return y0Var;
    }

    public final WindowInsets b() {
        u0 u0Var = this.f6240a;
        if (u0Var instanceof n0) {
            return ((n0) u0Var).f6215c;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        return Objects.equals(this.f6240a, ((y0) obj).f6240a);
    }

    public final int hashCode() {
        u0 u0Var = this.f6240a;
        if (u0Var == null) {
            return 0;
        }
        return u0Var.hashCode();
    }

    public y0(y0 y0Var) {
        if (y0Var != null) {
            u0 u0Var = y0Var.f6240a;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34 && (u0Var instanceof t0)) {
                this.f6240a = new t0(this, (t0) u0Var);
            } else if (i10 >= 31 && (u0Var instanceof s0)) {
                this.f6240a = new s0(this, (s0) u0Var);
            } else if (i10 >= 30 && (u0Var instanceof r0)) {
                this.f6240a = new r0(this, (r0) u0Var);
            } else if (u0Var instanceof q0) {
                this.f6240a = new q0(this, (q0) u0Var);
            } else if (u0Var instanceof p0) {
                this.f6240a = new p0(this, (p0) u0Var);
            } else if (u0Var instanceof o0) {
                this.f6240a = new o0(this, (o0) u0Var);
            } else if (u0Var instanceof n0) {
                this.f6240a = new n0(this, (n0) u0Var);
            } else {
                this.f6240a = new u0(this);
            }
            u0Var.e(this);
            return;
        }
        this.f6240a = new u0(this);
    }
}
