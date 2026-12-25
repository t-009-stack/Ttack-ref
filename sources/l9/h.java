package l9;

import c8.a0;
import d9.a2;
import i9.r;
import i9.t;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f6254c = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head$volatile");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6255d = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail$volatile");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f6256f = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f6257g = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* renamed from: a, reason: collision with root package name */
    public final int f6258a;

    /* renamed from: b, reason: collision with root package name */
    public final b2.k f6259b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public h(int i10) {
        this.f6258a = i10;
        if (i10 > 0) {
            if (i10 >= 0) {
                k kVar = new k(0L, null, 2);
                this.head$volatile = kVar;
                this.tail$volatile = kVar;
                this._availablePermits$volatile = i10;
                this.f6259b = new b2.k(16, this);
                return;
            }
            throw new IllegalArgumentException(y.c(i10, "The number of acquired permits should be in 0..").toString());
        }
        throw new IllegalArgumentException(y.c(i10, "Semaphore should have at least 1 permit, but had ").toString());
    }

    public final boolean a(a2 a2Var) {
        Object b10;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        k kVar = (k) atomicReferenceFieldUpdater.get(this);
        long andIncrement = f6256f.getAndIncrement(this);
        f fVar = f.W;
        long j7 = andIncrement / j.f6264f;
        loop0: while (true) {
            b10 = i9.b.b(kVar, j7, fVar);
            if (!i9.b.e(b10)) {
                r c10 = i9.b.c(b10);
                while (true) {
                    r rVar = (r) atomicReferenceFieldUpdater.get(this);
                    if (rVar.f4882c >= c10.f4882c) {
                        break loop0;
                    }
                    if (!c10.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, rVar, c10)) {
                        if (atomicReferenceFieldUpdater.get(this) != rVar) {
                            if (c10.f()) {
                                c10.e();
                            }
                        }
                    }
                    if (rVar.f()) {
                        rVar.e();
                    }
                }
            } else {
                break;
            }
        }
        k kVar2 = (k) i9.b.c(b10);
        AtomicReferenceArray atomicReferenceArray = kVar2.e;
        int i10 = (int) (andIncrement % j.f6264f);
        while (!atomicReferenceArray.compareAndSet(i10, null, a2Var)) {
            if (atomicReferenceArray.get(i10) != null) {
                t tVar = j.f6261b;
                t tVar2 = j.f6262c;
                while (!atomicReferenceArray.compareAndSet(i10, tVar, tVar2)) {
                    if (atomicReferenceArray.get(i10) != tVar) {
                        return false;
                    }
                }
                ((d9.j) a2Var).d(a0.f1343a, this.f6259b);
                return true;
            }
        }
        a2Var.a(kVar2, i10);
        return true;
    }

    public final void b() {
        int i10;
        Object b10;
        boolean z3;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f6257g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i11 = this.f6258a;
            if (andIncrement < i11) {
                if (andIncrement < 0) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f6254c;
                    k kVar = (k) atomicReferenceFieldUpdater.get(this);
                    long andIncrement2 = f6255d.getAndIncrement(this);
                    long j7 = andIncrement2 / j.f6264f;
                    g gVar = g.W;
                    while (true) {
                        b10 = i9.b.b(kVar, j7, gVar);
                        if (i9.b.e(b10)) {
                            break;
                        }
                        r c10 = i9.b.c(b10);
                        while (true) {
                            r rVar = (r) atomicReferenceFieldUpdater.get(this);
                            if (rVar.f4882c >= c10.f4882c) {
                                break;
                            }
                            if (!c10.j()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, rVar, c10)) {
                                if (atomicReferenceFieldUpdater.get(this) != rVar) {
                                    if (c10.f()) {
                                        c10.e();
                                    }
                                }
                            }
                            if (rVar.f()) {
                                rVar.e();
                            }
                        }
                    }
                    k kVar2 = (k) i9.b.c(b10);
                    AtomicReferenceArray atomicReferenceArray = kVar2.e;
                    kVar2.b();
                    z3 = false;
                    if (kVar2.f4882c <= j7) {
                        int i12 = (int) (andIncrement2 % j.f6264f);
                        Object andSet = atomicReferenceArray.getAndSet(i12, j.f6261b);
                        if (andSet == null) {
                            int i13 = j.f6260a;
                            for (int i14 = 0; i14 < i13; i14++) {
                                if (atomicReferenceArray.get(i12) == j.f6262c) {
                                    z3 = true;
                                    break;
                                }
                            }
                            t tVar = j.f6261b;
                            t tVar2 = j.f6263d;
                            while (true) {
                                if (atomicReferenceArray.compareAndSet(i12, tVar, tVar2)) {
                                    z3 = true;
                                    break;
                                } else if (atomicReferenceArray.get(i12) != tVar) {
                                    break;
                                }
                            }
                            z3 = !z3;
                        } else if (andSet != j.e) {
                            if (andSet instanceof d9.j) {
                                d9.j jVar = (d9.j) andSet;
                                t w10 = jVar.w(a0.f1343a, this.f6259b);
                                if (w10 != null) {
                                    jVar.D(w10);
                                    z3 = true;
                                    break;
                                    break;
                                }
                            } else {
                                throw new IllegalStateException(("unexpected: " + andSet).toString());
                            }
                        }
                    }
                } else {
                    return;
                }
            } else {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 <= i11) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i11));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + i11).toString());
            }
        } while (!z3);
    }
}
