package d9;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a1 extends e1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater U = AtomicIntegerFieldUpdater.newUpdater(a1.class, "_invoked$volatile");
    public final r8.c T;
    private volatile /* synthetic */ int _invoked$volatile;

    public a1(r8.c cVar) {
        this.T = cVar;
    }

    @Override // d9.e1
    public final boolean k() {
        return true;
    }

    @Override // d9.e1
    public final void l(Throwable th) {
        if (U.compareAndSet(this, 0, 1)) {
            this.T.g(th);
        }
    }
}
