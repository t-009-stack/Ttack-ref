package b;

import android.window.OnBackInvokedDispatcher;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d implements androidx.lifecycle.r {
    public final /* synthetic */ b0 P;
    public final /* synthetic */ l Q;

    public /* synthetic */ d(b0 b0Var, l lVar) {
        this.P = b0Var;
        this.Q = lVar;
    }

    @Override // androidx.lifecycle.r
    public final void g(androidx.lifecycle.t tVar, androidx.lifecycle.n nVar) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (nVar == androidx.lifecycle.n.ON_CREATE) {
            onBackInvokedDispatcher = this.Q.getOnBackInvokedDispatcher();
            s8.j.e("getOnBackInvokedDispatcher(...)", onBackInvokedDispatcher);
            this.P.c(onBackInvokedDispatcher);
        }
    }
}
