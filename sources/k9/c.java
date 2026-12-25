package k9;

import d9.z;
import i9.p;
import i9.t;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater W = AtomicLongFieldUpdater.newUpdater(c.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater X = AtomicLongFieldUpdater.newUpdater(c.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater Y = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isTerminated$volatile");
    public static final t Z = new t("NOT_IN_STACK", 0);
    public final int P;
    public final int Q;
    public final long R;
    public final String S;
    public final f T;
    public final f U;
    public final p V;
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    /* JADX WARN: Type inference failed for: r4v3, types: [k9.f, i9.k] */
    /* JADX WARN: Type inference failed for: r4v4, types: [k9.f, i9.k] */
    public c(int i10, int i11, long j7, String str) {
        this.P = i10;
        this.Q = i11;
        this.R = j7;
        this.S = str;
        if (i10 >= 1) {
            if (i11 >= i10) {
                if (i11 <= 2097150) {
                    if (j7 > 0) {
                        this.T = new i9.k();
                        this.U = new i9.k();
                        this.V = new p((i10 + 1) * 2);
                        this.controlState$volatile = i10 << 42;
                        return;
                    }
                    throw new IllegalArgumentException(("Idle worker keep alive time " + j7 + " must be positive").toString());
                }
                throw new IllegalArgumentException(e2.a.h(i11, "Max pool size ", " should not exceed maximal supported number of threads 2097150").toString());
            }
            throw new IllegalArgumentException(e2.a.g(i11, i10, "Max pool size ", " should be greater than or equals to core pool size ").toString());
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Core pool size ", " should be at least 1").toString());
    }

    public static /* synthetic */ void g(c cVar, Runnable runnable, int i10) {
        boolean z3;
        if ((i10 & 4) != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        cVar.e(runnable, false, z3);
    }

    public final int c() {
        boolean z3;
        synchronized (this.V) {
            try {
                if (Y.get(this) == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = X;
                long j7 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j7 & 2097151);
                int i11 = i10 - ((int) ((j7 & 4398044413952L) >> 21));
                if (i11 < 0) {
                    i11 = 0;
                }
                if (i11 >= this.P) {
                    return 0;
                }
                if (i10 >= this.Q) {
                    return 0;
                }
                int i12 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i12 > 0 && this.V.b(i12) == null) {
                    a aVar = new a(this, i12);
                    this.V.c(i12, aVar);
                    if (i12 == ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                        int i13 = i11 + 1;
                        aVar.start();
                        return i13;
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
                throw new IllegalArgumentException("Failed requirement.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0088, code lost:
    
        if (r1 == null) goto L39;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = k9.c.Y
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof k9.a
            r3 = 0
            if (r1 == 0) goto L17
            k9.a r0 = (k9.a) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L23
            k9.c r1 = r0.W
            boolean r1 = s8.j.b(r1, r8)
            if (r1 == 0) goto L23
            goto L24
        L23:
            r0 = r3
        L24:
            i9.p r1 = r8.V
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = k9.c.X     // Catch: java.lang.Throwable -> Lc3
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lc3
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L78
            r1 = r2
        L36:
            i9.p r5 = r8.V
            java.lang.Object r5 = r5.b(r1)
            s8.j.c(r5)
            k9.a r5 = (k9.a) r5
            if (r5 == r0) goto L73
        L43:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L54
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L43
        L54:
            k9.m r5 = r5.P
            k9.f r6 = r8.U
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = k9.m.f5884b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            k9.i r7 = (k9.i) r7
            if (r7 == 0) goto L68
            r6.a(r7)
        L68:
            k9.i r7 = r5.b()
            if (r7 != 0) goto L6f
            goto L73
        L6f:
            r6.a(r7)
            goto L68
        L73:
            if (r1 == r4) goto L78
            int r1 = r1 + 1
            goto L36
        L78:
            k9.f r1 = r8.U
            r1.b()
            k9.f r1 = r8.T
            r1.b()
        L82:
            if (r0 == 0) goto L8a
            k9.i r1 = r0.a(r2)
            if (r1 != 0) goto Lb2
        L8a:
            k9.f r1 = r8.T
            java.lang.Object r1 = r1.d()
            k9.i r1 = (k9.i) r1
            if (r1 != 0) goto Lb2
            k9.f r1 = r8.U
            java.lang.Object r1 = r1.d()
            k9.i r1 = (k9.i) r1
            if (r1 != 0) goto Lb2
            if (r0 == 0) goto La5
            k9.b r1 = k9.b.T
            r0.h(r1)
        La5:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = k9.c.W
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = k9.c.X
            r0.set(r8, r1)
            return
        Lb2:
            r1.run()     // Catch: java.lang.Throwable -> Lb6
            goto L82
        Lb6:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L82
        Lc3:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: k9.c.close():void");
    }

    public final void e(Runnable runnable, boolean z3, boolean z10) {
        i jVar;
        long j7;
        a aVar;
        boolean a10;
        b bVar;
        k.f5883f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof i) {
            jVar = (i) runnable;
            jVar.P = nanoTime;
            jVar.Q = z3;
        } else {
            jVar = new j(runnable, nanoTime, z3);
        }
        boolean z11 = jVar.Q;
        AtomicLongFieldUpdater atomicLongFieldUpdater = X;
        if (z11) {
            j7 = atomicLongFieldUpdater.addAndGet(this, 2097152L);
        } else {
            j7 = 0;
        }
        Thread currentThread = Thread.currentThread();
        if (currentThread instanceof a) {
            aVar = (a) currentThread;
        } else {
            aVar = null;
        }
        if (aVar == null || !s8.j.b(aVar.W, this)) {
            aVar = null;
        }
        if (aVar != null && (bVar = aVar.R) != b.T && (jVar.Q || bVar != b.Q)) {
            aVar.V = true;
            m mVar = aVar.P;
            if (z10) {
                jVar = mVar.a(jVar);
            } else {
                mVar.getClass();
                i iVar = (i) m.f5884b.getAndSet(mVar, jVar);
                if (iVar == null) {
                    jVar = null;
                } else {
                    jVar = mVar.a(iVar);
                }
            }
        }
        if (jVar != null) {
            if (jVar.Q) {
                a10 = this.U.a(jVar);
            } else {
                a10 = this.T.a(jVar);
            }
            if (!a10) {
                throw new RejectedExecutionException(a1.a.p(new StringBuilder(), this.S, " was terminated"));
            }
        }
        if (z11) {
            if (!m() && !l(j7)) {
                m();
                return;
            }
            return;
        }
        if (m() || l(atomicLongFieldUpdater.get(this))) {
            return;
        }
        m();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        g(this, runnable, 6);
    }

    public final void j(a aVar, int i10, int i11) {
        while (true) {
            long j7 = W.get(this);
            int i12 = (int) (2097151 & j7);
            long j9 = (2097152 + j7) & (-2097152);
            if (i12 == i10) {
                if (i11 == 0) {
                    Object c10 = aVar.c();
                    while (true) {
                        if (c10 == Z) {
                            i12 = -1;
                            break;
                        }
                        if (c10 == null) {
                            i12 = 0;
                            break;
                        }
                        a aVar2 = (a) c10;
                        int b10 = aVar2.b();
                        if (b10 != 0) {
                            i12 = b10;
                            break;
                        }
                        c10 = aVar2.c();
                    }
                } else {
                    i12 = i11;
                }
            }
            if (i12 >= 0) {
                c cVar = this;
                if (W.compareAndSet(cVar, j7, i12 | j9)) {
                    return;
                } else {
                    this = cVar;
                }
            }
        }
    }

    public final boolean l(long j7) {
        int i10 = ((int) (2097151 & j7)) - ((int) ((j7 & 4398044413952L) >> 21));
        if (i10 < 0) {
            i10 = 0;
        }
        int i11 = this.P;
        if (i10 < i11) {
            int c10 = c();
            if (c10 == 1 && i11 > 1) {
                c();
            }
            if (c10 > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean m() {
        c cVar;
        t tVar;
        int i10;
        while (true) {
            long j7 = W.get(this);
            a aVar = (a) this.V.b((int) (2097151 & j7));
            if (aVar == null) {
                aVar = null;
                cVar = this;
            } else {
                long j9 = (2097152 + j7) & (-2097152);
                Object c10 = aVar.c();
                while (true) {
                    tVar = Z;
                    if (c10 == tVar) {
                        i10 = -1;
                        break;
                    }
                    if (c10 == null) {
                        i10 = 0;
                        break;
                    }
                    a aVar2 = (a) c10;
                    i10 = aVar2.b();
                    if (i10 != 0) {
                        break;
                    }
                    c10 = aVar2.c();
                    j7 = j7;
                }
                if (i10 >= 0) {
                    c cVar2 = this;
                    boolean compareAndSet = W.compareAndSet(cVar2, j7, i10 | j9);
                    cVar = cVar2;
                    if (compareAndSet) {
                        aVar.g(tVar);
                    }
                    this = cVar;
                } else {
                    continue;
                }
            }
            if (aVar == null) {
                return false;
            }
            if (a.X.compareAndSet(aVar, -1, 0)) {
                LockSupport.unpark(aVar);
                return true;
            }
            this = cVar;
        }
    }

    public final String toString() {
        int i10;
        ArrayList arrayList = new ArrayList();
        p pVar = this.V;
        int a10 = pVar.a();
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 1; i16 < a10; i16++) {
            a aVar = (a) pVar.b(i16);
            if (aVar != null) {
                m mVar = aVar.P;
                mVar.getClass();
                if (m.f5884b.get(mVar) != null) {
                    i10 = (m.f5885c.get(mVar) - m.f5886d.get(mVar)) + 1;
                } else {
                    i10 = m.f5885c.get(mVar) - m.f5886d.get(mVar);
                }
                int ordinal = aVar.R.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            if (ordinal != 3) {
                                if (ordinal == 4) {
                                    i15++;
                                } else {
                                    throw new RuntimeException();
                                }
                            } else {
                                i14++;
                                if (i10 > 0) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(i10);
                                    sb2.append('d');
                                    arrayList.add(sb2.toString());
                                }
                            }
                        } else {
                            i13++;
                        }
                    } else {
                        i12++;
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i10);
                        sb3.append('b');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    i11++;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(i10);
                    sb4.append('c');
                    arrayList.add(sb4.toString());
                }
            }
        }
        long j7 = X.get(this);
        StringBuilder sb5 = new StringBuilder();
        sb5.append(this.S);
        sb5.append('@');
        sb5.append(z.k(this));
        sb5.append("[Pool Size {core = ");
        int i17 = this.P;
        sb5.append(i17);
        sb5.append(", max = ");
        sb5.append(this.Q);
        sb5.append("}, Worker States {CPU = ");
        sb5.append(i11);
        sb5.append(", blocking = ");
        sb5.append(i12);
        sb5.append(", parked = ");
        sb5.append(i13);
        sb5.append(", dormant = ");
        sb5.append(i14);
        sb5.append(", terminated = ");
        sb5.append(i15);
        sb5.append("}, running workers queues = ");
        sb5.append(arrayList);
        sb5.append(", global CPU queue size = ");
        sb5.append(this.T.c());
        sb5.append(", global blocking queue size = ");
        sb5.append(this.U.c());
        sb5.append(", Control State {created workers= ");
        sb5.append((int) (2097151 & j7));
        sb5.append(", blocking tasks = ");
        sb5.append((int) ((4398044413952L & j7) >> 21));
        sb5.append(", CPUs acquired = ");
        sb5.append(i17 - ((int) ((j7 & 9223367638808264704L) >> 42)));
        sb5.append("}]");
        return sb5.toString();
    }
}
