package h0;

import androidx.lifecycle.x;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k implements Executor {
    public final Executor Q;
    public final ArrayDeque P = new ArrayDeque();
    public final x R = new x(3, this);
    public int S = 1;
    public long T = 0;

    public k(Executor executor) {
        executor.getClass();
        this.Q = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.P) {
            int i10 = this.S;
            if (i10 != 4 && i10 != 3) {
                long j7 = this.T;
                x xVar = new x(2, runnable);
                this.P.add(xVar);
                this.S = 2;
                try {
                    this.Q.execute(this.R);
                    if (this.S == 2) {
                        synchronized (this.P) {
                            try {
                                if (this.T == j7 && this.S == 2) {
                                    this.S = 3;
                                }
                            } finally {
                            }
                        }
                        return;
                    }
                    return;
                } catch (Error | RuntimeException e) {
                    synchronized (this.P) {
                        try {
                            int i11 = this.S;
                            boolean z3 = true;
                            if ((i11 != 1 && i11 != 2) || !this.P.removeLastOccurrence(xVar)) {
                                z3 = false;
                            }
                            if ((e instanceof RejectedExecutionException) && !z3) {
                                return;
                            } else {
                                throw e;
                            }
                        } finally {
                        }
                    }
                }
            }
            this.P.add(runnable);
        }
    }
}
