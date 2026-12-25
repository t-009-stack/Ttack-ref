package i0;

import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class d implements q6.a {
    public final q6.a P;
    public z4.i Q;

    public d(q6.a aVar) {
        aVar.getClass();
        this.P = aVar;
    }

    public static d b(q6.a aVar) {
        if (aVar instanceof d) {
            return (d) aVar;
        }
        return new d(aVar);
    }

    @Override // q6.a
    public final void a(Runnable runnable, Executor executor) {
        this.P.a(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z3) {
        return this.P.cancel(z3);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.P.get();
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.P.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.P.isDone();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j7, TimeUnit timeUnit) {
        return this.P.get(j7, timeUnit);
    }

    public d() {
        this.P = f2.a.o(new h3.c(1, this));
    }
}
