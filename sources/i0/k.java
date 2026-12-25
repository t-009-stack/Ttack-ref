package i0;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class k implements q6.a {
    public static final k R = new k(0, null);
    public final /* synthetic */ int P;
    public final Object Q;

    public /* synthetic */ k(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // q6.a
    public final void a(Runnable runnable, Executor executor) {
        executor.getClass();
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            f2.c.v("ImmediateFuture", "Experienced RuntimeException while attempting to notify " + runnable + " on Executor " + executor, e);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        switch (this.P) {
            case 0:
                return this.Q;
            default:
                throw new ExecutionException((Throwable) this.Q);
        }
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return true;
    }

    public final String toString() {
        switch (this.P) {
            case 0:
                return super.toString() + "[status=SUCCESS, result=[" + this.Q + "]]";
            default:
                return super.toString() + "[status=FAILURE, cause=[" + ((Throwable) this.Q) + "]]";
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) {
        timeUnit.getClass();
        return get();
    }
}
