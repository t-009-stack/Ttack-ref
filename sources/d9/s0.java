package d9;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class s0 extends t0 implements e0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater V = AtomicReferenceFieldUpdater.newUpdater(s0.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(s0.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater X = AtomicIntegerFieldUpdater.newUpdater(s0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    public l0 E(long j7, v1 v1Var, h8.h hVar) {
        return b0.f2955a.E(j7, v1Var, hVar);
    }

    @Override // d9.t
    public final void I(h8.h hVar, Runnable runnable) {
        T(runnable);
    }

    @Override // d9.t0
    public final long Q() {
        q0 q0Var;
        Runnable runnable;
        long j7;
        i9.t tVar = z.f2973c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
        if (!R()) {
            U();
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                q0Var = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof i9.m) {
                    i9.m mVar = (i9.m) obj;
                    Object d10 = mVar.d();
                    if (d10 != i9.m.f4874g) {
                        runnable = (Runnable) d10;
                        break;
                    }
                    i9.m c10 = mVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c10) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else {
                    if (obj == tVar) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    runnable = (Runnable) obj;
                    break loop0;
                }
            }
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            d8.k kVar = this.T;
            if (kVar == null || kVar.isEmpty()) {
                j7 = Long.MAX_VALUE;
            } else {
                j7 = 0;
            }
            if (j7 != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof i9.m) {
                        long j9 = i9.m.f4873f.get((i9.m) obj2);
                        if (((int) (1073741823 & j9)) != ((int) ((j9 & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == tVar) {
                        return Long.MAX_VALUE;
                    }
                }
                r0 r0Var = (r0) W.get(this);
                if (r0Var != null) {
                    synchronized (r0Var) {
                        q0[] q0VarArr = r0Var.f4886a;
                        if (q0VarArr != null) {
                            q0Var = q0VarArr[0];
                        }
                    }
                    if (q0Var != null) {
                        long nanoTime = q0Var.P - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    public void T(Runnable runnable) {
        U();
        if (V(runnable)) {
            Thread O = O();
            if (Thread.currentThread() != O) {
                LockSupport.unpark(O);
                return;
            }
            return;
        }
        a0.Y.T(runnable);
    }

    public final void U() {
        q0 q0Var;
        q0 q0Var2;
        boolean z3;
        r0 r0Var = (r0) W.get(this);
        if (r0Var == null || i9.v.f4885b.get(r0Var) == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (r0Var) {
                try {
                    q0[] q0VarArr = r0Var.f4886a;
                    q0Var = null;
                    if (q0VarArr != null) {
                        q0Var2 = q0VarArr[0];
                    } else {
                        q0Var2 = null;
                    }
                    if (q0Var2 != null) {
                        if (nanoTime - q0Var2.P >= 0) {
                            z3 = V(q0Var2);
                        } else {
                            z3 = false;
                        }
                        if (z3) {
                            q0Var = r0Var.b(0);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (q0Var != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean V(java.lang.Runnable r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = d9.s0.V
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = d9.s0.X
            int r2 = r2.get(r5)
            r3 = 1
            if (r2 != r3) goto L10
            goto L4a
        L10:
            if (r1 != 0) goto L21
        L12:
            r1 = 0
            boolean r1 = r0.compareAndSet(r5, r1, r6)
            if (r1 == 0) goto L1a
            goto L62
        L1a:
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto L12
            goto L0
        L21:
            boolean r2 = r1 instanceof i9.m
            if (r2 == 0) goto L46
            r2 = r1
            i9.m r2 = (i9.m) r2
            int r4 = r2.a(r6)
            if (r4 == 0) goto L62
            if (r4 == r3) goto L34
            r0 = 2
            if (r4 == r0) goto L4a
            goto L0
        L34:
            i9.m r2 = r2.c()
        L38:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L3f
            goto L0
        L3f:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L38
            goto L0
        L46:
            i9.t r2 = d9.z.f2973c
            if (r1 != r2) goto L4c
        L4a:
            r5 = 0
            return r5
        L4c:
            i9.m r2 = new i9.m
            r4 = 8
            r2.<init>(r4, r3)
            r4 = r1
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r2.a(r4)
            r2.a(r6)
        L5c:
            boolean r4 = r0.compareAndSet(r5, r1, r2)
            if (r4 == 0) goto L63
        L62:
            return r3
        L63:
            java.lang.Object r4 = r0.get(r5)
            if (r4 == r1) goto L5c
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.s0.V(java.lang.Runnable):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if (r0 == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean W() {
        /*
            r7 = this;
            d8.k r0 = r7.T
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = d9.s0.W
            java.lang.Object r0 = r0.get(r7)
            d9.r0 r0 = (d9.r0) r0
            if (r0 == 0) goto L27
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = i9.v.f4885b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L27
            goto L54
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = d9.s0.V
            java.lang.Object r7 = r0.get(r7)
            if (r7 != 0) goto L30
            goto L53
        L30:
            boolean r0 = r7 instanceof i9.m
            if (r0 == 0) goto L4f
            i9.m r7 = (i9.m) r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = i9.m.f4873f
            long r3 = r0.get(r7)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r7 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r0 = 30
            long r3 = r3 >> r0
            int r0 = (int) r3
            if (r7 != r0) goto L4e
            return r1
        L4e:
            return r2
        L4f:
            i9.t r0 = d9.z.f2973c
            if (r7 != r0) goto L54
        L53:
            return r1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.s0.W():boolean");
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object, d9.r0] */
    public final void X(long j7, q0 q0Var) {
        int c10;
        Thread O;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
        q0 q0Var2 = null;
        if (X.get(this) == 1) {
            c10 = 1;
        } else {
            r0 r0Var = (r0) atomicReferenceFieldUpdater.get(this);
            if (r0Var == null) {
                ?? obj = new Object();
                obj.f2969c = j7;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, obj) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                s8.j.c(obj2);
                r0Var = (r0) obj2;
            }
            c10 = q0Var.c(j7, r0Var, this);
        }
        if (c10 != 0) {
            if (c10 != 1) {
                if (c10 != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            } else {
                S(j7, q0Var);
                return;
            }
        }
        r0 r0Var2 = (r0) atomicReferenceFieldUpdater.get(this);
        if (r0Var2 != null) {
            synchronized (r0Var2) {
                q0[] q0VarArr = r0Var2.f4886a;
                if (q0VarArr != null) {
                    q0Var2 = q0VarArr[0];
                }
            }
        }
        if (q0Var2 == q0Var && Thread.currentThread() != (O = O())) {
            LockSupport.unpark(O);
        }
    }

    @Override // d9.t0
    public void shutdown() {
        q0 q0Var;
        t1.f2970a.set(null);
        X.set(this, 1);
        i9.t tVar = z.f2973c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, tVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                break loop0;
            } else {
                if (obj instanceof i9.m) {
                    ((i9.m) obj).b();
                    break;
                }
                if (obj != tVar) {
                    i9.m mVar = new i9.m(8, true);
                    mVar.a((Runnable) obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                break;
            }
        }
        do {
        } while (Q() <= 0);
        long nanoTime = System.nanoTime();
        while (true) {
            r0 r0Var = (r0) W.get(this);
            if (r0Var != null) {
                synchronized (r0Var) {
                    if (i9.v.f4885b.get(r0Var) > 0) {
                        q0Var = r0Var.b(0);
                    } else {
                        q0Var = null;
                    }
                }
                if (q0Var != null) {
                    S(nanoTime, q0Var);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    @Override // d9.e0
    public final void z(long j7, k kVar) {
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
            o0 o0Var = new o0(this, j9 + nanoTime, kVar);
            X(nanoTime, o0Var);
            kVar.x(new h(2, o0Var));
        }
    }
}
