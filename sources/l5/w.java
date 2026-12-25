package l5;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class w {

    /* renamed from: a, reason: collision with root package name */
    public static WeakHashMap f6235a;

    static {
        new WeakHashMap();
    }

    public static void a(View view, int i10) {
        int i11;
        if (i10 == -1) {
            i11 = -1;
        } else {
            int i12 = Build.VERSION.SDK_INT;
            i11 = 6;
            if (i12 < 34) {
                switch (i10) {
                    case 21:
                    case 23:
                    case 26:
                        i10 = 6;
                        break;
                    case 22:
                    case 24:
                    case 27:
                        i10 = 4;
                        break;
                    case 25:
                        i10 = 0;
                        break;
                }
            }
            if (i12 < 30) {
                if (i10 != 12) {
                    if (i10 != 13) {
                        if (i10 != 16) {
                            if (i10 == 17) {
                                i11 = 0;
                            }
                        }
                    }
                }
                i11 = 1;
            }
            i11 = i10;
        }
        if (i11 == -1) {
            return;
        }
        view.performHapticFeedback(i11);
    }

    public static void b(ViewGroup viewGroup, b bVar) {
        a aVar;
        if (bVar == null && (u.a(viewGroup) instanceof a)) {
            bVar = new b();
        }
        if (viewGroup.getImportantForAccessibility() == 0) {
            viewGroup.setImportantForAccessibility(1);
        }
        if (bVar == null) {
            aVar = null;
        } else {
            aVar = bVar.Q;
        }
        viewGroup.setAccessibilityDelegate(aVar);
    }

    public static void c(View view, a0 a0Var) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = null;
        e0 e0Var = null;
        if (Build.VERSION.SDK_INT >= 30) {
            if (a0Var != null) {
                e0Var = new e0(a0Var);
            }
            view.setWindowInsetsAnimationCallback(e0Var);
            return;
        }
        PathInterpolator pathInterpolator = d0.e;
        if (a0Var != null) {
            onApplyWindowInsetsListener = new c0(view, a0Var);
        }
        view.setTag(2131296463, onApplyWindowInsetsListener);
        if (view.getTag(2131296453) == null && view.getTag(2131296454) == null) {
            view.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener);
        }
    }
}
