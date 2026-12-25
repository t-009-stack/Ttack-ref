package a8;

import com.github.luben.zstd.BuildConfig;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f235a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f236b;

    public n0(int i10) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f235a = new CopyOnWriteArraySet();
                return;
            default:
                final String str = "mesh";
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: a8.k0
                    @Override // java.util.concurrent.ThreadFactory
                    public final Thread newThread(Runnable runnable) {
                        String str2 = str;
                        n0 n0Var = this;
                        Thread thread = new Thread(runnable, str2);
                        thread.setDaemon(true);
                        n0Var.f236b = thread;
                        return thread;
                    }
                });
                scheduledThreadPoolExecutor.setExecuteExistingDelayedTasksAfterShutdownPolicy(false);
                scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
                this.f235a = scheduledThreadPoolExecutor;
                return;
        }
    }

    public void a(long j7, r8.a aVar) {
        try {
            ((ScheduledThreadPoolExecutor) this.f235a).schedule(new l0(0, aVar), j7, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException unused) {
        }
    }

    public void b(r8.a aVar) {
        try {
            ((ScheduledThreadPoolExecutor) this.f235a).execute(new l0(0, aVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    public Object c(final r8.a aVar) {
        if (Thread.currentThread() == ((Thread) this.f236b)) {
            return aVar.a();
        }
        try {
            return ((ScheduledThreadPoolExecutor) this.f235a).submit(new Callable() { // from class: a8.m0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return r8.a.this.a();
                }
            }).get();
        } catch (CancellationException | RejectedExecutionException unused) {
            return null;
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            throw cause;
        }
    }
}
