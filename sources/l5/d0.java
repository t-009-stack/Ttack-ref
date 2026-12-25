package l5;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.PathInterpolator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 extends g0 {
    public static final PathInterpolator e = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    /* renamed from: f, reason: collision with root package name */
    public static final w5.a f6192f = new w5.a(w5.a.f9193c);

    /* renamed from: g, reason: collision with root package name */
    public static final DecelerateInterpolator f6193g = new DecelerateInterpolator(1.5f);

    /* renamed from: h, reason: collision with root package name */
    public static final AccelerateInterpolator f6194h = new AccelerateInterpolator(1.5f);

    public static void f(View view, h0 h0Var) {
        a0 k10 = k(view);
        if (k10 != null) {
            k10.b(h0Var);
            if (k10.P == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                f(viewGroup.getChildAt(i10), h0Var);
            }
        }
    }

    public static void g(View view, h0 h0Var, y0 y0Var, boolean z3) {
        a0 k10 = k(view);
        if (k10 != null) {
            k10.Q = y0Var;
            if (!z3) {
                k10.c(h0Var);
                if (k10.P == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                g(viewGroup.getChildAt(i10), h0Var, y0Var, z3);
            }
        }
    }

    public static void h(View view, y0 y0Var, List list) {
        a0 k10 = k(view);
        if (k10 != null) {
            y0Var = k10.d(y0Var, list);
            if (k10.P == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                h(viewGroup.getChildAt(i10), y0Var, list);
            }
        }
    }

    public static void i(View view, h0 h0Var, l0.a aVar) {
        a0 k10 = k(view);
        if (k10 != null) {
            k10.e(h0Var, aVar);
            if (k10.P == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                i(viewGroup.getChildAt(i10), h0Var, aVar);
            }
        }
    }

    public static WindowInsets j(View view, WindowInsets windowInsets) {
        if (view.getTag(2131296454) != null) {
            return windowInsets;
        }
        return view.onApplyWindowInsets(windowInsets);
    }

    public static a0 k(View view) {
        Object tag = view.getTag(2131296463);
        if (tag instanceof c0) {
            return ((c0) tag).f6189a;
        }
        return null;
    }
}
