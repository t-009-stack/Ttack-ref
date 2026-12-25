package d9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class i1 implements b1, o1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater P = AtomicReferenceFieldUpdater.newUpdater(i1.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater Q = AtomicReferenceFieldUpdater.newUpdater(i1.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public i1(boolean z3) {
        n0 n0Var;
        if (z3) {
            n0Var = z.f2979j;
        } else {
            n0Var = z.f2978i;
        }
        this._state$volatile = n0Var;
    }

    public static o Z(i9.j jVar) {
        while (jVar.i()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i9.j.Q;
            i9.j f10 = jVar.f();
            if (f10 == null) {
                Object obj = atomicReferenceFieldUpdater.get(jVar);
                while (true) {
                    jVar = (i9.j) obj;
                    if (!jVar.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(jVar);
                }
            } else {
                jVar = f10;
            }
        }
        while (true) {
            jVar = jVar.h();
            if (!jVar.i()) {
                if (jVar instanceof o) {
                    return (o) jVar;
                }
                if (jVar instanceof k1) {
                    return null;
                }
            }
        }
    }

    public static String g0(Object obj) {
        if (obj instanceof h1) {
            h1 h1Var = (h1) obj;
            if (h1Var.e()) {
                return "Cancelling";
            }
            if (h1.Q.get(h1Var) != 1) {
                return "Active";
            }
            return "Completing";
        }
        if (obj instanceof y0) {
            if (((y0) obj).c()) {
                return "Active";
            }
            return "New";
        }
        if (obj instanceof r) {
            return "Cancelled";
        }
        return "Completed";
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        r0 = d9.z.f2974d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r0 != d9.z.e) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0100, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        r0 = h0(r0, new d9.r(K(r10), false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        if (r0 == d9.z.f2975f) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0040, code lost:
    
        if (r0 != d9.z.f2974d) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0042, code lost:
    
        r0 = null;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0044, code lost:
    
        r4 = d9.i1.P;
        r5 = r4.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if ((r5 instanceof d9.h1) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0097, code lost:
    
        if ((r5 instanceof d9.y0) == false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0099, code lost:
    
        if (r1 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x009b, code lost:
    
        r1 = K(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x009f, code lost:
    
        r6 = (d9.y0) r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:2:0x0008, code lost:
    
        if (O() != false) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a6, code lost:
    
        if (r6.c() == false) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        r4 = h0(r5, new d9.r(r1, false));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d3, code lost:
    
        if (r4 == d9.z.f2974d) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d7, code lost:
    
        if (r4 == d9.z.f2975f) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d9, code lost:
    
        r0 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:3:0x000a, code lost:
    
        r0 = d9.i1.P.get(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f2, code lost:
    
        throw new java.lang.IllegalStateException(("Cannot happen in " + r5).toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a8, code lost:
    
        r7 = P(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        if (r7 != null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00af, code lost:
    
        r8 = new d9.h1(r7, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b8, code lost:
    
        if (r4.compareAndSet(r9, r6, r8) == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if ((r0 instanceof d9.y0) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c4, code lost:
    
        if (r4.get(r9) == r6) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ba, code lost:
    
        a0(r7, r1);
        r10 = d9.z.f2974d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0064, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f3, code lost:
    
        r10 = d9.z.f2976g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x004e, code lost:
    
        monitor-enter(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x005a, code lost:
    
        if (d9.h1.S.get((d9.h1) r5) != d9.z.f2977h) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x005c, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x005f, code lost:
    
        if (r4 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0061, code lost:
    
        r10 = d9.z.f2976g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0063, code lost:
    
        monitor-exit(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0069, code lost:
    
        r4 = ((d9.h1) r5).e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0016, code lost:
    
        if ((r0 instanceof d9.h1) == false) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0070, code lost:
    
        if (r1 != null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0072, code lost:
    
        r1 = K(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0076, code lost:
    
        ((d9.h1) r5).a(r1);
        r10 = ((d9.h1) r5).b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0083, code lost:
    
        if (r4 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0085, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0086, code lost:
    
        monitor-exit(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0087, code lost:
    
        if (r0 == null) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0089, code lost:
    
        a0(((d9.h1) r5).P, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0090, code lost:
    
        r10 = d9.z.f2974d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x005e, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x00f9, code lost:
    
        if (r0 != d9.z.f2974d) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00fe, code lost:
    
        if (r0 != d9.z.e) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0103, code lost:
    
        if (r0 != d9.z.f2976g) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0105, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0106, code lost:
    
        s(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0021, code lost:
    
        if (d9.h1.Q.get((d9.h1) r0) != 1) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0109, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.i1.B(java.lang.Object):boolean");
    }

    @Override // h8.h
    public final h8.f C(h8.g gVar) {
        return f2.f.m(this, gVar);
    }

    public void E(CancellationException cancellationException) {
        B(cancellationException);
    }

    public final boolean F(Throwable th) {
        if (!V()) {
            boolean z3 = th instanceof CancellationException;
            n nVar = (n) Q.get(this);
            if (nVar != null && nVar != m1.P) {
                if (!nVar.b(th) && !z3) {
                    return false;
                }
                return true;
            }
            return z3;
        }
        return true;
    }

    @Override // h8.h
    public final h8.h G(h8.h hVar) {
        return f2.f.H(this, hVar);
    }

    public String H() {
        return "Job was cancelled";
    }

    public boolean I(Throwable th) {
        if (!(th instanceof CancellationException)) {
            if (B(th) && N()) {
                return true;
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [c8.f, java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [c8.f, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r6v0, types: [d9.i1, java.lang.Object] */
    public final void J(y0 y0Var, Object obj) {
        r rVar;
        Throwable th;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Q;
        n nVar = (n) atomicReferenceFieldUpdater.get(this);
        if (nVar != null) {
            nVar.a();
            atomicReferenceFieldUpdater.set(this, m1.P);
        }
        ?? r12 = 0;
        if (obj instanceof r) {
            rVar = (r) obj;
        } else {
            rVar = null;
        }
        if (rVar != null) {
            th = rVar.f2968a;
        } else {
            th = null;
        }
        if (y0Var instanceof e1) {
            try {
                ((e1) y0Var).l(th);
                return;
            } catch (Throwable th2) {
                R(new RuntimeException("Exception in completion handler " + y0Var + " for " + ((Object) this), th2));
                return;
            }
        }
        k1 d10 = y0Var.d();
        if (d10 != null) {
            d10.e(new i9.i(1), 1);
            Object obj2 = i9.j.P.get(d10);
            s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj2);
            i9.j jVar = (i9.j) obj2;
            while (!jVar.equals(d10)) {
                if (jVar instanceof e1) {
                    try {
                        ((e1) jVar).l(th);
                    } catch (Throwable th3) {
                        if (r12 != 0) {
                            u8.b.a(r12, th3);
                        } else {
                            r12 = new RuntimeException("Exception in completion handler " + jVar + " for " + ((Object) this), th3);
                        }
                    }
                }
                jVar = jVar.h();
                r12 = r12;
            }
            if (r12 != 0) {
                R(r12);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Throwable] */
    public final Throwable K(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        i1 i1Var = (i1) ((o1) obj);
        Object obj2 = P.get(i1Var);
        CancellationException cancellationException2 = null;
        if (obj2 instanceof h1) {
            cancellationException = ((h1) obj2).b();
        } else if (obj2 instanceof r) {
            cancellationException = ((r) obj2).f2968a;
        } else if (!(obj2 instanceof y0)) {
            cancellationException = null;
        } else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
        }
        if (cancellationException instanceof CancellationException) {
            cancellationException2 = cancellationException;
        }
        if (cancellationException2 == null) {
            return new c1("Parent job is ".concat(g0(obj2)), cancellationException, i1Var);
        }
        return cancellationException2;
    }

    public final Object L(h1 h1Var, Object obj) {
        r rVar;
        Throwable M;
        Object obj2;
        Throwable th = null;
        if (obj instanceof r) {
            rVar = (r) obj;
        } else {
            rVar = null;
        }
        if (rVar != null) {
            th = rVar.f2968a;
        }
        synchronized (h1Var) {
            h1Var.e();
            ArrayList f10 = h1Var.f(th);
            M = M(h1Var, f10);
            if (M != null && f10.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(f10.size()));
                int size = f10.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj3 = f10.get(i10);
                    i10++;
                    Throwable th2 = (Throwable) obj3;
                    if (th2 != M && th2 != M && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        u8.b.a(M, th2);
                    }
                }
            }
        }
        if (M != null && M != th) {
            obj = new r(M, false);
        }
        if (M != null && (F(M) || Q(M))) {
            s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally", obj);
            r.f2967b.compareAndSet((r) obj, 0, 1);
        }
        b0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
        if (obj instanceof y0) {
            obj2 = new z0((y0) obj);
        } else {
            obj2 = obj;
        }
        while (!atomicReferenceFieldUpdater.compareAndSet(this, h1Var, obj2) && atomicReferenceFieldUpdater.get(this) == h1Var) {
        }
        J(h1Var, obj);
        return obj;
    }

    public final Throwable M(h1 h1Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (!h1Var.e()) {
                return null;
            }
            return new c1(H(), null, this);
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i11 < size) {
                obj = arrayList.get(i11);
                i11++;
                if (!(((Throwable) obj) instanceof CancellationException)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof u1) {
            int size2 = arrayList.size();
            while (true) {
                if (i10 >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i10);
                i10++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof u1)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean N() {
        return true;
    }

    public boolean O() {
        return this instanceof p;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [d9.k1, i9.j] */
    public final k1 P(y0 y0Var) {
        k1 d10 = y0Var.d();
        if (d10 == null) {
            if (y0Var instanceof n0) {
                return new i9.j();
            }
            if (y0Var instanceof e1) {
                e0((e1) y0Var);
                return null;
            }
            throw new IllegalStateException(("State should have list: " + y0Var).toString());
        }
        return d10;
    }

    public boolean Q(Throwable th) {
        return false;
    }

    public final void S(b1 b1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Q;
        m1 m1Var = m1.P;
        if (b1Var == null) {
            atomicReferenceFieldUpdater.set(this, m1Var);
            return;
        }
        b1Var.start();
        n y5 = b1Var.y(this);
        atomicReferenceFieldUpdater.set(this, y5);
        if (!(P.get(this) instanceof y0)) {
            y5.a();
            atomicReferenceFieldUpdater.set(this, m1Var);
        }
    }

    public final l0 T(boolean z3, e1 e1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        m1 m1Var;
        boolean z10;
        Throwable th;
        r rVar;
        boolean e;
        h1 h1Var;
        Throwable th2;
        e1Var.S = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = P;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z11 = obj instanceof n0;
            m1Var = m1.P;
            z10 = true;
            th = null;
            if (z11) {
                n0 n0Var = (n0) obj;
                if (n0Var.P) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, e1Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                d0(n0Var);
            } else if (obj instanceof y0) {
                y0 y0Var = (y0) obj;
                k1 d10 = y0Var.d();
                if (d10 == null) {
                    e0((e1) obj);
                } else {
                    if (e1Var.k()) {
                        if (y0Var instanceof h1) {
                            h1Var = (h1) y0Var;
                        } else {
                            h1Var = null;
                        }
                        if (h1Var != null) {
                            th2 = h1Var.b();
                        } else {
                            th2 = null;
                        }
                        if (th2 == null) {
                            e = d10.e(e1Var, 5);
                        } else if (z3) {
                            e1Var.l(th2);
                            return m1Var;
                        }
                    } else {
                        e = d10.e(e1Var, 1);
                    }
                    if (e) {
                        break;
                    }
                }
            } else {
                z10 = false;
                break;
            }
        }
        if (z10) {
            return e1Var;
        }
        if (z3) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof r) {
                rVar = (r) obj2;
            } else {
                rVar = null;
            }
            if (rVar != null) {
                th = rVar.f2968a;
            }
            e1Var.l(th);
        }
        return m1Var;
    }

    public final boolean U() {
        Object obj = P.get(this);
        if (!(obj instanceof r)) {
            if (!(obj instanceof h1) || !((h1) obj).e()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public boolean V() {
        return this instanceof f;
    }

    public final boolean W(Object obj) {
        Object h02;
        do {
            h02 = h0(P.get(this), obj);
            if (h02 == z.f2974d) {
                return false;
            }
            if (h02 == z.e) {
                return true;
            }
        } while (h02 == z.f2975f);
        s(h02);
        return true;
    }

    public final Object X(Object obj) {
        Object h02;
        r rVar;
        do {
            h02 = h0(P.get(this), obj);
            if (h02 == z.f2974d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                Throwable th = null;
                if (obj instanceof r) {
                    rVar = (r) obj;
                } else {
                    rVar = null;
                }
                if (rVar != null) {
                    th = rVar.f2968a;
                }
                throw new IllegalStateException(str, th);
            }
        } while (h02 == z.f2975f);
        return h02;
    }

    public String Y() {
        return getClass().getSimpleName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [c8.f, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.RuntimeException] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [d9.i1, java.lang.Object] */
    public final void a0(k1 k1Var, Throwable th) {
        k1Var.e(new i9.i(4), 4);
        Object obj = i9.j.P.get(k1Var);
        s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode", obj);
        i9.j jVar = (i9.j) obj;
        ?? r12 = 0;
        while (!jVar.equals(k1Var)) {
            if ((jVar instanceof e1) && ((e1) jVar).k()) {
                try {
                    ((e1) jVar).l(th);
                } catch (Throwable th2) {
                    if (r12 != 0) {
                        u8.b.a(r12, th2);
                    } else {
                        r12 = new RuntimeException("Exception in completion handler " + jVar + " for " + ((Object) this), th2);
                    }
                }
            }
            jVar = jVar.h();
            r12 = r12;
        }
        if (r12 != 0) {
            R(r12);
        }
        F(th);
    }

    @Override // d9.b1
    public boolean c() {
        Object obj = P.get(this);
        if ((obj instanceof y0) && ((y0) obj).c()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d9.k1, i9.j] */
    public final void d0(n0 n0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ?? jVar = new i9.j();
        x0 x0Var = jVar;
        if (!n0Var.P) {
            x0Var = new x0(jVar);
        }
        do {
            atomicReferenceFieldUpdater = P;
            if (atomicReferenceFieldUpdater.compareAndSet(this, n0Var, x0Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == n0Var);
    }

    @Override // d9.b1
    public void e(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new c1(H(), null, this);
        }
        E(cancellationException);
    }

    public final void e0(e1 e1Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        i9.j jVar = new i9.j();
        e1Var.getClass();
        i9.j.Q.set(jVar, e1Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = i9.j.P;
        atomicReferenceFieldUpdater2.set(jVar, e1Var);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(e1Var) != e1Var) {
                break;
            }
            while (!atomicReferenceFieldUpdater2.compareAndSet(e1Var, e1Var, jVar)) {
                if (atomicReferenceFieldUpdater2.get(e1Var) != e1Var) {
                    break;
                }
            }
            jVar.g(e1Var);
        }
        i9.j h6 = e1Var.h();
        do {
            atomicReferenceFieldUpdater = P;
            if (atomicReferenceFieldUpdater.compareAndSet(this, e1Var, h6)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == e1Var);
    }

    public final int f0(Object obj) {
        boolean z3 = obj instanceof n0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
        if (z3) {
            if (!((n0) obj).P) {
                n0 n0Var = z.f2979j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, n0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        return -1;
                    }
                }
                c0();
                return 1;
            }
            return 0;
        }
        if (obj instanceof x0) {
            k1 k1Var = ((x0) obj).P;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, k1Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            c0();
            return 1;
        }
        return 0;
    }

    public Object g() {
        Object obj = P.get(this);
        if (!(obj instanceof y0)) {
            if (!(obj instanceof r)) {
                return z.x(obj);
            }
            throw ((r) obj).f2968a;
        }
        throw new IllegalStateException("This job has not completed yet");
    }

    @Override // h8.f
    public final h8.g getKey() {
        return u.Q;
    }

    public final Object h0(Object obj, Object obj2) {
        Object obj3;
        h1 h1Var;
        boolean z3;
        r rVar;
        if (!(obj instanceof y0)) {
            return z.f2974d;
        }
        if (((obj instanceof n0) || (obj instanceof e1)) && !(obj instanceof o) && !(obj2 instanceof r)) {
            y0 y0Var = (y0) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
            if (obj2 instanceof y0) {
                obj3 = new z0((y0) obj2);
            } else {
                obj3 = obj2;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, y0Var, obj3)) {
                if (atomicReferenceFieldUpdater.get(this) != y0Var) {
                    return z.f2975f;
                }
            }
            b0(obj2);
            J(y0Var, obj2);
            return obj2;
        }
        y0 y0Var2 = (y0) obj;
        k1 P2 = P(y0Var2);
        if (P2 == null) {
            return z.f2975f;
        }
        Throwable th = null;
        if (y0Var2 instanceof h1) {
            h1Var = (h1) y0Var2;
        } else {
            h1Var = null;
        }
        if (h1Var == null) {
            h1Var = new h1(P2, null);
        }
        synchronized (h1Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h1.Q;
            if (atomicIntegerFieldUpdater.get(h1Var) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                return z.f2974d;
            }
            atomicIntegerFieldUpdater.set(h1Var, 1);
            if (h1Var != y0Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = P;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, y0Var2, h1Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != y0Var2) {
                        return z.f2975f;
                    }
                }
            }
            boolean e = h1Var.e();
            if (obj2 instanceof r) {
                rVar = (r) obj2;
            } else {
                rVar = null;
            }
            if (rVar != null) {
                h1Var.a(rVar.f2968a);
            }
            Throwable b10 = h1Var.b();
            if (!e) {
                th = b10;
            }
            if (th != null) {
                a0(P2, th);
            }
            o Z = Z(P2);
            if (Z != null && i0(h1Var, Z, obj2)) {
                return z.e;
            }
            P2.e(new i9.i(2), 2);
            o Z2 = Z(P2);
            if (Z2 != null && i0(h1Var, Z2, obj2)) {
                return z.e;
            }
            return L(h1Var, obj2);
        }
    }

    public final boolean i0(h1 h1Var, o oVar, Object obj) {
        while (z.o(oVar.T, false, new g1(this, h1Var, oVar, obj)) == m1.P) {
            oVar = Z(oVar);
            if (oVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // h8.h
    public final h8.h l(h8.g gVar) {
        return f2.f.D(this, gVar);
    }

    @Override // d9.b1
    public final l0 m(r8.c cVar) {
        return T(true, new m0(1, cVar));
    }

    @Override // h8.h
    public final Object n(Object obj, r8.e eVar) {
        return eVar.e(obj, this);
    }

    @Override // d9.b1
    public final Object o(h8.c cVar) {
        Object obj;
        c8.a0 a0Var;
        do {
            obj = P.get(this);
            boolean z3 = obj instanceof y0;
            a0Var = c8.a0.f1343a;
            if (!z3) {
                z.h(cVar.h());
                return a0Var;
            }
        } while (f0(obj) < 0);
        k kVar = new k(1, f2.f.B(cVar));
        kVar.s();
        kVar.x(new h(2, z.o(this, true, new m(kVar, 1))));
        Object r4 = kVar.r();
        i8.a aVar = i8.a.P;
        if (r4 != aVar) {
            r4 = a0Var;
        }
        if (r4 == aVar) {
            return r4;
        }
        return a0Var;
    }

    @Override // d9.b1
    public final boolean start() {
        int f02;
        do {
            f02 = f0(P.get(this));
            if (f02 == 0) {
                return false;
            }
        } while (f02 != 1);
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Y() + '{' + g0(P.get(this)) + '}');
        sb2.append('@');
        sb2.append(z.k(this));
        return sb2.toString();
    }

    @Override // d9.b1
    public final l0 u(boolean z3, boolean z10, r8.c cVar) {
        e1 m0Var;
        if (z3) {
            m0Var = new a1(cVar);
        } else {
            m0Var = new m0(1, cVar);
        }
        return T(z10, m0Var);
    }

    @Override // d9.b1
    public final CancellationException v() {
        Object obj = P.get(this);
        CancellationException cancellationException = null;
        if (obj instanceof h1) {
            Throwable b10 = ((h1) obj).b();
            if (b10 != null) {
                String concat = getClass().getSimpleName().concat(" is cancelling");
                if (b10 instanceof CancellationException) {
                    cancellationException = (CancellationException) b10;
                }
                if (cancellationException == null) {
                    if (concat == null) {
                        concat = H();
                    }
                    return new c1(concat, b10, this);
                }
                return cancellationException;
            }
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if (!(obj instanceof y0)) {
            if (obj instanceof r) {
                Throwable th = ((r) obj).f2968a;
                if (th instanceof CancellationException) {
                    cancellationException = (CancellationException) th;
                }
                if (cancellationException == null) {
                    return new c1(H(), th, this);
                }
                return cancellationException;
            }
            return new c1(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    public void x(Object obj) {
        s(obj);
    }

    @Override // d9.b1
    public final n y(i1 i1Var) {
        r rVar;
        r rVar2;
        o oVar = new o(i1Var);
        oVar.S = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = P;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof n0) {
                n0 n0Var = (n0) obj;
                if (n0Var.P) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, oVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                d0(n0Var);
            } else {
                boolean z3 = obj instanceof y0;
                m1 m1Var = m1.P;
                Throwable th = null;
                if (z3) {
                    k1 d10 = ((y0) obj).d();
                    if (d10 == null) {
                        e0((e1) obj);
                    } else if (!d10.e(oVar, 7)) {
                        boolean e = d10.e(oVar, 3);
                        Object obj2 = atomicReferenceFieldUpdater.get(this);
                        if (obj2 instanceof h1) {
                            th = ((h1) obj2).b();
                        } else {
                            if (obj2 instanceof r) {
                                rVar2 = (r) obj2;
                            } else {
                                rVar2 = null;
                            }
                            if (rVar2 != null) {
                                th = rVar2.f2968a;
                            }
                        }
                        oVar.l(th);
                        if (e) {
                            break loop0;
                        }
                        return m1Var;
                    }
                } else {
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof r) {
                        rVar = (r) obj3;
                    } else {
                        rVar = null;
                    }
                    if (rVar != null) {
                        th = rVar.f2968a;
                    }
                    oVar.l(th);
                    return m1Var;
                }
            }
        }
        return oVar;
    }

    public final Object z(j8.c cVar) {
        Object obj;
        do {
            obj = P.get(this);
            if (!(obj instanceof y0)) {
                if (!(obj instanceof r)) {
                    return z.x(obj);
                }
                throw ((r) obj).f2968a;
            }
        } while (f0(obj) < 0);
        f1 f1Var = new f1(f2.f.B(cVar), this);
        f1Var.s();
        int i10 = 2;
        f1Var.x(new h(i10, z.o(this, true, new m0(i10, f1Var))));
        Object r4 = f1Var.r();
        i8.a aVar = i8.a.P;
        return r4;
    }

    public void c0() {
    }

    public void R(c8.f fVar) {
        throw fVar;
    }

    public void b0(Object obj) {
    }

    public void s(Object obj) {
    }
}
