package z4;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements q6.a {
    public final WeakReference P;
    public final k Q = new k(this);

    public l(i iVar) {
        this.P = new WeakReference(iVar);
    }

    @Override // q6.a
    public final void a(Runnable runnable, Executor executor) {
        this.Q.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        i iVar = (i) this.P.get();
        boolean cancel = this.Q.cancel(z3);
        if (cancel && iVar != null) {
            iVar.f10610a = null;
            iVar.f10611b = null;
            iVar.f10612c.j(null);
        }
        return cancel;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.Q.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.Q.P instanceof a;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.Q.isDone();
    }

    public final String toString() {
        return this.Q.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) {
        return this.Q.get(j7, timeUnit);
    }
}
