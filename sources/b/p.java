package b;

import android.os.Build;
import android.view.View;
import android.view.Window;
import l5.a1;
import l5.z0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class p {
    public void a(e0 e0Var, e0 e0Var2, Window window, View view, boolean z3, boolean z10) {
        int i10;
        int i11;
        f2.g z0Var;
        s8.j.f("statusBarStyle", e0Var);
        s8.j.f("navigationBarStyle", e0Var2);
        s8.j.f("window", window);
        s8.j.f("view", view);
        f2.e.O(window, false);
        if (z3) {
            i10 = e0Var.f526b;
        } else {
            i10 = e0Var.f525a;
        }
        window.setStatusBarColor(i10);
        if (z10) {
            i11 = e0Var2.f526b;
        } else {
            i11 = e0Var2.f525a;
        }
        window.setNavigationBarColor(i11);
        h3.c cVar = new h3.c(view);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 35) {
            z0Var = new a1(window, cVar);
        } else if (i12 >= 30) {
            z0Var = new a1(window, cVar);
        } else {
            z0Var = new z0(window, cVar);
        }
        z0Var.S(!z3);
        z0Var.R(!z10);
    }
}
