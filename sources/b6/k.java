package b6;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends f {

    /* renamed from: c, reason: collision with root package name */
    public final OnBackInvokedDispatcher f851c;

    /* renamed from: d, reason: collision with root package name */
    public final int f852d;
    public final OnBackInvokedCallback e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f853f;

    public k(OnBackInvokedDispatcher onBackInvokedDispatcher, int i10) {
        OnBackInvokedCallback mVar;
        this.f851c = onBackInvokedDispatcher;
        this.f852d = i10;
        if (Build.VERSION.SDK_INT == 33) {
            mVar = new l(0, this);
        } else {
            mVar = new m(this);
        }
        this.e = mVar;
    }

    @Override // b6.f
    public final void b(boolean z3) {
        if (z3 && !this.f853f) {
            this.f851c.registerOnBackInvokedCallback(this.f852d, this.e);
            this.f853f = true;
        } else if (!z3 && this.f853f) {
            this.f851c.unregisterOnBackInvokedCallback(this.e);
            this.f853f = false;
        }
    }
}
