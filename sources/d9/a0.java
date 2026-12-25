package d9;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 extends s0 implements Runnable {
    public static final a0 Y;
    public static final long Z;
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX WARN: Type inference failed for: r0v0, types: [d9.a0, d9.t, d9.t0] */
    static {
        Long l10;
        ?? tVar = new t();
        Y = tVar;
        tVar.P(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l10 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l10 = 1000L;
        }
        Z = timeUnit.toNanos(l10.longValue());
    }

    @Override // d9.s0, d9.e0
    public final l0 E(long j7, v1 v1Var, h8.h hVar) {
        long j9 = 0;
        if (j7 > 0) {
            if (j7 >= 9223372036854L) {
                j9 = Long.MAX_VALUE;
            } else {
                j9 = 1000000 * j7;
            }
        }
        if (j9 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            p0 p0Var = new p0(j9 + nanoTime, v1Var);
            X(nanoTime, p0Var);
            return p0Var;
        }
        return m1.P;
    }

    @Override // d9.t0
    public final Thread O() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(Y.getClass().getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
            return thread;
        }
        return thread2;
    }

    @Override // d9.t0
    public final void S(long j7, q0 q0Var) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // d9.s0
    public final void T(Runnable runnable) {
        if (debugStatus != 4) {
            super.T(runnable);
            return;
        }
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    public final synchronized void Y() {
        boolean z3;
        int i10 = debugStatus;
        if (i10 != 2 && i10 != 3) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z3) {
            return;
        }
        debugStatus = 3;
        s0.V.set(this, null);
        s0.W.set(this, null);
        notifyAll();
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        boolean z10;
        boolean W;
        t1.f2970a.set(this);
        try {
            synchronized (this) {
                int i10 = debugStatus;
                if (i10 != 2 && i10 != 3) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (z3) {
                    if (!W) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j7 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long Q = Q();
                    if (Q == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j7 == Long.MAX_VALUE) {
                            j7 = Z + nanoTime;
                        }
                        long j9 = j7 - nanoTime;
                        if (j9 <= 0) {
                            _thread = null;
                            Y();
                            if (!W()) {
                                O();
                                return;
                            }
                            return;
                        }
                        if (Q > j9) {
                            Q = j9;
                        }
                    } else {
                        j7 = Long.MAX_VALUE;
                    }
                    if (Q > 0) {
                        int i11 = debugStatus;
                        if (i11 != 2 && i11 != 3) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            _thread = null;
                            Y();
                            if (!W()) {
                                O();
                                return;
                            }
                            return;
                        }
                        LockSupport.parkNanos(this, Q);
                    }
                }
            }
        } finally {
            _thread = null;
            Y();
            if (!W()) {
                O();
            }
        }
    }

    @Override // d9.s0, d9.t0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // d9.t
    public final String toString() {
        return "DefaultExecutor";
    }
}
