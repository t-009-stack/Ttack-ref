package f9;

import d9.a2;
import d9.z;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements a2 {
    public Object P = e.f3730p;
    public d9.k Q;
    public final /* synthetic */ c R;

    public b(c cVar) {
        this.R = cVar;
    }

    @Override // d9.a2
    public final void a(i9.r rVar, int i10) {
        d9.k kVar = this.Q;
        if (kVar != null) {
            kVar.a(rVar, i10);
        }
    }

    public final Object b(j8.c cVar) {
        k kVar;
        Object obj = this.P;
        boolean z3 = true;
        if (obj == e.f3730p || obj == e.f3726l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.V;
            c cVar2 = this.R;
            k kVar2 = (k) atomicReferenceFieldUpdater.get(cVar2);
            while (true) {
                cVar2.getClass();
                if (cVar2.t(c.Q.get(cVar2), true)) {
                    this.P = e.f3726l;
                    Throwable n9 = cVar2.n();
                    if (n9 == null) {
                        z3 = false;
                    } else {
                        int i10 = i9.s.f4883a;
                        throw n9;
                    }
                } else {
                    long andIncrement = c.R.getAndIncrement(cVar2);
                    long j7 = e.f3717b;
                    long j9 = andIncrement / j7;
                    int i11 = (int) (andIncrement % j7);
                    if (kVar2.f4882c != j9) {
                        kVar = cVar2.m(j9, kVar2);
                        if (kVar == null) {
                            continue;
                        }
                    } else {
                        kVar = kVar2;
                    }
                    Object C = cVar2.C(kVar, i11, andIncrement, null);
                    i9.t tVar = e.f3727m;
                    if (C != tVar) {
                        i9.t tVar2 = e.f3729o;
                        if (C == tVar2) {
                            if (andIncrement < cVar2.q()) {
                                kVar.b();
                            }
                            kVar2 = kVar;
                        } else {
                            if (C == e.f3728n) {
                                c cVar3 = this.R;
                                d9.k m10 = z.m(f2.f.B(cVar));
                                try {
                                    this.Q = m10;
                                    Object C2 = cVar3.C(kVar, i11, andIncrement, this);
                                    if (C2 == tVar) {
                                        a(kVar, i11);
                                    } else {
                                        if (C2 == tVar2) {
                                            if (andIncrement < cVar3.q()) {
                                                kVar.b();
                                            }
                                            k kVar3 = (k) c.V.get(cVar3);
                                            while (true) {
                                                if (cVar3.t(c.Q.get(cVar3), true)) {
                                                    d9.k kVar4 = this.Q;
                                                    s8.j.c(kVar4);
                                                    this.Q = null;
                                                    this.P = e.f3726l;
                                                    Throwable n10 = cVar2.n();
                                                    if (n10 == null) {
                                                        kVar4.q(Boolean.FALSE);
                                                    } else {
                                                        kVar4.q(za.b.d(n10));
                                                    }
                                                } else {
                                                    long andIncrement2 = c.R.getAndIncrement(cVar3);
                                                    long j10 = e.f3717b;
                                                    long j11 = andIncrement2 / j10;
                                                    int i12 = (int) (andIncrement2 % j10);
                                                    if (kVar3.f4882c != j11) {
                                                        k m11 = cVar3.m(j11, kVar3);
                                                        if (m11 != null) {
                                                            kVar3 = m11;
                                                        }
                                                    }
                                                    Object C3 = cVar3.C(kVar3, i12, andIncrement2, this);
                                                    if (C3 == e.f3727m) {
                                                        a(kVar3, i12);
                                                        break;
                                                    }
                                                    if (C3 == e.f3729o) {
                                                        if (andIncrement2 < cVar3.q()) {
                                                            kVar3.b();
                                                        }
                                                    } else if (C3 != e.f3728n) {
                                                        kVar3.b();
                                                        this.P = C3;
                                                        this.Q = null;
                                                    } else {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                }
                                            }
                                        } else {
                                            kVar.b();
                                            this.P = C2;
                                            this.Q = null;
                                        }
                                        m10.d(Boolean.TRUE, null);
                                    }
                                    Object r4 = m10.r();
                                    i8.a aVar = i8.a.P;
                                    return r4;
                                } catch (Throwable th) {
                                    m10.B();
                                    throw th;
                                }
                            }
                            kVar.b();
                            this.P = C;
                        }
                    } else {
                        throw new IllegalStateException("unreachable");
                    }
                }
            }
        }
        return Boolean.valueOf(z3);
    }

    public final Object c() {
        Object obj = this.P;
        i9.t tVar = e.f3730p;
        if (obj != tVar) {
            this.P = tVar;
            if (obj != e.f3726l) {
                return obj;
            }
            Throwable o10 = this.R.o();
            int i10 = i9.s.f4883a;
            throw o10;
        }
        throw new IllegalStateException("`hasNext()` has not been invoked");
    }
}
