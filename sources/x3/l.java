package x3;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    public static final i1 f9353a = new i1(1);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [r8.c] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void A(j jVar, String str, r8.c cVar) {
        z1 z1Var;
        y2.q qVar = (y2.q) jVar;
        if (!qVar.P.f9666c0) {
            u3.a.b("visitSubtreeIf called on an unattached node");
        }
        m2.e eVar = new m2.e(new y2.q[16]);
        y2.q qVar2 = qVar.P;
        y2.q qVar3 = qVar2.U;
        if (qVar3 == null) {
            b(eVar, qVar2);
        } else {
            eVar.b(qVar3);
        }
        while (true) {
            int i10 = eVar.R;
            if (i10 != 0) {
                y2.q qVar4 = (y2.q) eVar.k(i10 - 1);
                if ((qVar4.S & 262144) != 0) {
                    for (y2.q qVar5 = qVar4; qVar5 != null && qVar5.f9666c0; qVar5 = qVar5.U) {
                        if ((qVar5.R & 262144) != 0) {
                            k kVar = qVar5;
                            ?? r62 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof a2) {
                                    a2 a2Var = (a2) kVar;
                                    if (str.equals(a2Var.l())) {
                                        z1Var = (z1) cVar.g(a2Var);
                                    } else {
                                        z1Var = z1.P;
                                    }
                                    if (z1Var != z1.R) {
                                        if (z1Var == z1.Q) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((kVar.R & 262144) != 0 && (kVar instanceof k)) {
                                    y2.q qVar6 = kVar.f9352e0;
                                    int i11 = 0;
                                    kVar = kVar;
                                    r62 = r62;
                                    while (qVar6 != null) {
                                        if ((qVar6.R & 262144) != 0) {
                                            i11++;
                                            r62 = r62;
                                            if (i11 == 1) {
                                                kVar = qVar6;
                                            } else {
                                                if (r62 == 0) {
                                                    r62 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r62.b(kVar);
                                                    kVar = 0;
                                                }
                                                r62.b(qVar6);
                                            }
                                        }
                                        qVar6 = qVar6.U;
                                        kVar = kVar;
                                        r62 = r62;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                kVar = e(r62);
                            }
                        }
                    }
                }
                b(eVar, qVar4);
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [r8.c] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static final void B(a2 a2Var, r8.c cVar) {
        z1 z1Var;
        y2.q qVar = (y2.q) a2Var;
        if (!qVar.P.f9666c0) {
            u3.a.b("visitSubtreeIf called on an unattached node");
        }
        m2.e eVar = new m2.e(new y2.q[16]);
        y2.q qVar2 = qVar.P;
        y2.q qVar3 = qVar2.U;
        if (qVar3 == null) {
            b(eVar, qVar2);
        } else {
            eVar.b(qVar3);
        }
        while (true) {
            int i10 = eVar.R;
            if (i10 != 0) {
                y2.q qVar4 = (y2.q) eVar.k(i10 - 1);
                if ((qVar4.S & 262144) != 0) {
                    for (y2.q qVar5 = qVar4; qVar5 != null && qVar5.f9666c0; qVar5 = qVar5.U) {
                        if ((qVar5.R & 262144) != 0) {
                            k kVar = qVar5;
                            ?? r72 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof a2) {
                                    a2 a2Var2 = (a2) kVar;
                                    if (s8.j.b(a2Var.l(), a2Var2.l()) && a2Var.getClass() == a2Var2.getClass()) {
                                        z1Var = (z1) cVar.g(a2Var2);
                                    } else {
                                        z1Var = z1.P;
                                    }
                                    if (z1Var != z1.R) {
                                        if (z1Var == z1.Q) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((kVar.R & 262144) != 0 && (kVar instanceof k)) {
                                    y2.q qVar6 = kVar.f9352e0;
                                    int i11 = 0;
                                    kVar = kVar;
                                    r72 = r72;
                                    while (qVar6 != null) {
                                        if ((qVar6.R & 262144) != 0) {
                                            i11++;
                                            r72 = r72;
                                            if (i11 == 1) {
                                                kVar = qVar6;
                                            } else {
                                                if (r72 == 0) {
                                                    r72 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r72.b(kVar);
                                                    kVar = 0;
                                                }
                                                r72.b(qVar6);
                                            }
                                        }
                                        qVar6 = qVar6.U;
                                        kVar = kVar;
                                        r72 = r72;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                kVar = e(r72);
                            }
                        }
                    }
                }
                b(eVar, qVar4);
            } else {
                return;
            }
        }
    }

    public static final long a(float f10, boolean z3, boolean z10) {
        long j7;
        long floatToRawIntBits = Float.floatToRawIntBits(f10);
        long j9 = 0;
        if (z3) {
            j7 = 1;
        } else {
            j7 = 0;
        }
        if (z10) {
            j9 = 2;
        }
        return ((j7 | j9) & 4294967295L) | (floatToRawIntBits << 32);
    }

    public static final void b(m2.e eVar, y2.q qVar) {
        m2.e y5 = v(qVar).y();
        int i10 = y5.R - 1;
        Object[] objArr = y5.P;
        if (i10 < objArr.length) {
            while (i10 >= 0) {
                eVar.b(((f0) objArr[i10]).v0.f9446f);
                i10--;
            }
        }
    }

    public static final int c(n0 n0Var, v3.a aVar) {
        long H0;
        n0 y02 = n0Var.y0();
        if (y02 == null) {
            u3.a.b("Child of " + n0Var + " cannot be null when calculating alignment line");
        }
        if (n0Var.F0().d().containsKey(aVar)) {
            Integer num = (Integer) n0Var.F0().d().get(aVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int d02 = y02.d0(aVar);
            if (d02 != Integer.MIN_VALUE) {
                y02.Y = true;
                n0Var.Z = true;
                n0Var.L0();
                y02.Y = false;
                n0Var.Z = false;
                if (aVar instanceof v3.k) {
                    H0 = y02.H0() & 4294967295L;
                } else {
                    H0 = y02.H0() >> 32;
                }
                return d02 + ((int) H0);
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final y2.q d(j jVar, int i10) {
        y2.q qVar = ((y2.q) jVar).P.U;
        if (qVar != null && (qVar.S & i10) != 0) {
            while (qVar != null) {
                int i11 = qVar.R;
                if ((i11 & 2) == 0) {
                    if ((i11 & i10) != 0) {
                        return qVar;
                    }
                    qVar = qVar.U;
                } else {
                    return null;
                }
            }
            return null;
        }
        return null;
    }

    public static final y2.q e(m2.e eVar) {
        int i10;
        if (eVar != null && (i10 = eVar.R) != 0) {
            return (y2.q) eVar.k(i10 - 1);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final w f(y2.q qVar) {
        if ((qVar.R & 2) != 0) {
            if (qVar instanceof w) {
                return (w) qVar;
            }
            if (qVar instanceof k) {
                y2.q qVar2 = ((k) qVar).f9352e0;
                while (qVar2 != 0) {
                    if (qVar2 instanceof w) {
                        return (w) qVar2;
                    }
                    if ((qVar2 instanceof k) && (qVar2.R & 2) != 0) {
                        qVar2 = ((k) qVar2).f9352e0;
                    } else {
                        qVar2 = qVar2.U;
                    }
                }
            }
        }
        return null;
    }

    public static final int g(long j7, long j9) {
        boolean o10 = o(j7);
        if (o10 != o(j9)) {
            if (!o10) {
                return 1;
            }
            return -1;
        }
        int signum = (int) Math.signum(j(j7) - j(j9));
        if (Math.min(j(j7), j(j9)) >= 0.0f && n(j7) != n(j9)) {
            if (!n(j7)) {
                return 1;
            }
            return -1;
        }
        return signum;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object h(i iVar, k2.r1 r1Var) {
        if (!((y2.q) iVar).P.f9666c0) {
            u3.a.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        s2.h hVar = (s2.h) v(iVar).f9308r0;
        hVar.getClass();
        return k2.s.y(hVar, r1Var);
    }

    public static final ArrayList i(v3.p pVar) {
        List m10;
        s8.j.d("null cannot be cast to non-null type androidx.compose.ui.node.MeasureScopeWithLayoutNode", pVar);
        f0 E0 = ((n0) pVar).E0();
        boolean p5 = p(E0);
        m2.b bVar = (m2.b) E0.o();
        m2.e eVar = (m2.e) bVar.Q;
        ArrayList arrayList = new ArrayList(eVar.R);
        int i10 = eVar.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var = (f0) bVar.get(i11);
            if (p5) {
                m10 = f0Var.l();
            } else {
                m10 = f0Var.m();
            }
            arrayList.add(m10);
        }
        return arrayList;
    }

    public static final float j(long j7) {
        return Float.intBitsToFloat((int) (j7 >> 32));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void k(n nVar) {
        if (((y2.q) nVar).P.f9666c0) {
            t(nVar, 1).e1();
        }
    }

    public static final void l(w wVar) {
        v(wVar).E();
    }

    public static final void m(v1 v1Var) {
        v(v1Var).F();
    }

    public static final boolean n(long j7) {
        if ((j7 & 2) != 0) {
            return true;
        }
        return false;
    }

    public static final boolean o(long j7) {
        if ((j7 & 1) != 0) {
            return true;
        }
        return false;
    }

    public static final boolean p(f0 f0Var) {
        int ordinal = f0Var.f9312w0.f9336d.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal != 3) {
                        if (ordinal == 4) {
                            f0 u10 = f0Var.u();
                            if (u10 != null) {
                                return p(u10);
                            }
                            throw new IllegalArgumentException("no parent for idle node");
                        }
                        throw new RuntimeException();
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean q(f0 f0Var) {
        f0 f0Var2;
        if (f0Var.X != null) {
            f0 u10 = f0Var.u();
            if (u10 != null) {
                f0Var2 = u10.X;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null || f0Var.f9312w0.f9334b) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void r(y2.q qVar, r8.a aVar) {
        h1 h1Var = qVar.V;
        if (h1Var == null) {
            h1Var = new h1((g1) qVar);
            qVar.V = h1Var;
        }
        o1 snapshotObserver = ((y3.t) w(qVar)).getSnapshotObserver();
        snapshotObserver.f9372a.c(h1Var, d.V, aVar);
    }

    public static final void s(j jVar) {
        z2.c cVar;
        f0 v10 = v(jVar);
        if (!v10.f9300j0 && (cVar = ((y3.t) i0.a(v10)).D0) != null) {
            cVar.S.f3878a.m(v10.Q, new z2.b(cVar, v10));
        }
    }

    public static final c1 t(j jVar, int i10) {
        c1 c1Var = ((y2.q) jVar).P.W;
        s8.j.c(c1Var);
        if (c1Var.X0() == jVar && d1.g(i10)) {
            c1 c1Var2 = c1Var.f9265e0;
            s8.j.c(c1Var2);
            return c1Var2;
        }
        return c1Var;
    }

    public static final c1 u(j jVar) {
        if (!((y2.q) jVar).P.f9666c0) {
            u3.a.b("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
        }
        c1 t3 = t(jVar, 2);
        if (!t3.X0().f9666c0) {
            u3.a.b("LayoutCoordinates is not attached.");
        }
        return t3;
    }

    public static final f0 v(j jVar) {
        c1 c1Var = ((y2.q) jVar).P.W;
        if (c1Var != null) {
            return c1Var.f9264d0;
        }
        throw e2.a.c("Cannot obtain node coordinator. Is the Modifier.Node attached?");
    }

    public static final m1 w(j jVar) {
        m1 m1Var = v(jVar).f9294d0;
        if (m1Var != null) {
            return m1Var;
        }
        throw e2.a.c("This node does not have an owner.");
    }

    public static final View x(j jVar) {
        if (!((y2.q) jVar).P.f9666c0) {
            u3.a.b("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) i0.a(v(jVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [r8.c] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    public static final void y(j jVar, Object obj, r8.c cVar) {
        z0 z0Var;
        boolean z3;
        boolean z10;
        y2.q qVar = (y2.q) jVar;
        if (!qVar.P.f9666c0) {
            u3.a.b("visitAncestors called on an unattached node");
        }
        y2.q qVar2 = qVar.P.T;
        f0 v10 = v(jVar);
        while (v10 != null) {
            if ((v10.v0.f9446f.S & 262144) != 0) {
                while (qVar2 != null) {
                    if ((qVar2.R & 262144) != 0) {
                        k kVar = qVar2;
                        ?? r4 = 0;
                        while (kVar != 0) {
                            boolean z11 = true;
                            if (kVar instanceof a2) {
                                a2 a2Var = (a2) kVar;
                                if (obj.equals(a2Var.l())) {
                                    z11 = ((Boolean) cVar.g(a2Var)).booleanValue();
                                }
                                if (!z11) {
                                    return;
                                }
                            } else {
                                if ((kVar.R & 262144) != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3 && (kVar instanceof k)) {
                                    y2.q qVar3 = kVar.f9352e0;
                                    int i10 = 0;
                                    kVar = kVar;
                                    r4 = r4;
                                    while (qVar3 != null) {
                                        if ((qVar3.R & 262144) != 0) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            i10++;
                                            r4 = r4;
                                            if (i10 == 1) {
                                                kVar = qVar3;
                                            } else {
                                                if (r4 == 0) {
                                                    r4 = new m2.e(new y2.q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r4.b(kVar);
                                                    kVar = 0;
                                                }
                                                r4.b(qVar3);
                                            }
                                        }
                                        qVar3 = qVar3.U;
                                        kVar = kVar;
                                        r4 = r4;
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            kVar = e(r4);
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
    /* JADX WARN: Type inference failed for: r11v0, types: [x3.j, x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v0, types: [r8.c] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static final void z(a2 a2Var, r8.c cVar) {
        z0 z0Var;
        boolean z3;
        boolean z10;
        y2.q qVar = (y2.q) a2Var;
        if (!qVar.P.f9666c0) {
            u3.a.b("visitAncestors called on an unattached node");
        }
        y2.q qVar2 = qVar.P.T;
        f0 v10 = v(a2Var);
        while (v10 != null) {
            if ((v10.v0.f9446f.S & 262144) != 0) {
                while (qVar2 != null) {
                    if ((qVar2.R & 262144) != 0) {
                        k kVar = qVar2;
                        ?? r52 = 0;
                        while (kVar != 0) {
                            boolean z11 = true;
                            if (kVar instanceof a2) {
                                a2 a2Var2 = (a2) kVar;
                                if (s8.j.b(a2Var.l(), a2Var2.l()) && a2Var.getClass() == a2Var2.getClass()) {
                                    z11 = ((Boolean) cVar.g(a2Var2)).booleanValue();
                                }
                                if (!z11) {
                                    return;
                                }
                            } else {
                                if ((kVar.R & 262144) != 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3 && (kVar instanceof k)) {
                                    y2.q qVar3 = kVar.f9352e0;
                                    int i10 = 0;
                                    kVar = kVar;
                                    r52 = r52;
                                    while (qVar3 != null) {
                                        if ((qVar3.R & 262144) != 0) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        if (z10) {
                                            i10++;
                                            r52 = r52;
                                            if (i10 == 1) {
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
                                    if (i10 == 1) {
                                    }
                                }
                            }
                            kVar = e(r52);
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
}
