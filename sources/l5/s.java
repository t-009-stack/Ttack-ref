package l5;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class s {
    public static y0 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        y0 c10 = y0.c(null, rootWindowInsets);
        u0 u0Var = c10.f6240a;
        u0Var.t(c10);
        u0Var.d(view.getRootView());
        return c10;
    }
}
