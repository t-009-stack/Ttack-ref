package y3;

import android.view.Choreographer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 implements Choreographer.FrameCallback {
    public final /* synthetic */ d9.k P;
    public final /* synthetic */ r8.c Q;

    public q0(d9.k kVar, k2.e eVar, r8.c cVar) {
        this.P = kVar;
        this.Q = cVar;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j7) {
        Object d10;
        try {
            d10 = this.Q.g(Long.valueOf(j7));
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        this.P.q(d10);
    }
}
