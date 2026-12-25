package d9;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 extends u0 implements e0 {
    public final ExecutorService R;

    public v0(ExecutorService executorService) {
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor;
        Method method;
        this.R = executorService;
        Method method2 = i9.a.f4861a;
        try {
            if (executorService instanceof ScheduledThreadPoolExecutor) {
                scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) executorService;
            } else {
                scheduledThreadPoolExecutor = null;
            }
            if (scheduledThreadPoolExecutor != null && (method = i9.a.f4861a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // d9.e0
    public final l0 E(long j7, v1 v1Var, h8.h hVar) {
        ScheduledExecutorService scheduledExecutorService;
        ExecutorService executorService = this.R;
        ScheduledFuture<?> scheduledFuture = null;
        if (executorService instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executorService;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(v1Var, j7, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                b1 b1Var = (b1) hVar.C(u.Q);
                if (b1Var != null) {
                    b1Var.e(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            return new k0(scheduledFuture);
        }
        return a0.Y.E(j7, v1Var, hVar);
    }

    @Override // d9.t
    public final void I(h8.h hVar, Runnable runnable) {
        try {
            this.R.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            b1 b1Var = (b1) hVar.C(u.Q);
            if (b1Var != null) {
                b1Var.e(cancellationException);
            }
            k9.e eVar = j0.f2961a;
            k9.d.R.I(hVar, runnable);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ExecutorService executorService = this.R;
        if (executorService == null) {
            executorService = null;
        }
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof v0) && ((v0) obj).R == this.R) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return System.identityHashCode(this.R);
    }

    @Override // d9.t
    public final String toString() {
        return this.R.toString();
    }

    @Override // d9.e0
    public final void z(long j7, k kVar) {
        ScheduledExecutorService scheduledExecutorService;
        ExecutorService executorService = this.R;
        ScheduledFuture<?> scheduledFuture = null;
        if (executorService instanceof ScheduledExecutorService) {
            scheduledExecutorService = (ScheduledExecutorService) executorService;
        } else {
            scheduledExecutorService = null;
        }
        if (scheduledExecutorService != null) {
            i0.h hVar = new i0.h(1, this, kVar);
            h8.h hVar2 = kVar.T;
            try {
                scheduledFuture = scheduledExecutorService.schedule(hVar, j7, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                b1 b1Var = (b1) hVar2.C(u.Q);
                if (b1Var != null) {
                    b1Var.e(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            kVar.x(new h(0, scheduledFuture));
        } else {
            a0.Y.z(j7, kVar);
        }
    }
}
