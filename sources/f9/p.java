package f9;

import com.oxprobabillity.hardtack.z2;
import d9.c1;
import d9.z;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends d9.a implements q, g {
    public final c S;

    public p(h8.h hVar, c cVar) {
        super(hVar, true);
        this.S = cVar;
    }

    @Override // d9.i1
    public final void E(CancellationException cancellationException) {
        this.S.h(cancellationException, true);
        B(cancellationException);
    }

    @Override // f9.s
    public final Object a(h8.c cVar, Object obj) {
        return this.S.a(cVar, obj);
    }

    @Override // f9.r
    public final Object b(h8.c cVar) {
        return this.S.b(cVar);
    }

    @Override // d9.i1, d9.b1
    public final void e(CancellationException cancellationException) {
        if (U()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new c1(H(), null, this);
        }
        E(cancellationException);
    }

    @Override // f9.r
    public final b iterator() {
        c cVar = this.S;
        cVar.getClass();
        return new b(cVar);
    }

    @Override // d9.a
    public final void j0(Throwable th, boolean z3) {
        if (!this.S.h(th, false) && !z3) {
            z.n(this.R, th);
        }
    }

    @Override // f9.r
    public final Object k() {
        return this.S.k();
    }

    @Override // d9.a
    public final void k0(Object obj) {
        this.S.h(null, false);
    }

    public final boolean m0(Throwable th) {
        return this.S.h(th, false);
    }

    public final void n0(z2 z2Var) {
        c cVar = this.S;
        cVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.Y;
        while (!atomicReferenceFieldUpdater.compareAndSet(cVar, null, z2Var)) {
            if (atomicReferenceFieldUpdater.get(cVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(cVar);
                    i9.t tVar = e.f3731q;
                    if (obj == tVar) {
                        i9.t tVar2 = e.f3732r;
                        while (!atomicReferenceFieldUpdater.compareAndSet(cVar, tVar, tVar2)) {
                            if (atomicReferenceFieldUpdater.get(cVar) != tVar) {
                                break;
                            }
                        }
                        z2Var.g(cVar.n());
                        return;
                    }
                    if (obj == e.f3732r) {
                        throw new IllegalStateException("Another handler was already registered and successfully invoked");
                    }
                    throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
                }
            }
        }
    }

    @Override // f9.s
    public final Object r(Object obj) {
        return this.S.r(obj);
    }
}
