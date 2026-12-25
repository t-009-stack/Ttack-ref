package l5;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m extends h3.c {
    public View R;

    /* JADX WARN: Type inference failed for: r3v0, types: [l5.l] */
    @Override // h3.c
    public final void m() {
        WindowInsetsController windowInsetsController;
        int ime;
        View view = this.R;
        if (view != null) {
            windowInsetsController = view.getWindowInsetsController();
        } else {
            windowInsetsController = null;
        }
        if (windowInsetsController != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ?? r32 = new WindowInsetsController.OnControllableInsetsChangedListener() { // from class: l5.l
                @Override // android.view.WindowInsetsController.OnControllableInsetsChangedListener
                public final void onControllableInsetsChanged(WindowInsetsController windowInsetsController2, int i10) {
                    boolean z3;
                    AtomicBoolean atomicBoolean2 = atomicBoolean;
                    if ((i10 & 8) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    atomicBoolean2.set(z3);
                }
            };
            windowInsetsController.addOnControllableInsetsChangedListener(r32);
            if (!atomicBoolean.get() && view != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(r32);
            ime = WindowInsets.Type.ime();
            windowInsetsController.hide(ime);
            return;
        }
        super.m();
    }

    @Override // h3.c
    public final void w() {
        WindowInsetsController windowInsetsController;
        int ime;
        View view = this.R;
        if (view != null && Build.VERSION.SDK_INT < 33) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
        }
        if (view != null) {
            windowInsetsController = view.getWindowInsetsController();
        } else {
            windowInsetsController = null;
        }
        if (windowInsetsController != null) {
            ime = WindowInsets.Type.ime();
            windowInsetsController.show(ime);
        }
        super.w();
    }
}
