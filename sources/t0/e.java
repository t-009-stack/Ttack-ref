package t0;

import androidx.lifecycle.d0;
import androidx.lifecycle.n;
import androidx.lifecycle.s;
import androidx.lifecycle.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements s {
    public final f P;
    public final t Q;

    public e(t tVar, f fVar) {
        this.Q = tVar;
        this.P = fVar;
    }

    @d0(n.ON_DESTROY)
    public void onDestroy(t tVar) {
        this.P.k(tVar);
    }

    @d0(n.ON_START)
    public void onStart(t tVar) {
        this.P.f(tVar);
    }

    @d0(n.ON_STOP)
    public void onStop(t tVar) {
        this.P.g(tVar);
    }
}
