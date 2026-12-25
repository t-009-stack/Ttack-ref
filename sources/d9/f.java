package d9;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends a {
    public final Thread S;
    public final t0 T;

    public f(h8.h hVar, Thread thread, t0 t0Var) {
        super(hVar, true);
        this.S = thread;
        this.T = t0Var;
    }

    @Override // d9.i1
    public final void s(Object obj) {
        Thread currentThread = Thread.currentThread();
        Thread thread = this.S;
        if (!s8.j.b(currentThread, thread)) {
            LockSupport.unpark(thread);
        }
    }
}
