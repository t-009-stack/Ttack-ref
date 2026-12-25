package x3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d1 {

    /* renamed from: a, reason: collision with root package name */
    public static final y0.c0 f9289a;

    static {
        y0.c0 c0Var = y0.l0.f9589a;
        f9289a = new y0.c0();
    }

    public static final void a(y2.q qVar, int i10, int i11) {
        if (qVar instanceof k) {
            k kVar = (k) qVar;
            int i12 = kVar.f9351d0;
            b(qVar, i12 & i10, i11);
            int i13 = (~i12) & i10;
            for (y2.q qVar2 = kVar.f9352e0; qVar2 != null; qVar2 = qVar2.U) {
                a(qVar2, i13, i11);
            }
            return;
        }
        b(qVar, i10 & qVar.R, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(y2.q qVar, int i10, int i11) {
        if (i11 != 0 || qVar.D0()) {
            if ((i10 & 2) != 0 && (qVar instanceof w)) {
                l.l((w) qVar);
                if (i11 == 2) {
                    l.t(qVar, 2).j1();
                }
            }
            if ((i10 & 128) != 0 && i11 != 2) {
                l.v(qVar).E();
            }
            if ((4194304 & i10) != 0 && i11 != 2) {
                l.v(qVar).W(false);
            }
            if ((i10 & 256) != 0 && (qVar instanceof o)) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        l.v(qVar).c0(r0.F0 - 1);
                    }
                } else {
                    f0 v10 = l.v(qVar);
                    v10.c0(v10.F0 + 1);
                }
                if (i11 != 2) {
                    f0 v11 = l.v(qVar);
                    if (v11.F0 != 0 && !v11.p() && !v11.q() && !v11.E0) {
                        y3.t tVar = (y3.t) i0.a(v11);
                        j1 j1Var = tVar.M0.e;
                        j1Var.getClass();
                        if (v11.F0 > 0) {
                            ((m2.e) j1Var.f9349a).b(v11);
                            v11.E0 = true;
                        }
                        tVar.C(null);
                    }
                }
            }
            if ((i10 & 4) != 0 && (qVar instanceof n)) {
                l.k((n) qVar);
            }
            if ((i10 & 8) != 0 && (qVar instanceof v1)) {
                l.v(qVar).f9298h0 = true;
            }
            if ((i10 & 64) != 0 && (qVar instanceof p1)) {
                j0 j0Var = l.v((p1) qVar).f9312w0;
                j0Var.f9347p.f9418f0 = true;
                r0 r0Var = j0Var.f9348q;
                if (r0Var != null) {
                    r0Var.f9390l0 = true;
                }
            }
            if ((i10 & 2048) != 0 && (qVar instanceof d3.u)) {
                d3.u uVar = (d3.u) qVar;
                c.f9262b = null;
                uVar.R(c.f9261a);
                if (c.f9262b != null) {
                    y2.q qVar2 = (y2.q) uVar;
                    if (!qVar2.P.f9666c0) {
                        u3.a.b("visitChildren called on an unattached node");
                    }
                    m2.e eVar = new m2.e(new y2.q[16]);
                    y2.q qVar3 = qVar2.P;
                    y2.q qVar4 = qVar3.U;
                    if (qVar4 == null) {
                        l.b(eVar, qVar3);
                    } else {
                        eVar.b(qVar4);
                    }
                    while (true) {
                        int i12 = eVar.R;
                        if (i12 == 0) {
                            break;
                        }
                        y2.q qVar5 = (y2.q) eVar.k(i12 - 1);
                        if ((qVar5.S & 1024) == 0) {
                            l.b(eVar, qVar5);
                        } else {
                            while (true) {
                                if (qVar5 == null) {
                                    break;
                                }
                                if ((qVar5.R & 1024) != 0) {
                                    m2.e eVar2 = null;
                                    while (qVar5 != null) {
                                        if (qVar5 instanceof d3.c0) {
                                            d3.c0 c0Var = (d3.c0) qVar5;
                                            d3.i iVar = ((d3.p) ((y3.t) l.w(c0Var)).getFocusOwner()).f2831d;
                                            if (iVar.f2825c.a(c0Var)) {
                                                iVar.a();
                                            }
                                        } else if ((qVar5.R & 1024) != 0 && (qVar5 instanceof k)) {
                                            int i13 = 0;
                                            for (y2.q qVar6 = ((k) qVar5).f9352e0; qVar6 != null; qVar6 = qVar6.U) {
                                                if ((qVar6.R & 1024) != 0) {
                                                    i13++;
                                                    if (i13 == 1) {
                                                        qVar5 = qVar6;
                                                    } else {
                                                        if (eVar2 == null) {
                                                            eVar2 = new m2.e(new y2.q[16]);
                                                        }
                                                        if (qVar5 != null) {
                                                            eVar2.b(qVar5);
                                                            qVar5 = null;
                                                        }
                                                        eVar2.b(qVar6);
                                                    }
                                                }
                                            }
                                            if (i13 == 1) {
                                            }
                                        }
                                        qVar5 = l.e(eVar2);
                                    }
                                } else {
                                    qVar5 = qVar5.U;
                                }
                            }
                        }
                    }
                }
            }
            if ((i10 & 4096) != 0 && (qVar instanceof d3.g)) {
                d3.g gVar = (d3.g) qVar;
                d3.i iVar2 = ((d3.p) ((y3.t) l.w(gVar)).getFocusOwner()).f2831d;
                if (iVar2.f2826d.a(gVar)) {
                    iVar2.a();
                }
            }
        }
    }

    public static final void c(y2.q qVar) {
        if (!qVar.f9666c0) {
            u3.a.b("autoInvalidateUpdatedNode called on unattached node");
        }
        a(qVar, -1, 0);
    }

    public static final int d(y2.p pVar) {
        int i10;
        if (pVar instanceof v3.z) {
            i10 = 3;
        } else {
            i10 = 1;
        }
        if (pVar instanceof c3.g) {
            i10 |= 4;
        }
        if (pVar instanceof f4.o) {
            i10 |= 8;
        }
        if (pVar instanceof r3.a0) {
            i10 |= 16;
        }
        if (pVar instanceof v3.y0) {
            i10 |= 64;
        }
        if (pVar instanceof c4.a) {
            return 524288 | i10;
        }
        return i10;
    }

    public static final int e(y2.q qVar) {
        int i10;
        int i11 = qVar.R;
        if (i11 != 0) {
            return i11;
        }
        Class<?> cls = qVar.getClass();
        y0.c0 c0Var = f9289a;
        int d10 = c0Var.d(cls);
        if (d10 >= 0) {
            return c0Var.f9556c[d10];
        }
        if (qVar instanceof w) {
            i10 = 3;
        } else {
            i10 = 1;
        }
        if (qVar instanceof n) {
            i10 |= 4;
        }
        if (qVar instanceof v1) {
            i10 |= 8;
        }
        if (qVar instanceof r1) {
            i10 |= 16;
        }
        if (qVar instanceof w3.c) {
            i10 |= 32;
        }
        if (qVar instanceof p1) {
            i10 |= 64;
        }
        if (qVar instanceof v3.x0) {
            i10 |= 128;
        } else if (qVar instanceof v) {
            i10 |= 4194432;
        }
        if (qVar instanceof o) {
            i10 |= 256;
        }
        if (qVar instanceof d3.c0) {
            i10 |= 1024;
        }
        if (qVar instanceof d3.u) {
            i10 |= 2048;
        }
        if (qVar instanceof d3.g) {
            i10 |= 4096;
        }
        if (qVar instanceof p3.e) {
            i10 |= 8192;
        }
        if (qVar instanceof y3.k) {
            i10 |= 16384;
        }
        if (qVar instanceof i) {
            i10 |= 32768;
        }
        if (qVar instanceof a2) {
            i10 |= 262144;
        }
        if (qVar instanceof c4.a) {
            i10 |= 524288;
        }
        if (qVar instanceof o3.c) {
            i10 |= 2097152;
        }
        if (qVar instanceof n1.p) {
            i10 |= 8388608;
        }
        c0Var.g(i10, cls);
        return i10;
    }

    public static final int f(y2.q qVar) {
        if (qVar instanceof k) {
            k kVar = (k) qVar;
            int i10 = kVar.f9351d0;
            for (y2.q qVar2 = kVar.f9352e0; qVar2 != null; qVar2 = qVar2.U) {
                i10 |= f(qVar2);
            }
            return i10;
        }
        return e(qVar);
    }

    public static final boolean g(int i10) {
        boolean z3;
        boolean z10 = false;
        if ((i10 & 128) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i10 & 4194304) != 0) {
            z10 = true;
        }
        return z3 | z10;
    }
}
