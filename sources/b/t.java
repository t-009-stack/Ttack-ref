package b;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import l5.a1;
import l5.z0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends s {
    @Override // b.r, b.p
    public void a(e0 e0Var, e0 e0Var2, Window window, View view, boolean z3, boolean z10) {
        f2.g z0Var;
        s8.j.f("statusBarStyle", e0Var);
        s8.j.f("navigationBarStyle", e0Var2);
        s8.j.f("window", window);
        s8.j.f("view", view);
        f2.e.O(window, false);
        WindowManager.LayoutParams attributes = window.getAttributes();
        if ((attributes.flags & 256) != 0 || attributes.width != -2 || attributes.height != -2) {
            window.setStatusBarColor(0);
            window.setNavigationBarColor(0);
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.addView(new o5.d(viewGroup.getContext(), z.c.K(new o5.a(2, 0), new o5.a(1, 0), new o5.a(4, 0), new o5.a(8, 0))));
        }
        window.setNavigationBarContrastEnforced(true);
        h3.c cVar = new h3.c(view);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 35) {
            z0Var = new a1(window, cVar);
        } else if (i10 >= 30) {
            z0Var = new a1(window, cVar);
        } else {
            z0Var = new z0(window, cVar);
        }
        z0Var.S(!z3);
        z0Var.R(!z10);
    }
}
