package i9;

import d9.b0;
import d9.e0;
import d9.l0;
import d9.v1;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends d9.t implements e0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater W = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");
    public final /* synthetic */ e0 R;
    public final d9.t S;
    public final int T;
    public final k U;
    public final Object V;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public h(d9.t tVar, int i10) {
        e0 e0Var;
        if (tVar instanceof e0) {
            e0Var = (e0) tVar;
        } else {
            e0Var = null;
        }
        this.R = e0Var == null ? b0.f2955a : e0Var;
        this.S = tVar;
        this.T = i10;
        this.U = new k();
        this.V = new Object();
    }

    @Override // d9.e0
    public final l0 E(long j7, v1 v1Var, h8.h hVar) {
        return this.R.E(j7, v1Var, hVar);
    }

    @Override // d9.t
    public final void I(h8.h hVar, Runnable runnable) {
        Runnable M;
        this.U.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = W;
        if (atomicIntegerFieldUpdater.get(this) < this.T && N() && (M = M()) != null) {
            try {
                b.i(this.S, this, new i0.h(5, this, M, false));
            } catch (Throwable th) {
                atomicIntegerFieldUpdater.decrementAndGet(this);
                throw th;
            }
        }
    }

    @Override // d9.t
    public final void J(h8.h hVar, Runnable runnable) {
        Runnable M;
        this.U.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = W;
        if (atomicIntegerFieldUpdater.get(this) < this.T && N() && (M = M()) != null) {
            try {
                this.S.J(this, new i0.h(5, this, M, false));
            } catch (Throwable th) {
                atomicIntegerFieldUpdater.decrementAndGet(this);
                throw th;
            }
        }
    }

    public final Runnable M() {
        while (true) {
            Runnable runnable = (Runnable) this.U.d();
            if (runnable == null) {
                synchronized (this.V) {
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = W;
                    atomicIntegerFieldUpdater.decrementAndGet(this);
                    if (this.U.c() == 0) {
                        return null;
                    }
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                }
            } else {
                return runnable;
            }
        }
    }

    public final boolean N() {
        synchronized (this.V) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = W;
            if (atomicIntegerFieldUpdater.get(this) >= this.T) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // d9.t
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.S);
        sb2.append(".limitedParallelism(");
        return a1.a.o(sb2, this.T, ')');
    }

    @Override // d9.e0
    public final void z(long j7, d9.k kVar) {
        this.R.z(j7, kVar);
    }
}
