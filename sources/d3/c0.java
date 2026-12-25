package d3;

import android.os.Trace;
import x3.f0;
import x3.g1;
import x3.z0;
import y3.e1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c0 extends y2.q implements x3.i, x3.v, g1, w3.c, x3.j {

    /* renamed from: d0 */
    public final boolean f2813d0;

    /* renamed from: e0 */
    public final r8.e f2814e0;

    /* renamed from: f0 */
    public boolean f2815f0;

    /* renamed from: g0 */
    public boolean f2816g0;

    /* renamed from: h0 */
    public final int f2817h0;

    public c0(int i10, int i11, r8.e eVar) {
        i10 = (i11 & 1) != 0 ? 1 : i10;
        boolean z3 = (i11 & 2) == 0;
        eVar = (i11 & 4) != 0 ? null : eVar;
        this.f2813d0 = z3;
        this.f2814e0 = eVar;
        this.f2817h0 = i10;
    }

    public static /* synthetic */ boolean W0(c0 c0Var) {
        return c0Var.V0(7);
    }

    @Override // y2.q
    public final boolean D0() {
        return false;
    }

    @Override // y2.q
    public final void H0() {
        int ordinal = T0().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    return;
                }
            } else {
                l focusOwner = ((y3.t) x3.l.w(this)).getFocusOwner();
                c0 f10 = d.f(this);
                if (f10 != null && f10.f2813d0) {
                    p pVar = (p) focusOwner;
                    pVar.f2828a.B();
                    pVar.f2831d.a();
                    return;
                }
                return;
            }
        }
        p pVar2 = (p) ((y3.t) x3.l.w(this)).getFocusOwner();
        pVar2.c(8, true, false);
        if (this.f2813d0) {
            pVar2.f2828a.B();
        }
        pVar2.f2831d.a();
    }

    @Override // y2.q
    public final void I0() {
        if (T0().b()) {
            ((p) ((y3.t) x3.l.w(this)).getFocusOwner()).c(8, true, true);
        }
    }

    @Override // x3.g1
    public final void K() {
        U0();
    }

    public final boolean O0(int i10) {
        int ordinal = d.v(this, i10).ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return true;
                }
                if (ordinal != 3) {
                    throw new RuntimeException();
                }
                return false;
            }
            return false;
        }
        return d.w(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [m2.e] */
    public final void P0(a0 a0Var, a0 a0Var2) {
        z0 z0Var;
        r8.e eVar;
        p pVar = (p) ((y3.t) x3.l.w(this)).getFocusOwner();
        c0 g5 = pVar.g();
        if (!a0Var.equals(a0Var2) && (eVar = this.f2814e0) != null) {
            eVar.e(a0Var, a0Var2);
        }
        y2.q qVar = this.P;
        if (!qVar.f9666c0) {
            u3.a.b("visitAncestors called on an unattached node");
        }
        y2.q qVar2 = this.P;
        f0 v10 = x3.l.v(this);
        while (v10 != null) {
            if ((v10.v0.f9446f.S & 5120) != 0) {
                while (qVar2 != null) {
                    int i10 = qVar2.R;
                    if ((i10 & 5120) != 0) {
                        if (qVar2 == qVar || (i10 & 1024) == 0) {
                            if ((i10 & 4096) != 0) {
                                x3.k kVar = qVar2;
                                ?? r52 = 0;
                                while (kVar != 0) {
                                    if (kVar instanceof g) {
                                        g gVar = (g) kVar;
                                        if (g5 == pVar.g()) {
                                            gVar.d0(a0Var2);
                                        }
                                    } else if ((kVar.R & 4096) != 0 && (kVar instanceof x3.k)) {
                                        y2.q qVar3 = kVar.f9352e0;
                                        int i11 = 0;
                                        kVar = kVar;
                                        r52 = r52;
                                        while (qVar3 != null) {
                                            if ((qVar3.R & 4096) != 0) {
                                                i11++;
                                                r52 = r52;
                                                if (i11 == 1) {
                                                    kVar = qVar3;
                                                } else {
                                                    if (r52 == 0) {
                                                        r52 = new m2.e(new y2.q[16]);
                                                    }
                                                    if (kVar != 0) {
                                                        r52.b(kVar);
                                                        kVar = 0;
                                                    }
                                                    r52.b(qVar3);
                                                }
                                            }
                                            qVar3 = qVar3.U;
                                            kVar = kVar;
                                            r52 = r52;
                                        }
                                        if (i11 == 1) {
                                        }
                                    }
                                    kVar = x3.l.e(r52);
                                }
                            }
                        } else {
                            return;
                        }
                    }
                    qVar2 = qVar2.T;
                }
            }
            v10 = v10.u();
            if (v10 != null && (z0Var = v10.v0) != null) {
                qVar2 = z0Var.e;
            } else {
                qVar2 = null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, d3.t, d3.r] */
    /* JADX WARN: Type inference failed for: r5v10, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v8, types: [d3.u] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [m2.e] */
    public final t Q0() {
        boolean z3;
        boolean z10;
        z0 z0Var;
        ?? obj = new Object();
        obj.f2836a = true;
        v vVar = v.f2847b;
        obj.f2837b = vVar;
        obj.f2838c = vVar;
        obj.f2839d = vVar;
        obj.e = vVar;
        obj.f2840f = vVar;
        obj.f2841g = vVar;
        obj.f2842h = vVar;
        obj.f2843i = vVar;
        obj.f2844j = s.R;
        obj.f2845k = s.S;
        obj.f2846l = q.f2835a;
        int i10 = this.f2817h0;
        if (i10 == 1) {
            z3 = true;
        } else if (i10 == 0) {
            if (((n3.a) ((n3.c) ((n3.b) x3.l.h(this, e1.f9704m))).f6817a.getValue()).f6816a == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            z3 = !z10;
        } else if (i10 == 2) {
            z3 = false;
        } else {
            throw new IllegalStateException("Unknown Focusability");
        }
        obj.f2836a = z3;
        y2.q qVar = this.P;
        if (!qVar.f9666c0) {
            u3.a.b("visitAncestors called on an unattached node");
        }
        y2.q qVar2 = this.P;
        f0 v10 = x3.l.v(this);
        loop0: while (v10 != null) {
            if ((v10.v0.f9446f.S & 3072) != 0) {
                while (qVar2 != null) {
                    int i11 = qVar2.R;
                    if ((i11 & 3072) != 0) {
                        if (qVar2 != qVar && (i11 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i11 & 2048) != 0) {
                            x3.k kVar = qVar2;
                            ?? r72 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof u) {
                                    ((u) kVar).R(obj);
                                } else if ((kVar.R & 2048) != 0 && (kVar instanceof x3.k)) {
                                    y2.q qVar3 = kVar.f9352e0;
                                    int i12 = 0;
                                    kVar = kVar;
                                    r72 = r72;
                                    while (qVar3 != null) {
                                        if ((qVar3.R & 2048) != 0) {
                                            i12++;
                                            r72 = r72;
                                            if (i12 == 1) {
                                                kVar = qVar3;
                                            } else {
                                                if (r72 == 0) {
                                                    r72 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r72.b(kVar);
                                                    kVar = 0;
                                                }
                                                r72.b(qVar3);
                                            }
                                        }
                                        qVar3 = qVar3.U;
                                        kVar = kVar;
                                        r72 = r72;
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                kVar = x3.l.e(r72);
                            }
                        }
                    }
                    qVar2 = qVar2.T;
                }
            }
            v10 = v10.u();
            if (v10 != null && (z0Var = v10.v0) != null) {
                qVar2 = z0Var.e;
            } else {
                qVar2 = null;
            }
        }
        return obj;
    }

    public final e3.c R0(v3.u uVar) {
        e3.c cVar = Q0().f2846l;
        if (cVar != q.f2835a) {
            if (uVar == null) {
                return cVar;
            }
            return cVar.j(uVar.D(x3.l.u(this), 0L));
        }
        if (uVar != null) {
            return uVar.K(x3.l.u(this), false);
        }
        return g0.d.a(0L, f2.b.G(x3.l.u(this).R));
    }

    public final n1.p S0() {
        z0 z0Var;
        Object obj;
        if (!this.P.f9666c0) {
            u3.a.b("visitAncestors called on an unattached node");
        }
        y2.q qVar = this.P.T;
        f0 v10 = x3.l.v(this);
        while (true) {
            if (v10 == null) {
                break;
            }
            if ((v10.v0.f9446f.S & 8388640) != 0) {
                while (qVar != null) {
                    int i10 = qVar.R;
                    if ((i10 & 8388640) != 0) {
                        if ((8388608 & i10) != 0) {
                            if (!(qVar instanceof n1.p)) {
                                if (qVar instanceof x3.k) {
                                    qVar = null;
                                    for (y2.q qVar2 = ((x3.k) qVar).f9352e0; qVar2 != null; qVar2 = qVar2.U) {
                                        if (qVar2 instanceof n1.p) {
                                            qVar = qVar2;
                                        }
                                    }
                                } else {
                                    qVar = null;
                                }
                            }
                            n1.p pVar = (n1.p) qVar;
                            if (pVar != null) {
                                return pVar;
                            }
                        } else if ((i10 & 32) != 0) {
                            if (qVar instanceof w3.c) {
                                obj = qVar;
                            } else if (qVar instanceof x3.k) {
                                obj = null;
                                for (y2.q qVar3 = ((x3.k) qVar).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                    if (qVar3 instanceof w3.c) {
                                        obj = qVar3;
                                    }
                                }
                            } else {
                                obj = null;
                            }
                            w3.c cVar = (w3.c) obj;
                            if (cVar != null) {
                                cVar.f().getClass();
                            }
                        }
                    }
                    qVar = qVar.T;
                }
            }
            v10 = v10.u();
            if (v10 != null && (z0Var = v10.v0) != null) {
                qVar = z0Var.e;
            } else {
                qVar = null;
            }
        }
        return null;
    }

    public final a0 T0() {
        z0 z0Var;
        if (!this.f9666c0) {
            return a0.R;
        }
        c0 g5 = ((p) ((y3.t) x3.l.w(this)).getFocusOwner()).g();
        if (g5 == null) {
            return a0.R;
        }
        if (this == g5) {
            return a0.P;
        }
        if (g5.f9666c0) {
            if (!g5.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            y2.q qVar = g5.P.T;
            f0 v10 = x3.l.v(g5);
            while (v10 != null) {
                if ((v10.v0.f9446f.S & 1024) != 0) {
                    while (qVar != null) {
                        if ((qVar.R & 1024) != 0) {
                            y2.q qVar2 = qVar;
                            m2.e eVar = null;
                            while (qVar2 != null) {
                                if (qVar2 instanceof c0) {
                                    if (this == ((c0) qVar2)) {
                                        return a0.Q;
                                    }
                                } else if ((qVar2.R & 1024) != 0 && (qVar2 instanceof x3.k)) {
                                    int i10 = 0;
                                    for (y2.q qVar3 = ((x3.k) qVar2).f9352e0; qVar3 != null; qVar3 = qVar3.U) {
                                        if ((qVar3.R & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                qVar2 = qVar3;
                                            } else {
                                                if (eVar == null) {
                                                    eVar = new m2.e(new y2.q[16]);
                                                }
                                                if (qVar2 != null) {
                                                    eVar.b(qVar2);
                                                    qVar2 = null;
                                                }
                                                eVar.b(qVar3);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                qVar2 = x3.l.e(eVar);
                            }
                        }
                        qVar = qVar.T;
                    }
                }
                v10 = v10.u();
                if (v10 != null && (z0Var = v10.v0) != null) {
                    qVar = z0Var.e;
                } else {
                    qVar = null;
                }
            }
        }
        return a0.R;
    }

    public final void U0() {
        int ordinal = T0().ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        throw new RuntimeException();
                    }
                    return;
                }
            } else {
                return;
            }
        }
        a9.l lVar = new a9.l();
        x3.l.r(this, new c3.b(2, lVar, this));
        Object obj = lVar.Q;
        if (obj != null) {
            if (!((r) obj).a()) {
                ((p) ((y3.t) x3.l.w(this)).getFocusOwner()).c(8, true, true);
                return;
            }
            return;
        }
        s8.j.k("focusProperties");
        throw null;
    }

    public final boolean V0(int i10) {
        boolean h6;
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            if (Q0().f2836a) {
                h6 = O0(i10);
            } else {
                h6 = d.h(this, i10, new o(i10, 2));
            }
            return h6;
        } finally {
            Trace.endSection();
        }
    }

    @Override // x3.v
    public final void w0(v3.u uVar) {
    }
}
