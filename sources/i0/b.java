package i0;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends d implements Runnable {
    public a R;
    public final LinkedBlockingQueue S = new LinkedBlockingQueue(1);
    public final CountDownLatch T = new CountDownLatch(1);
    public q6.a U;
    public volatile q6.a V;

    public b(a aVar, q6.a aVar2) {
        this.R = aVar;
        aVar2.getClass();
        this.U = aVar2;
    }

    public static Object c(LinkedBlockingQueue linkedBlockingQueue) {
        Object take;
        boolean z3 = false;
        while (true) {
            try {
                take = linkedBlockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z3 = true;
            } catch (Throwable th) {
                if (z3) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z3) {
            Thread.currentThread().interrupt();
        }
        return take;
    }

    @Override // i0.d, java.util.concurrent.Future
    public final boolean cancel(boolean z3) {
        boolean z10 = false;
        if (!this.P.cancel(z3)) {
            return false;
        }
        while (true) {
            try {
                this.S.put(Boolean.valueOf(z3));
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        q6.a aVar = this.U;
        if (aVar != null) {
            aVar.cancel(z3);
        }
        q6.a aVar2 = this.V;
        if (aVar2 != null) {
            aVar2.cancel(z3);
        }
        return true;
    }

    @Override // i0.d, java.util.concurrent.Future
    public final Object get() {
        if (!this.P.isDone()) {
            q6.a aVar = this.U;
            if (aVar != null) {
                aVar.get();
            }
            this.T.await();
            q6.a aVar2 = this.V;
            if (aVar2 != null) {
                aVar2.get();
            }
        }
        return this.P.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, i0.b, i0.d] */
    /* JADX WARN: Type inference failed for: r5v1, types: [i0.b] */
    /* JADX WARN: Type inference failed for: r5v3, types: [i0.d] */
    /* JADX WARN: Type inference failed for: r5v6, types: [i0.d] */
    /* JADX WARN: Type inference failed for: r5v7, types: [i0.d] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.util.concurrent.CountDownLatch] */
    @Override // java.lang.Runnable
    public final void run() {
        b bVar;
        try {
            try {
                try {
                    try {
                        try {
                            q6.a mo0apply = this.R.mo0apply(i.b(this.U));
                            this.V = mo0apply;
                            if (this.P.isCancelled()) {
                                mo0apply.cancel(((Boolean) c(this.S)).booleanValue());
                                this.V = null;
                            } else {
                                mo0apply.a(new h(2, this, mo0apply, false), f2.g.w());
                            }
                        } catch (Exception e) {
                            z4.i iVar = this.Q;
                            bVar = this;
                            if (iVar != null) {
                                iVar.b(e);
                                bVar = this;
                            }
                        }
                    } catch (Error e10) {
                        z4.i iVar2 = this.Q;
                        bVar = this;
                        if (iVar2 != null) {
                            iVar2.b(e10);
                            bVar = this;
                        }
                    }
                } finally {
                    this.R = null;
                    this.U = null;
                    this.T.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e11) {
                Throwable cause = e11.getCause();
                z4.i iVar3 = this.Q;
                if (iVar3 != null) {
                    iVar3.b(cause);
                }
            }
        } catch (UndeclaredThrowableException e12) {
            Throwable cause2 = e12.getCause();
            z4.i iVar4 = this.Q;
            bVar = this;
            if (iVar4 != null) {
                iVar4.b(cause2);
                bVar = this;
            }
        }
    }

    @Override // i0.d, java.util.concurrent.Future
    public final Object get(long j7, TimeUnit timeUnit) {
        if (!this.P.isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j7 = timeUnit2.convert(j7, timeUnit);
                timeUnit = timeUnit2;
            }
            q6.a aVar = this.U;
            if (aVar != null) {
                long nanoTime = System.nanoTime();
                aVar.get(j7, timeUnit);
                j7 -= Math.max(0L, System.nanoTime() - nanoTime);
            }
            long nanoTime2 = System.nanoTime();
            if (this.T.await(j7, timeUnit)) {
                j7 -= Math.max(0L, System.nanoTime() - nanoTime2);
                q6.a aVar2 = this.V;
                if (aVar2 != null) {
                    aVar2.get(j7, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return this.P.get(j7, timeUnit);
    }
}
