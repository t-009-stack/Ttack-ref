package f9;

import c8.a0;
import d9.a2;
import d9.z;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class c implements g {
    public static final /* synthetic */ AtomicLongFieldUpdater Q = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater R = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater S = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater T = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater U = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater V = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater X = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Y = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    public final int P;
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public c(int i10) {
        long j7;
        this.P = i10;
        if (i10 >= 0) {
            k kVar = e.f3716a;
            if (i10 != 0) {
                if (i10 != Integer.MAX_VALUE) {
                    j7 = i10;
                } else {
                    j7 = Long.MAX_VALUE;
                }
            } else {
                j7 = 0;
            }
            this.bufferEnd$volatile = j7;
            this.completedExpandBuffersAndPauseFlag$volatile = S.get(this);
            k kVar2 = new k(0L, null, this, 3);
            this.sendSegment$volatile = kVar2;
            this.receiveSegment$volatile = kVar2;
            if (w()) {
                kVar2 = e.f3716a;
                s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>", kVar2);
            }
            this.bufferEndSegment$volatile = kVar2;
            this._closeCause$volatile = e.f3733s;
            return;
        }
        throw new IllegalArgumentException(e2.a.h(i10, "Invalid channel capacity: ", ", should be >=0").toString());
    }

    public static boolean B(Object obj) {
        if (obj instanceof d9.j) {
            d9.j jVar = (d9.j) obj;
            k kVar = e.f3716a;
            i9.t w10 = jVar.w(a0.f1343a, null);
            if (w10 != null) {
                jVar.D(w10);
                return true;
            }
            return false;
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final k c(c cVar, long j7, k kVar) {
        Object b10;
        c cVar2;
        k kVar2 = e.f3716a;
        d dVar = d.W;
        loop0: while (true) {
            b10 = i9.b.b(kVar, j7, dVar);
            if (!i9.b.e(b10)) {
                i9.r c10 = i9.b.c(b10);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = U;
                    i9.r rVar = (i9.r) atomicReferenceFieldUpdater.get(cVar);
                    if (rVar.f4882c >= c10.f4882c) {
                        break loop0;
                    }
                    if (!c10.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(cVar, rVar, c10)) {
                        if (atomicReferenceFieldUpdater.get(cVar) != rVar) {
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
        boolean e = i9.b.e(b10);
        AtomicLongFieldUpdater atomicLongFieldUpdater = R;
        if (e) {
            cVar.u();
            if (kVar.f4882c * e.f3717b < atomicLongFieldUpdater.get(cVar)) {
                kVar.b();
                return null;
            }
        } else {
            k kVar3 = (k) i9.b.c(b10);
            long j9 = kVar3.f4882c;
            if (j9 > j7) {
                long j10 = e.f3717b * j9;
                while (true) {
                    long j11 = Q.get(cVar);
                    long j12 = 1152921504606846975L & j11;
                    if (j12 >= j10) {
                        cVar2 = cVar;
                        break;
                    }
                    cVar2 = cVar;
                    if (Q.compareAndSet(cVar2, j11, (((int) (j11 >> 60)) << 60) + j12)) {
                        break;
                    }
                    cVar = cVar2;
                }
                if (j9 * e.f3717b < atomicLongFieldUpdater.get(cVar2)) {
                    kVar3.b();
                }
            } else {
                return kVar3;
            }
        }
        return null;
    }

    public static final void d(c cVar, Object obj, d9.k kVar) {
        kVar.q(za.b.d(cVar.p()));
    }

    public static final int f(c cVar, k kVar, int i10, Object obj, long j7, Object obj2, boolean z3) {
        kVar.n(i10, obj);
        if (z3) {
            return cVar.D(kVar, i10, obj, j7, obj2, z3);
        }
        Object l10 = kVar.l(i10);
        if (l10 == null) {
            if (cVar.g(j7)) {
                if (kVar.k(i10, null, e.f3719d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (kVar.k(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (l10 instanceof a2) {
            kVar.n(i10, null);
            if (cVar.A(l10, obj)) {
                kVar.o(i10, e.f3723i);
                return 0;
            }
            i9.t tVar = e.f3725k;
            if (kVar.f3738f.getAndSet((i10 * 2) + 1, tVar) != tVar) {
                kVar.m(i10, true);
                return 5;
            }
            return 5;
        }
        return cVar.D(kVar, i10, obj, j7, obj2, z3);
    }

    public static void s(c cVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = T;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & 4611686018427387904L) == 0) {
            return;
        }
        do {
        } while ((atomicLongFieldUpdater.get(cVar) & 4611686018427387904L) != 0);
    }

    public final boolean A(Object obj, Object obj2) {
        if (obj instanceof b) {
            b bVar = (b) obj;
            d9.k kVar = bVar.Q;
            s8.j.c(kVar);
            bVar.Q = null;
            bVar.P = obj2;
            Boolean bool = Boolean.TRUE;
            bVar.R.getClass();
            k kVar2 = e.f3716a;
            i9.t w10 = kVar.w(bool, null);
            if (w10 == null) {
                return false;
            }
            kVar.D(w10);
            return true;
        }
        if (obj instanceof d9.j) {
            d9.j jVar = (d9.j) obj;
            k kVar3 = e.f3716a;
            i9.t w11 = jVar.w(obj2, null);
            if (w11 == null) {
                return false;
            }
            jVar.D(w11);
            return true;
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    public final Object C(k kVar, int i10, long j7, Object obj) {
        AtomicReferenceArray atomicReferenceArray = kVar.f3738f;
        Object l10 = kVar.l(i10);
        AtomicLongFieldUpdater atomicLongFieldUpdater = Q;
        if (l10 == null) {
            if (j7 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return e.f3728n;
                }
                if (kVar.k(i10, l10, obj)) {
                    l();
                    return e.f3727m;
                }
            }
        } else if (l10 == e.f3719d && kVar.k(i10, l10, e.f3723i)) {
            l();
            Object obj2 = atomicReferenceArray.get(i10 * 2);
            kVar.n(i10, null);
            return obj2;
        }
        while (true) {
            Object l11 = kVar.l(i10);
            if (l11 != null && l11 != e.e) {
                if (l11 == e.f3719d) {
                    if (kVar.k(i10, l11, e.f3723i)) {
                        l();
                        Object obj3 = atomicReferenceArray.get(i10 * 2);
                        kVar.n(i10, null);
                        return obj3;
                    }
                } else {
                    i9.t tVar = e.f3724j;
                    if (l11 == tVar) {
                        return e.f3729o;
                    }
                    if (l11 == e.f3722h) {
                        return e.f3729o;
                    }
                    if (l11 == e.f3726l) {
                        l();
                        return e.f3729o;
                    }
                    if (l11 != e.f3721g && kVar.k(i10, l11, e.f3720f)) {
                        boolean z3 = l11 instanceof t;
                        if (z3) {
                            l11 = ((t) l11).f3739a;
                        }
                        if (B(l11)) {
                            kVar.o(i10, e.f3723i);
                            l();
                            Object obj4 = atomicReferenceArray.get(i10 * 2);
                            kVar.n(i10, null);
                            return obj4;
                        }
                        kVar.o(i10, tVar);
                        kVar.i();
                        if (z3) {
                            l();
                        }
                        return e.f3729o;
                    }
                }
            } else if (j7 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (kVar.k(i10, l11, e.f3722h)) {
                    l();
                    return e.f3729o;
                }
            } else {
                if (obj == null) {
                    return e.f3728n;
                }
                if (kVar.k(i10, l11, obj)) {
                    l();
                    return e.f3727m;
                }
            }
        }
    }

    public final int D(k kVar, int i10, Object obj, long j7, Object obj2, boolean z3) {
        while (true) {
            Object l10 = kVar.l(i10);
            if (l10 == null) {
                if (g(j7) && !z3) {
                    if (kVar.k(i10, null, e.f3719d)) {
                        break;
                    }
                } else if (z3) {
                    if (kVar.k(i10, null, e.f3724j)) {
                        kVar.i();
                        return 4;
                    }
                } else {
                    if (obj2 == null) {
                        return 3;
                    }
                    if (kVar.k(i10, null, obj2)) {
                        return 2;
                    }
                }
            } else if (l10 == e.e) {
                if (kVar.k(i10, l10, e.f3719d)) {
                    break;
                }
            } else {
                i9.t tVar = e.f3725k;
                if (l10 == tVar) {
                    kVar.n(i10, null);
                    return 5;
                }
                if (l10 == e.f3722h) {
                    kVar.n(i10, null);
                    return 5;
                }
                if (l10 == e.f3726l) {
                    kVar.n(i10, null);
                    u();
                    return 4;
                }
                kVar.n(i10, null);
                if (l10 instanceof t) {
                    l10 = ((t) l10).f3739a;
                }
                if (A(l10, obj)) {
                    kVar.o(i10, e.f3723i);
                    return 0;
                }
                if (kVar.f3738f.getAndSet((i10 * 2) + 1, tVar) != tVar) {
                    kVar.m(i10, true);
                }
                return 5;
            }
        }
        return 1;
    }

    public final void E(long j7) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        boolean z3;
        c cVar = this;
        if (!cVar.w()) {
            while (true) {
                atomicLongFieldUpdater = S;
                if (atomicLongFieldUpdater.get(cVar) > j7) {
                    break;
                } else {
                    cVar = this;
                }
            }
            int i10 = e.f3718c;
            int i11 = 0;
            while (true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = T;
                if (i11 < i10) {
                    long j9 = atomicLongFieldUpdater.get(cVar);
                    if (j9 != (4611686018427387903L & atomicLongFieldUpdater2.get(cVar)) || j9 != atomicLongFieldUpdater.get(cVar)) {
                        i11++;
                    } else {
                        return;
                    }
                } else {
                    while (true) {
                        long j10 = atomicLongFieldUpdater2.get(cVar);
                        if (atomicLongFieldUpdater2.compareAndSet(cVar, j10, (j10 & 4611686018427387903L) + 4611686018427387904L)) {
                            break;
                        } else {
                            cVar = this;
                        }
                    }
                    while (true) {
                        long j11 = atomicLongFieldUpdater.get(cVar);
                        long j12 = atomicLongFieldUpdater2.get(cVar);
                        long j13 = j12 & 4611686018427387903L;
                        if ((j12 & 4611686018427387904L) != 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (j11 == j13 && j11 == atomicLongFieldUpdater.get(cVar)) {
                            break;
                        }
                        if (!z3) {
                            cVar = this;
                            atomicLongFieldUpdater2.compareAndSet(cVar, j12, 4611686018427387904L + j13);
                        } else {
                            cVar = this;
                        }
                    }
                    while (true) {
                        long j14 = atomicLongFieldUpdater2.get(cVar);
                        if (atomicLongFieldUpdater2.compareAndSet(cVar, j14, j14 & 4611686018427387903L)) {
                            return;
                        } else {
                            cVar = this;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014f A[RETURN] */
    @Override // f9.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(h8.c r23, java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.c.a(h8.c, java.lang.Object):java.lang.Object");
    }

    @Override // f9.r
    public final Object b(h8.c cVar) {
        k kVar;
        Throwable th;
        k kVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
        k kVar3 = (k) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = Q;
            if (!this.t(atomicLongFieldUpdater.get(this), true)) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = R;
                long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
                long j7 = e.f3717b;
                long j9 = andIncrement / j7;
                int i10 = (int) (andIncrement % j7);
                if (kVar3.f4882c != j9) {
                    k m10 = this.m(j9, kVar3);
                    if (m10 == null) {
                        continue;
                    } else {
                        kVar = m10;
                    }
                } else {
                    kVar = kVar3;
                }
                c cVar2 = this;
                Object C = cVar2.C(kVar, i10, andIncrement, null);
                i9.t tVar = e.f3727m;
                if (C != tVar) {
                    i9.t tVar2 = e.f3729o;
                    if (C == tVar2) {
                        if (andIncrement < cVar2.q()) {
                            kVar.b();
                        }
                        this = cVar2;
                        kVar3 = kVar;
                    } else if (C == e.f3728n) {
                        d9.k m11 = z.m(f2.f.B(cVar));
                        try {
                            Object C2 = cVar2.C(kVar, i10, andIncrement, m11);
                            if (C2 == tVar) {
                                m11.a(kVar, i10);
                            } else {
                                if (C2 == tVar2) {
                                    if (andIncrement < cVar2.q()) {
                                        kVar.b();
                                    }
                                    k kVar4 = (k) atomicReferenceFieldUpdater.get(cVar2);
                                    while (true) {
                                        if (cVar2.t(atomicLongFieldUpdater.get(cVar2), true)) {
                                            m11.q(za.b.d(cVar2.o()));
                                            break;
                                        }
                                        d9.k kVar5 = m11;
                                        try {
                                            long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(cVar2);
                                            long j10 = e.f3717b;
                                            long j11 = andIncrement2 / j10;
                                            int i11 = (int) (andIncrement2 % j10);
                                            if (kVar4.f4882c != j11) {
                                                try {
                                                    k m12 = cVar2.m(j11, kVar4);
                                                    if (m12 == null) {
                                                        m11 = kVar5;
                                                    } else {
                                                        kVar2 = m12;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    m11 = kVar5;
                                                    m11.B();
                                                    throw th;
                                                }
                                            } else {
                                                kVar2 = kVar4;
                                            }
                                            c cVar3 = cVar2;
                                            C2 = cVar3.C(kVar2, i11, andIncrement2, kVar5);
                                            cVar2 = cVar3;
                                            k kVar6 = kVar2;
                                            m11 = kVar5;
                                            if (C2 == e.f3727m) {
                                                m11.a(kVar6, i11);
                                                break;
                                            }
                                            if (C2 == e.f3729o) {
                                                if (andIncrement2 < cVar2.q()) {
                                                    kVar6.b();
                                                }
                                                kVar4 = kVar6;
                                            } else if (C2 != e.f3728n) {
                                                kVar6.b();
                                            } else {
                                                throw new IllegalStateException("unexpected");
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            m11 = kVar5;
                                            th = th;
                                            m11.B();
                                            throw th;
                                        }
                                    }
                                } else {
                                    kVar.b();
                                }
                                m11.d(C2, null);
                            }
                            Object r4 = m11.r();
                            i8.a aVar = i8.a.P;
                            return r4;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } else {
                        kVar.b();
                        return C;
                    }
                } else {
                    throw new IllegalStateException("unexpected");
                }
            } else {
                Throwable o10 = this.o();
                int i12 = i9.s.f4883a;
                throw o10;
            }
        }
    }

    @Override // f9.r
    public final void e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        h(cancellationException, true);
    }

    public final boolean g(long j7) {
        if (j7 >= S.get(this) && j7 >= R.get(this) + this.P) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        if (r14 != false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003e, code lost:
    
        r5 = r3.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r3.compareAndSet(r4, r5, (3 << 60) + (r5 & 1152921504606846975L)) == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006b, code lost:
    
        r4.u();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006e, code lost:
    
        if (r10 == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        r12 = f9.c.Y;
        r13 = r12.get(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        if (r13 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        r14 = f9.e.f3731q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0081, code lost:
    
        if (r12.compareAndSet(r4, r13, r14) == false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0097, code lost:
    
        if (r12.get(r4) == r13) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        if (r13 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0086, code lost:
    
        s8.w.b(1, r13);
        ((r8.c) r13).g(r4.n());
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0092, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007b, code lost:
    
        r14 = f9.e.f3732r;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009a, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x004e, code lost:
    
        r5 = r3.get(r4);
        r12 = (int) (r5 >> 60);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0055, code lost:
    
        if (r12 == 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0057, code lost:
    
        if (r12 == 1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x005a, code lost:
    
        r12 = r5 & 1152921504606846975L;
        r7 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0069, code lost:
    
        if (r3.compareAndSet(r4, r5, (r7 << 60) + r12) == false) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0060, code lost:
    
        r12 = r5 & 1152921504606846975L;
        r7 = 2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(java.lang.Throwable r13, boolean r14) {
        /*
            r12 = this;
            r0 = 60
            r1 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r3 = f9.c.Q
            r9 = 1
            if (r14 == 0) goto L26
        Lc:
            long r5 = r3.get(r12)
            long r7 = r5 >> r0
            int r4 = (int) r7
            if (r4 != 0) goto L26
            long r7 = r5 & r1
            f9.k r4 = f9.e.f3716a
            long r10 = (long) r9
            long r10 = r10 << r0
            long r7 = r7 + r10
            r4 = r12
            boolean r12 = r3.compareAndSet(r4, r5, r7)
            if (r12 == 0) goto L24
            goto L27
        L24:
            r12 = r4
            goto Lc
        L26:
            r4 = r12
        L27:
            i9.t r12 = f9.e.f3733s
        L29:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = f9.c.X
            boolean r6 = r5.compareAndSet(r4, r12, r13)
            if (r6 == 0) goto L33
            r10 = r9
            goto L3b
        L33:
            java.lang.Object r5 = r5.get(r4)
            if (r5 == r12) goto L29
            r12 = 0
            r10 = r12
        L3b:
            r11 = 3
            if (r14 == 0) goto L4e
        L3e:
            long r5 = r3.get(r4)
            long r12 = r5 & r1
            long r7 = (long) r11
            long r7 = r7 << r0
            long r7 = r7 + r12
            boolean r12 = r3.compareAndSet(r4, r5, r7)
            if (r12 == 0) goto L3e
            goto L6b
        L4e:
            long r5 = r3.get(r4)
            long r12 = r5 >> r0
            int r12 = (int) r12
            if (r12 == 0) goto L60
            if (r12 == r9) goto L5a
            goto L6b
        L5a:
            long r12 = r5 & r1
            long r7 = (long) r11
        L5d:
            long r7 = r7 << r0
            long r7 = r7 + r12
            goto L65
        L60:
            long r12 = r5 & r1
            r14 = 2
            long r7 = (long) r14
            goto L5d
        L65:
            boolean r12 = r3.compareAndSet(r4, r5, r7)
            if (r12 == 0) goto L4e
        L6b:
            r4.u()
            if (r10 == 0) goto L9a
        L70:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r12 = f9.c.Y
            java.lang.Object r13 = r12.get(r4)
            if (r13 != 0) goto L7b
            i9.t r14 = f9.e.f3731q
            goto L7d
        L7b:
            i9.t r14 = f9.e.f3732r
        L7d:
            boolean r0 = r12.compareAndSet(r4, r13, r14)
            if (r0 == 0) goto L93
            if (r13 != 0) goto L86
            goto L9a
        L86:
            s8.w.b(r9, r13)
            r8.c r13 = (r8.c) r13
            java.lang.Throwable r12 = r4.n()
            r13.g(r12)
            return r10
        L93:
            java.lang.Object r0 = r12.get(r4)
            if (r0 == r13) goto L7d
            goto L70
        L9a:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.c.h(java.lang.Throwable, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008d, code lost:
    
        r1 = (f9.k) ((i9.c) i9.c.f4869b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final f9.k i(long r13) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.c.i(long):f9.k");
    }

    @Override // f9.r
    public final b iterator() {
        return new b(this);
    }

    public final void j(long j7) {
        k kVar = (k) V.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = R;
            long j9 = atomicLongFieldUpdater.get(this);
            if (j7 < Math.max(this.P + j9, S.get(this))) {
                return;
            }
            c cVar = this;
            if (atomicLongFieldUpdater.compareAndSet(cVar, j9, 1 + j9)) {
                long j10 = e.f3717b;
                long j11 = j9 / j10;
                int i10 = (int) (j9 % j10);
                if (kVar.f4882c != j11) {
                    k m10 = cVar.m(j11, kVar);
                    if (m10 != null) {
                        kVar = m10;
                    }
                }
                k kVar2 = kVar;
                if (cVar.C(kVar2, i10, j9, null) == e.f3729o) {
                    if (j9 < cVar.q()) {
                        kVar2.b();
                    }
                } else {
                    kVar2.b();
                }
                this = cVar;
                kVar = kVar2;
            }
            this = cVar;
        }
    }

    @Override // f9.r
    public final Object k() {
        k kVar;
        a2 a2Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = R;
        long j7 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = Q;
        long j9 = atomicLongFieldUpdater2.get(this);
        if (t(j9, true)) {
            return new h(n());
        }
        long j10 = j9 & 1152921504606846975L;
        i iVar = j.f3737a;
        if (j7 >= j10) {
            return iVar;
        }
        Object obj = e.f3725k;
        k kVar2 = (k) V.get(this);
        while (!this.t(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j11 = e.f3717b;
            long j12 = andIncrement / j11;
            int i10 = (int) (andIncrement % j11);
            if (kVar2.f4882c != j12) {
                k m10 = this.m(j12, kVar2);
                if (m10 == null) {
                    continue;
                } else {
                    kVar = m10;
                }
            } else {
                kVar = kVar2;
            }
            c cVar = this;
            Object C = cVar.C(kVar, i10, andIncrement, obj);
            kVar2 = kVar;
            if (C == e.f3727m) {
                if (obj instanceof a2) {
                    a2Var = (a2) obj;
                } else {
                    a2Var = null;
                }
                if (a2Var != null) {
                    a2Var.a(kVar2, i10);
                }
                cVar.E(andIncrement);
                kVar2.i();
                return iVar;
            }
            if (C == e.f3729o) {
                if (andIncrement < cVar.q()) {
                    kVar2.b();
                }
                this = cVar;
            } else {
                if (C != e.f3728n) {
                    kVar2.b();
                    return C;
                }
                throw new IllegalStateException("unexpected");
            }
        }
        return new h(this.n());
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x00bd, code lost:
    
        if ((r0.addAndGet(r15, r4 - r8) & 4611686018427387904L) != 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x00c6, code lost:
    
        if ((r0.get(r15) & 4611686018427387904L) == 0) goto L144;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l() {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.c.l():void");
    }

    public final k m(long j7, k kVar) {
        Object b10;
        c cVar;
        k kVar2 = e.f3716a;
        d dVar = d.W;
        loop0: while (true) {
            b10 = i9.b.b(kVar, j7, dVar);
            if (!i9.b.e(b10)) {
                i9.r c10 = i9.b.c(b10);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
                    i9.r rVar = (i9.r) atomicReferenceFieldUpdater.get(this);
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
        if (i9.b.e(b10)) {
            u();
            if (kVar.f4882c * e.f3717b < q()) {
                kVar.b();
                return null;
            }
        } else {
            k kVar3 = (k) i9.b.c(b10);
            long j9 = kVar3.f4882c;
            if (!w() && j7 <= S.get(this) / e.f3717b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = W;
                    i9.r rVar2 = (i9.r) atomicReferenceFieldUpdater2.get(this);
                    if (rVar2.f4882c >= j9) {
                        break;
                    }
                    if (!kVar3.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, rVar2, kVar3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != rVar2) {
                            if (kVar3.f()) {
                                kVar3.e();
                            }
                        }
                    }
                    if (rVar2.f()) {
                        rVar2.e();
                    }
                }
            }
            if (j9 > j7) {
                long j10 = j9 * e.f3717b;
                while (true) {
                    long j11 = R.get(this);
                    if (j11 >= j10) {
                        cVar = this;
                        break;
                    }
                    cVar = this;
                    if (R.compareAndSet(cVar, j11, j10)) {
                        break;
                    }
                    this = cVar;
                }
                if (j9 * e.f3717b < cVar.q()) {
                    kVar3.b();
                }
            } else {
                return kVar3;
            }
        }
        return null;
    }

    public final Throwable n() {
        return (Throwable) X.get(this);
    }

    public final Throwable o() {
        Throwable n9 = n();
        if (n9 == null) {
            return new NoSuchElementException("Channel was closed");
        }
        return n9;
    }

    public final Throwable p() {
        Throwable n9 = n();
        if (n9 == null) {
            return new IllegalStateException("Channel was closed");
        }
        return n9;
    }

    public final long q() {
        return Q.get(this) & 1152921504606846975L;
    }

    @Override // f9.s
    public Object r(Object obj) {
        boolean z3;
        a2 a2Var;
        AtomicLongFieldUpdater atomicLongFieldUpdater = Q;
        long j7 = atomicLongFieldUpdater.get(this);
        boolean z10 = false;
        long j9 = 1152921504606846975L;
        if (t(j7, false)) {
            z3 = false;
        } else {
            z3 = !g(j7 & 1152921504606846975L);
        }
        i iVar = j.f3737a;
        if (z3) {
            return iVar;
        }
        t6.p pVar = e.f3724j;
        k kVar = (k) U.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = andIncrement & j9;
            boolean t3 = t(andIncrement, z10);
            int i10 = e.f3717b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (kVar.f4882c != j12) {
                k c10 = c(this, j12, kVar);
                if (c10 == null) {
                    if (t3) {
                        return new h(p());
                    }
                    z10 = false;
                    j9 = 1152921504606846975L;
                } else {
                    kVar = c10;
                }
            }
            int f10 = f(this, kVar, i11, obj, j10, pVar, t3);
            a0 a0Var = a0.f1343a;
            if (f10 != 0) {
                if (f10 != 1) {
                    if (f10 != 2) {
                        if (f10 != 3) {
                            if (f10 != 4) {
                                if (f10 == 5) {
                                    kVar.b();
                                }
                                z10 = false;
                                j9 = 1152921504606846975L;
                            } else {
                                if (j10 < R.get(this)) {
                                    kVar.b();
                                }
                                return new h(p());
                            }
                        } else {
                            throw new IllegalStateException("unexpected");
                        }
                    } else {
                        if (t3) {
                            kVar.i();
                            return new h(p());
                        }
                        if (pVar instanceof a2) {
                            a2Var = (a2) pVar;
                        } else {
                            a2Var = null;
                        }
                        if (a2Var != null) {
                            a2Var.a(kVar, i11 + i10);
                        }
                        kVar.i();
                        return iVar;
                    }
                } else {
                    return a0Var;
                }
            } else {
                kVar.b();
                return a0Var;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a2, code lost:
    
        r0 = (f9.k) ((i9.c) i9.c.f4869b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean t(long r14, boolean r16) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.c.t(long, boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:92:0x018b, code lost:
    
        r3 = (f9.k) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0192, code lost:
    
        if (r3 != null) goto L81;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.c.toString():java.lang.String");
    }

    public final boolean u() {
        return t(Q.get(this), false);
    }

    public boolean v() {
        return false;
    }

    public final boolean w() {
        long j7 = S.get(this);
        if (j7 != 0 && j7 != Long.MAX_VALUE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(long r5, f9.k r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.f4882c
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            i9.c r0 = r7.c()
            f9.k r0 = (f9.k) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.d()
            if (r5 == 0) goto L22
            i9.c r5 = r7.c()
            f9.k r5 = (f9.k) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = f9.c.W
            java.lang.Object r6 = r5.get(r4)
            i9.r r6 = (i9.r) r6
            long r0 = r6.f4882c
            long r2 = r7.f4882c
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.j()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r4 = r6.f()
            if (r4 == 0) goto L49
            r6.e()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.f()
            if (r5 == 0) goto L22
            r7.e()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: f9.c.x(long, f9.k):void");
    }

    public final Object y(h8.c cVar, Object obj) {
        d9.k kVar = new d9.k(1, f2.f.B(cVar));
        kVar.s();
        kVar.q(za.b.d(p()));
        Object r4 = kVar.r();
        if (r4 == i8.a.P) {
            return r4;
        }
        return a0.f1343a;
    }

    public final void z(a2 a2Var, boolean z3) {
        Throwable p5;
        if (a2Var instanceof d9.j) {
            h8.c cVar = (h8.c) a2Var;
            if (z3) {
                p5 = o();
            } else {
                p5 = p();
            }
            cVar.q(za.b.d(p5));
            return;
        }
        if (a2Var instanceof b) {
            b bVar = (b) a2Var;
            d9.k kVar = bVar.Q;
            s8.j.c(kVar);
            bVar.Q = null;
            bVar.P = e.f3726l;
            Throwable n9 = bVar.R.n();
            if (n9 == null) {
                kVar.q(Boolean.FALSE);
                return;
            } else {
                kVar.q(za.b.d(n9));
                return;
            }
        }
        throw new IllegalStateException(("Unexpected waiter: " + a2Var).toString());
    }
}
