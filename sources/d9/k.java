package d9;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class k extends i0 implements j, j8.d, a2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater U = AtomicIntegerFieldUpdater.newUpdater(k.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater V = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater W = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_parentHandle$volatile");
    public final h8.c S;
    public final h8.h T;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public k(int i10, h8.c cVar) {
        super(i10);
        this.S = cVar;
        this.T = cVar.h();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = b.f2954a;
    }

    public static Object F(n1 n1Var, Object obj, int i10, r8.f fVar) {
        i iVar;
        if (obj instanceof r) {
            return obj;
        }
        if (i10 != 1 && i10 != 2) {
            return obj;
        }
        if (fVar == null && !(n1Var instanceof i)) {
            return obj;
        }
        if (n1Var instanceof i) {
            iVar = (i) n1Var;
        } else {
            iVar = null;
        }
        return new q(obj, iVar, fVar, (Throwable) null, 16);
    }

    public static void z(n1 n1Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + n1Var + ", already has " + obj).toString());
    }

    public String A() {
        return "CancellableContinuation";
    }

    public final void B() {
        i9.g gVar;
        h8.c cVar = this.S;
        Throwable th = null;
        if (cVar instanceof i9.g) {
            gVar = (i9.g) cVar;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i9.g.W;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                i9.t tVar = i9.b.f4864c;
                if (obj != tVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(gVar, tVar, this)) {
                    if (atomicReferenceFieldUpdater.get(gVar) != tVar) {
                        break;
                    }
                }
            }
            if (th != null) {
                n();
                t(th);
            }
        }
    }

    public final void C(Object obj, int i10, r8.f fVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof n1) {
                Object F = F((n1) obj2, obj, i10, fVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, F)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!y()) {
                    n();
                }
                o(i10);
                return;
            }
            if (obj2 instanceof l) {
                l lVar = (l) obj2;
                if (l.f2962c.compareAndSet(lVar, 0, 1)) {
                    if (fVar != null) {
                        l(fVar, lVar.f2968a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    @Override // d9.j
    public final void D(Object obj) {
        o(this.R);
    }

    public final void E(t tVar) {
        i9.g gVar;
        t tVar2;
        int i10;
        h8.c cVar = this.S;
        if (cVar instanceof i9.g) {
            gVar = (i9.g) cVar;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            tVar2 = gVar.S;
        } else {
            tVar2 = null;
        }
        if (tVar2 == tVar) {
            i10 = 4;
        } else {
            i10 = this.R;
        }
        C(c8.a0.f1343a, i10, null);
    }

    public final i9.t G(Object obj, r8.f fVar) {
        i9.t tVar = z.f2971a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof n1) {
                Object F = F((n1) obj2, obj, this.R, fVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, F)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!y()) {
                    n();
                }
                return tVar;
            }
            return null;
        }
    }

    @Override // d9.a2
    public final void a(i9.r rVar, int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = U;
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        x(rVar);
    }

    @Override // d9.i0
    public final void b(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof n1)) {
                if (!(obj instanceof r)) {
                    if (obj instanceof q) {
                        q qVar = (q) obj;
                        if (qVar.e == null) {
                            q a10 = q.a(qVar, null, cancellationException, 15);
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a10)) {
                                if (atomicReferenceFieldUpdater.get(this) != obj) {
                                    cancellationException2 = cancellationException;
                                }
                            }
                            i iVar = qVar.f2964b;
                            if (iVar != null) {
                                k(iVar, cancellationException);
                            }
                            r8.f fVar = qVar.f2965c;
                            if (fVar != null) {
                                l(fVar, cancellationException, qVar.f2963a);
                                return;
                            }
                            return;
                        }
                        throw new IllegalStateException("Must be called at most once");
                    }
                    cancellationException2 = cancellationException;
                    q qVar2 = new q(obj, (i) null, (r8.f) null, cancellationException2, 14);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, qVar2)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    return;
                    cancellationException = cancellationException2;
                } else {
                    return;
                }
            } else {
                throw new IllegalStateException("Not completed");
            }
        }
    }

    @Override // d9.i0
    public final h8.c c() {
        return this.S;
    }

    @Override // d9.j
    public final void d(Object obj, r8.f fVar) {
        C(obj, this.R, fVar);
    }

    @Override // d9.i0
    public final Throwable e(Object obj) {
        Throwable e = super.e(obj);
        if (e != null) {
            return e;
        }
        return null;
    }

    @Override // j8.d
    public final j8.d f() {
        h8.c cVar = this.S;
        if (cVar instanceof j8.d) {
            return (j8.d) cVar;
        }
        return null;
    }

    @Override // d9.i0
    public final Object g(Object obj) {
        if (obj instanceof q) {
            return ((q) obj).f2963a;
        }
        return obj;
    }

    @Override // h8.c
    public final h8.h h() {
        return this.T;
    }

    @Override // d9.i0
    public final Object j() {
        return V.get(this);
    }

    public final void k(i iVar, Throwable th) {
        try {
            iVar.a(th);
        } catch (Throwable th2) {
            z.n(this.T, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l(r8.f fVar, Throwable th, Object obj) {
        h8.h hVar = this.T;
        try {
            fVar.c(th, obj, hVar);
        } catch (Throwable th2) {
            z.n(hVar, new RuntimeException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void m(i9.r rVar, Throwable th) {
        h8.h hVar = this.T;
        int i10 = U.get(this) & 536870911;
        if (i10 != 536870911) {
            try {
                rVar.h(i10, hVar);
                return;
            } catch (Throwable th2) {
                z.n(hVar, new RuntimeException("Exception in invokeOnCancellation handler for " + this, th2));
                return;
            }
        }
        throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = W;
        l0 l0Var = (l0) atomicReferenceFieldUpdater.get(this);
        if (l0Var == null) {
            return;
        }
        l0Var.a();
        atomicReferenceFieldUpdater.set(this, m1.P);
    }

    public final void o(int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        boolean z3;
        boolean z10;
        do {
            atomicIntegerFieldUpdater = U;
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 == 1) {
                    boolean z11 = false;
                    if (i10 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    h8.c cVar = this.S;
                    if (!z3 && (cVar instanceof i9.g)) {
                        if (i10 != 1 && i10 != 2) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        int i13 = this.R;
                        if (i13 == 1 || i13 == 2) {
                            z11 = true;
                        }
                        if (z10 == z11) {
                            i9.g gVar = (i9.g) cVar;
                            t tVar = gVar.S;
                            h8.h h6 = gVar.T.h();
                            if (i9.b.j(tVar, h6)) {
                                i9.b.i(tVar, h6, this);
                                return;
                            }
                            t0 a10 = t1.a();
                            if (a10.R >= 4294967296L) {
                                a10.N(this);
                                return;
                            }
                            a10.P(true);
                            try {
                                z.u(this, cVar, true);
                                do {
                                } while (a10.R());
                            } finally {
                                try {
                                    return;
                                } finally {
                                }
                            }
                            return;
                        }
                    }
                    z.u(this, cVar, z3);
                    return;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, 1073741824 + (536870911 & i11)));
    }

    public Throwable p(i1 i1Var) {
        return i1Var.v();
    }

    @Override // h8.c
    public final void q(Object obj) {
        Throwable a10 = c8.m.a(obj);
        if (a10 != null) {
            obj = new r(a10, false);
        }
        C(obj, this.R, null);
    }

    public final Object r() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        b1 b1Var;
        boolean y5 = y();
        do {
            atomicIntegerFieldUpdater = U;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 == 2) {
                    if (y5) {
                        B();
                    }
                    Object obj = V.get(this);
                    if (!(obj instanceof r)) {
                        int i12 = this.R;
                        if ((i12 == 1 || i12 == 2) && (b1Var = (b1) this.T.C(u.Q)) != null && !b1Var.c()) {
                            CancellationException v10 = b1Var.v();
                            b(v10);
                            throw v10;
                        }
                        return g(obj);
                    }
                    throw ((r) obj).f2968a;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        if (((l0) W.get(this)) == null) {
            u();
        }
        if (y5) {
            B();
        }
        return i8.a.P;
    }

    public final void s() {
        l0 u10 = u();
        if (u10 != null && !(V.get(this) instanceof n1)) {
            u10.a();
            W.set(this, m1.P);
        }
    }

    @Override // d9.j
    public final boolean t(Throwable th) {
        Throwable th2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = V;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = false;
            if (!(obj instanceof n1)) {
                return false;
            }
            if ((obj instanceof i) || (obj instanceof i9.r)) {
                z3 = true;
            }
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            r rVar = new r(th2, z3);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, rVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            n1 n1Var = (n1) obj;
            if (n1Var instanceof i) {
                k((i) obj, th);
            } else if (n1Var instanceof i9.r) {
                m((i9.r) obj, th);
            }
            if (!y()) {
                n();
            }
            o(this.R);
            return true;
        }
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(A());
        sb2.append('(');
        sb2.append(z.w(this.S));
        sb2.append("){");
        Object obj = V.get(this);
        if (obj instanceof n1) {
            str = "Active";
        } else if (obj instanceof l) {
            str = "Cancelled";
        } else {
            str = "Completed";
        }
        sb2.append(str);
        sb2.append("}@");
        sb2.append(z.k(this));
        return sb2.toString();
    }

    public final l0 u() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        b1 b1Var = (b1) this.T.C(u.Q);
        if (b1Var == null) {
            return null;
        }
        l0 o10 = z.o(b1Var, true, new m(this, 0));
        do {
            atomicReferenceFieldUpdater = W;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, o10)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return o10;
    }

    public final void v(r8.c cVar) {
        x(new h(1, cVar));
    }

    @Override // d9.j
    public final i9.t w(Object obj, r8.f fVar) {
        return G(obj, fVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a0, code lost:
    
        z(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00a3, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x(d9.n1 r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = d9.k.V
            java.lang.Object r2 = r0.get(r7)
            boolean r1 = r2 instanceof d9.b
            if (r1 == 0) goto L19
        La:
            boolean r1 = r0.compareAndSet(r7, r2, r8)
            if (r1 == 0) goto L12
            goto L97
        L12:
            java.lang.Object r1 = r0.get(r7)
            if (r1 == r2) goto La
            goto L0
        L19:
            boolean r1 = r2 instanceof d9.i
            r3 = 0
            if (r1 != 0) goto La0
            boolean r1 = r2 instanceof i9.r
            if (r1 != 0) goto La0
            boolean r1 = r2 instanceof d9.r
            if (r1 == 0) goto L4d
            r0 = r2
            d9.r r0 = (d9.r) r0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = d9.r.f2967b
            r4 = 0
            r5 = 1
            boolean r1 = r1.compareAndSet(r0, r4, r5)
            if (r1 == 0) goto L49
            boolean r1 = r2 instanceof d9.l
            if (r1 == 0) goto L97
            java.lang.Throwable r0 = r0.f2968a
            boolean r1 = r8 instanceof d9.i
            if (r1 == 0) goto L43
            d9.i r8 = (d9.i) r8
            r7.k(r8, r0)
            return
        L43:
            i9.r r8 = (i9.r) r8
            r7.m(r8, r0)
            return
        L49:
            z(r8, r2)
            throw r3
        L4d:
            boolean r1 = r2 instanceof d9.q
            if (r1 == 0) goto L80
            r1 = r2
            d9.q r1 = (d9.q) r1
            d9.i r4 = r1.f2964b
            if (r4 != 0) goto L7c
            boolean r4 = r8 instanceof i9.r
            if (r4 == 0) goto L5d
            goto L97
        L5d:
            r4 = r8
            d9.i r4 = (d9.i) r4
            java.lang.Throwable r5 = r1.e
            if (r5 == 0) goto L68
            r7.k(r4, r5)
            return
        L68:
            r5 = 29
            d9.q r1 = d9.q.a(r1, r4, r3, r5)
        L6e:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L75
            goto L97
        L75:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L6e
            goto L0
        L7c:
            z(r8, r2)
            throw r3
        L80:
            boolean r1 = r8 instanceof i9.r
            if (r1 == 0) goto L85
            goto L97
        L85:
            r3 = r8
            d9.i r3 = (d9.i) r3
            d9.q r1 = new d9.q
            r5 = 0
            r6 = 28
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
        L91:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L98
        L97:
            return
        L98:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L91
            goto L0
        La0:
            z(r8, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.k.x(d9.n1):void");
    }

    public final boolean y() {
        if (this.R == 2) {
            h8.c cVar = this.S;
            s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>", cVar);
            if (i9.g.W.get((i9.g) cVar) != null) {
                return true;
            }
            return false;
        }
        return false;
    }
}
