package d9;

import com.oxprobabillity.hardtack.xk;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class z {

    /* renamed from: a, reason: collision with root package name */
    public static final i9.t f2971a = new i9.t("RESUME_TOKEN", 0);

    /* renamed from: b, reason: collision with root package name */
    public static final i9.t f2972b = new i9.t("REMOVED_TASK", 0);

    /* renamed from: c, reason: collision with root package name */
    public static final i9.t f2973c = new i9.t("CLOSED_EMPTY", 0);

    /* renamed from: d, reason: collision with root package name */
    public static final i9.t f2974d = new i9.t("COMPLETING_ALREADY", 0);
    public static final i9.t e = new i9.t("COMPLETING_WAITING_CHILDREN", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final i9.t f2975f = new i9.t("COMPLETING_RETRY", 0);

    /* renamed from: g, reason: collision with root package name */
    public static final i9.t f2976g = new i9.t("TOO_LATE_TO_CANCEL", 0);

    /* renamed from: h, reason: collision with root package name */
    public static final i9.t f2977h = new i9.t("SEALED", 0);

    /* renamed from: i, reason: collision with root package name */
    public static final n0 f2978i = new n0(false);

    /* renamed from: j, reason: collision with root package name */
    public static final n0 f2979j = new n0(true);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object A(long r6, r8.e r8, j8.c r9) {
        /*
            boolean r0 = r9 instanceof d9.w1
            if (r0 == 0) goto L13
            r0 = r9
            d9.w1 r0 = (d9.w1) r0
            int r1 = r0.U
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.U = r1
            goto L18
        L13:
            d9.w1 r0 = new d9.w1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.T
            i8.a r1 = i8.a.P
            int r2 = r0.U
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            a9.l r6 = r0.S
            za.b.H(r9)     // Catch: d9.u1 -> L29
            return r9
        L29:
            r7 = move-exception
            goto L57
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            za.b.H(r9)
            r4 = 0
            int r9 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r9 > 0) goto L3d
            goto L5d
        L3d:
            a9.l r9 = new a9.l
            r9.<init>()
            r0.S = r9     // Catch: d9.u1 -> L55
            r0.U = r3     // Catch: d9.u1 -> L55
            d9.v1 r2 = new d9.v1     // Catch: d9.u1 -> L55
            r2.<init>(r6, r0)     // Catch: d9.u1 -> L55
            r9.Q = r2     // Catch: d9.u1 -> L55
            java.lang.Object r6 = v(r2, r8)     // Catch: d9.u1 -> L55
            if (r6 != r1) goto L54
            return r1
        L54:
            return r6
        L55:
            r7 = move-exception
            r6 = r9
        L57:
            d9.b1 r8 = r7.P
            java.lang.Object r6 = r6.Q
            if (r8 != r6) goto L5f
        L5d:
            r6 = 0
            return r6
        L5f:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.z.A(long, r8.e, j8.c):java.lang.Object");
    }

    public static final Object B(m4.e eVar) {
        i9.g gVar;
        Object obj;
        h8.h hVar = eVar.Q;
        s8.j.c(hVar);
        h(hVar);
        h8.c B = f2.f.B(eVar);
        if (B instanceof i9.g) {
            gVar = (i9.g) B;
        } else {
            gVar = null;
        }
        c8.a0 a0Var = c8.a0.f1343a;
        if (gVar == null) {
            obj = a0Var;
        } else {
            t tVar = gVar.S;
            if (i9.b.j(tVar, hVar)) {
                gVar.U = a0Var;
                gVar.R = 1;
                tVar.J(hVar, gVar);
            } else {
                h8.h G = hVar.G(new h8.a(b2.Q));
                gVar.U = a0Var;
                gVar.R = 1;
                tVar.J(G, gVar);
            }
            obj = i8.a.P;
        }
        if (obj == i8.a.P) {
            return obj;
        }
        return a0Var;
    }

    public static final i9.d a(h8.h hVar) {
        if (hVar.C(u.Q) == null) {
            hVar = hVar.G(new d1(null));
        }
        return new i9.d(hVar);
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [d9.a, d9.d0] */
    public static d0 b(x xVar, h8.h hVar, r8.e eVar, int i10) {
        if ((i10 & 1) != 0) {
            hVar = h8.i.P;
        }
        y yVar = y.P;
        h8.h s10 = s(xVar, hVar);
        y yVar2 = y.P;
        ?? aVar = new a(s10, true);
        aVar.l0(yVar, aVar, eVar);
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object c(ArrayList arrayList, j8.i iVar) {
        if (arrayList.isEmpty()) {
            return d8.v.P;
        }
        c0[] c0VarArr = (c0[]) arrayList.toArray(new c0[0]);
        e eVar = new e(c0VarArr);
        k kVar = new k(1, f2.f.B(iVar));
        kVar.s();
        int length = c0VarArr.length;
        c[] cVarArr = new c[length];
        for (int i10 = 0; i10 < length; i10++) {
            l1 l1Var = c0VarArr[i10];
            ((i1) l1Var).start();
            c cVar = new c(eVar, kVar);
            cVar.U = o(l1Var, true, cVar);
            cVarArr[i10] = cVar;
        }
        d dVar = new d(cVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            c cVar2 = cVarArr[i11];
            cVar2.getClass();
            c.W.set(cVar2, dVar);
        }
        if (!(k.V.get(kVar) instanceof n1)) {
            dVar.b();
        } else {
            kVar.x(dVar);
        }
        Object r4 = kVar.r();
        i8.a aVar = i8.a.P;
        return r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(j8.c r4) {
        /*
            boolean r0 = r4 instanceof d9.f0
            if (r0 == 0) goto L13
            r0 = r4
            d9.f0 r0 = (d9.f0) r0
            int r1 = r0.T
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.T = r1
            goto L18
        L13:
            d9.f0 r0 = new d9.f0
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.S
            i8.a r1 = i8.a.P
            int r2 = r0.T
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2b:
            za.b.H(r4)
            goto L47
        L2f:
            za.b.H(r4)
            r0.T = r3
            d9.k r4 = new d9.k
            h8.c r0 = f2.f.B(r0)
            r4.<init>(r3, r0)
            r4.s()
            java.lang.Object r4 = r4.r()
            if (r4 != r1) goto L47
            return
        L47:
            c8.f r4 = new c8.f
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: d9.z.d(j8.c):void");
    }

    public static final void e(x xVar, CancellationException cancellationException) {
        b1 b1Var = (b1) xVar.i().C(u.Q);
        if (b1Var != null) {
            b1Var.e(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + xVar).toString());
        }
    }

    public static final Object f(r8.e eVar, h8.c cVar) {
        i9.q qVar = new i9.q(cVar, cVar.h());
        Object M = f2.a.M(qVar, true, qVar, eVar);
        i8.a aVar = i8.a.P;
        return M;
    }

    public static final Object g(long j7, h8.c cVar) {
        if (j7 > 0) {
            k kVar = new k(1, f2.f.B(cVar));
            kVar.s();
            if (j7 < Long.MAX_VALUE) {
                j(kVar.T).z(j7, kVar);
            }
            Object r4 = kVar.r();
            if (r4 == i8.a.P) {
                return r4;
            }
        }
        return c8.a0.f1343a;
    }

    public static final void h(h8.h hVar) {
        b1 b1Var = (b1) hVar.C(u.Q);
        if (b1Var != null && !b1Var.c()) {
            throw b1Var.v();
        }
    }

    public static final h8.h i(h8.h hVar, h8.h hVar2, boolean z3) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) hVar.n(bool, new xk(24))).booleanValue();
        boolean booleanValue2 = ((Boolean) hVar2.n(bool, new xk(24))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return hVar.G(hVar2);
        }
        xk xkVar = new xk(25);
        h8.i iVar = h8.i.P;
        h8.h hVar3 = (h8.h) hVar.n(iVar, xkVar);
        Object obj = hVar2;
        if (booleanValue2) {
            obj = hVar2.n(iVar, new xk(26));
        }
        return hVar3.G((h8.h) obj);
    }

    public static final e0 j(h8.h hVar) {
        e0 e0Var;
        h8.f C = hVar.C(h8.d.P);
        if (C instanceof e0) {
            e0Var = (e0) C;
        } else {
            e0Var = null;
        }
        if (e0Var == null) {
            return b0.f2955a;
        }
        return e0Var;
    }

    public static final String k(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final b1 l(h8.h hVar) {
        b1 b1Var = (b1) hVar.C(u.Q);
        if (b1Var != null) {
            return b1Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + hVar).toString());
    }

    public static final k m(h8.c cVar) {
        k kVar;
        k kVar2;
        if (!(cVar instanceof i9.g)) {
            return new k(1, cVar);
        }
        i9.g gVar = (i9.g) cVar;
        i9.t tVar = i9.b.f4864c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i9.g.W;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            kVar = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar, tVar);
                kVar2 = null;
                break;
            }
            if (obj instanceof k) {
                while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, tVar)) {
                    if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                        break;
                    }
                }
                kVar2 = (k) obj;
                break loop0;
            }
            if (obj != tVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (kVar2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k.V;
            Object obj2 = atomicReferenceFieldUpdater2.get(kVar2);
            if ((obj2 instanceof q) && ((q) obj2).f2966d != null) {
                kVar2.n();
            } else {
                k.U.set(kVar2, 536870911);
                atomicReferenceFieldUpdater2.set(kVar2, b.f2954a);
                kVar = kVar2;
            }
            if (kVar != null) {
                return kVar;
            }
        }
        return new k(2, cVar);
    }

    public static final void n(h8.h hVar, Throwable th) {
        if (th instanceof g0) {
            th = ((g0) th).P;
        }
        try {
            v vVar = (v) hVar.C(u.P);
            if (vVar != null) {
                vVar.j(hVar, th);
            } else {
                i9.b.d(hVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                u8.b.a(runtimeException, th);
                th = runtimeException;
            }
            i9.b.d(hVar, th);
        }
    }

    public static final l0 o(b1 b1Var, boolean z3, e1 e1Var) {
        if (b1Var instanceof i1) {
            return ((i1) b1Var).T(z3, e1Var);
        }
        return b1Var.u(e1Var.k(), z3, new a8.b1(1, e1Var, e1.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0, 0, 4));
    }

    public static final boolean p(x xVar) {
        b1 b1Var = (b1) xVar.i().C(u.Q);
        if (b1Var != null) {
            return b1Var.c();
        }
        return true;
    }

    public static final boolean q(h8.h hVar) {
        b1 b1Var = (b1) hVar.C(u.Q);
        if (b1Var != null) {
            return b1Var.c();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [d9.p1, d9.a] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public static p1 r(x xVar, h8.h hVar, y yVar, r8.e eVar, int i10) {
        ?? r22;
        if ((i10 & 1) != 0) {
            hVar = h8.i.P;
        }
        if ((i10 & 2) != 0) {
            yVar = y.P;
        }
        h8.h s10 = s(xVar, hVar);
        if (yVar == y.Q) {
            r22 = new j1(s10, eVar);
        } else {
            r22 = new a(s10, true);
        }
        r22.l0(yVar, r22, eVar);
        return r22;
    }

    public static final h8.h s(x xVar, h8.h hVar) {
        h8.h i10 = i(xVar.i(), hVar, true);
        k9.e eVar = j0.f2961a;
        if (i10 != eVar && i10.C(h8.d.P) == null) {
            return i10.G(eVar);
        }
        return i10;
    }

    public static final Object t(Object obj) {
        if (obj instanceof r) {
            return za.b.d(((r) obj).f2968a);
        }
        return obj;
    }

    public static final void u(k kVar, h8.c cVar, boolean z3) {
        Object g5;
        y1 y1Var;
        Object obj = k.V.get(kVar);
        Throwable e10 = kVar.e(obj);
        if (e10 != null) {
            g5 = za.b.d(e10);
        } else {
            g5 = kVar.g(obj);
        }
        if (z3) {
            s8.j.d("null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>", cVar);
            i9.g gVar = (i9.g) cVar;
            j8.c cVar2 = gVar.T;
            Object obj2 = gVar.V;
            h8.h h6 = cVar2.h();
            Object n9 = i9.b.n(h6, obj2);
            if (n9 != i9.b.f4865d) {
                y1Var = y(cVar2, h6, n9);
            } else {
                y1Var = null;
            }
            try {
                cVar2.q(g5);
                if (y1Var != null && !y1Var.n0()) {
                    return;
                }
                i9.b.g(h6, n9);
                return;
            } catch (Throwable th) {
                if (y1Var == null || y1Var.n0()) {
                    i9.b.g(h6, n9);
                }
                throw th;
            }
        }
        cVar.q(g5);
    }

    public static final Object v(v1 v1Var, r8.e eVar) {
        o(v1Var, true, new m0(0, j(v1Var.S.h()).E(v1Var.T, v1Var, v1Var.R)));
        return f2.a.M(v1Var, false, v1Var, eVar);
    }

    public static final String w(h8.c cVar) {
        Object d10;
        if (cVar instanceof i9.g) {
            return ((i9.g) cVar).toString();
        }
        try {
            d10 = cVar + '@' + k(cVar);
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (c8.m.a(d10) != null) {
            d10 = cVar.getClass().getName() + '@' + k(cVar);
        }
        return (String) d10;
    }

    public static final Object x(Object obj) {
        z0 z0Var;
        y0 y0Var;
        if (obj instanceof z0) {
            z0Var = (z0) obj;
        } else {
            z0Var = null;
        }
        if (z0Var != null && (y0Var = z0Var.f2980a) != null) {
            return y0Var;
        }
        return obj;
    }

    public static final y1 y(h8.c cVar, h8.h hVar, Object obj) {
        y1 y1Var = null;
        if ((cVar instanceof j8.d) && hVar.C(z1.P) != null) {
            j8.d dVar = (j8.d) cVar;
            while (true) {
                if ((dVar instanceof h0) || (dVar = dVar.f()) == null) {
                    break;
                }
                if (dVar instanceof y1) {
                    y1Var = (y1) dVar;
                    break;
                }
            }
            if (y1Var != null) {
                y1Var.p0(hVar, obj);
            }
        }
        return y1Var;
    }

    public static final Object z(h8.h hVar, r8.e eVar, h8.c cVar) {
        h8.h i10;
        Object x10;
        h8.h h6 = cVar.h();
        if (!((Boolean) hVar.n(Boolean.FALSE, new xk(24))).booleanValue()) {
            i10 = h6.G(hVar);
        } else {
            i10 = i(h6, hVar, false);
        }
        h(i10);
        if (i10 == h6) {
            i9.q qVar = new i9.q(cVar, i10);
            x10 = f2.a.M(qVar, true, qVar, eVar);
        } else {
            h8.d dVar = h8.d.P;
            if (s8.j.b(i10.C(dVar), h6.C(dVar))) {
                y1 y1Var = new y1(cVar, i10);
                h8.h hVar2 = y1Var.R;
                Object n9 = i9.b.n(hVar2, null);
                try {
                    Object M = f2.a.M(y1Var, true, y1Var, eVar);
                    i9.b.g(hVar2, n9);
                    x10 = M;
                } catch (Throwable th) {
                    i9.b.g(hVar2, n9);
                    throw th;
                }
            } else {
                i9.q qVar2 = new i9.q(cVar, i10);
                try {
                    i9.b.h(f2.f.B(f2.f.k(qVar2, qVar2, eVar)), c8.a0.f1343a);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h0.T;
                    while (true) {
                        int i11 = atomicIntegerFieldUpdater.get(qVar2);
                        if (i11 != 0) {
                            if (i11 == 2) {
                                x10 = x(i1.P.get(qVar2));
                                if (x10 instanceof r) {
                                    throw ((r) x10).f2968a;
                                }
                            } else {
                                throw new IllegalStateException("Already suspended");
                            }
                        } else if (atomicIntegerFieldUpdater.compareAndSet(qVar2, 0, 1)) {
                            x10 = i8.a.P;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (th instanceof g0) {
                        th = ((g0) th).P;
                    }
                    qVar2.q(za.b.d(th));
                    throw th;
                }
            }
        }
        i8.a aVar = i8.a.P;
        return x10;
    }
}
