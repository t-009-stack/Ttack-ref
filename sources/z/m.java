package z;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements Executor {
    public static final h0.h R = new h0.h(2);
    public final Object P = new Object();
    public ThreadPoolExecutor Q;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.concurrent.RejectedExecutionHandler, java.lang.Object] */
    public m() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), R);
        threadPoolExecutor.setRejectedExecutionHandler(new Object());
        this.Q = threadPoolExecutor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.concurrent.RejectedExecutionHandler, java.lang.Object] */
    public final void a(s.m mVar) {
        ThreadPoolExecutor threadPoolExecutor;
        mVar.getClass();
        synchronized (this.P) {
            try {
                if (this.Q.isShutdown()) {
                    ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), R);
                    threadPoolExecutor2.setRejectedExecutionHandler(new Object());
                    this.Q = threadPoolExecutor2;
                }
                threadPoolExecutor = this.Q;
            } catch (Throwable th) {
                throw th;
            }
        }
        int max = Math.max(1, mVar.a().size());
        threadPoolExecutor.setMaximumPoolSize(max);
        threadPoolExecutor.setCorePoolSize(max);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.P) {
            this.Q.execute(runnable);
        }
    }
}
