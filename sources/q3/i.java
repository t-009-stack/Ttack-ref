package q3;

import a1.c0;
import a9.l;
import d9.x;
import d9.z;
import x3.a2;
import x3.f0;
import x3.k;
import x3.z0;
import y2.q;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends q implements a2, a {

    /* renamed from: d0, reason: collision with root package name */
    public a f7653d0;

    /* renamed from: e0, reason: collision with root package name */
    public d f7654e0;

    /* renamed from: f0, reason: collision with root package name */
    public i f7655f0;

    /* renamed from: g0, reason: collision with root package name */
    public final String f7656g0;

    public i(a aVar, d dVar) {
        this.f7653d0 = aVar;
        this.f7654e0 = dVar == null ? new d() : dVar;
        this.f7656g0 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // y2.q
    public final void G0() {
        d dVar = this.f7654e0;
        dVar.f7647a = this;
        dVar.f7648b = null;
        this.f7655f0 = null;
        dVar.f7649c = new c0(7, this);
        dVar.f7650d = C0();
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x00ec, code lost:
    
        if (r15 == r1) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r6v10, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r6v8, types: [x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // q3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object H(long r13, h8.c r15) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.i.H(long, h8.c):java.lang.Object");
    }

    @Override // y2.q
    public final void H0() {
        l lVar = new l();
        x3.l.z(this, new j(lVar, 0));
        i iVar = (i) ((a2) lVar.Q);
        this.f7655f0 = iVar;
        d dVar = this.f7654e0;
        dVar.f7648b = iVar;
        if (dVar.f7647a == this) {
            dVar.f7647a = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [y2.q] */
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
    @Override // q3.a
    public final long M(long j7, int i10, long j9) {
        long j10;
        z0 z0Var;
        long M = this.f7653d0.M(j7, i10, j9);
        boolean z3 = this.f9666c0;
        i iVar = null;
        if (z3 && z3) {
            if (!this.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            q qVar = this.P.T;
            f0 v10 = x3.l.v(this);
            loop0: while (true) {
                if (v10 == null) {
                    break;
                }
                if ((v10.v0.f9446f.S & 262144) != 0) {
                    while (qVar != null) {
                        if ((qVar.R & 262144) != 0) {
                            k kVar = qVar;
                            ?? r62 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof a2) {
                                    ?? r4 = (a2) kVar;
                                    if (s8.j.b(l(), r4.l()) && i.class == r4.getClass()) {
                                        iVar = r4;
                                        break loop0;
                                    }
                                } else if ((kVar.R & 262144) != 0 && (kVar instanceof k)) {
                                    q qVar2 = kVar.f9352e0;
                                    int i11 = 0;
                                    kVar = kVar;
                                    r62 = r62;
                                    while (qVar2 != null) {
                                        if ((qVar2.R & 262144) != 0) {
                                            i11++;
                                            r62 = r62;
                                            if (i11 == 1) {
                                                kVar = qVar2;
                                            } else {
                                                if (r62 == 0) {
                                                    r62 = new m2.e(new q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r62.b(kVar);
                                                    kVar = 0;
                                                }
                                                r62.b(qVar2);
                                            }
                                        }
                                        qVar2 = qVar2.U;
                                        kVar = kVar;
                                        r62 = r62;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                kVar = x3.l.e(r62);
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
            iVar = iVar;
        }
        i iVar2 = iVar;
        if (iVar2 != null) {
            j10 = iVar2.M(e3.b.f(j7, M), i10, e3.b.e(j9, M));
        } else {
            j10 = 0;
        }
        return e3.b.f(M, j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r4v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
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
    public final x O0() {
        i iVar;
        a2 a2Var;
        z0 z0Var;
        x xVar = null;
        if (this.f9666c0) {
            if (!this.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            q qVar = this.P.T;
            f0 v10 = x3.l.v(this);
            loop0: while (true) {
                if (v10 != null) {
                    if ((v10.v0.f9446f.S & 262144) != 0) {
                        while (qVar != null) {
                            if ((qVar.R & 262144) != 0) {
                                k kVar = qVar;
                                ?? r62 = 0;
                                while (kVar != 0) {
                                    if (kVar instanceof a2) {
                                        a2Var = (a2) kVar;
                                        if (s8.j.b(l(), a2Var.l()) && i.class == a2Var.getClass()) {
                                            break loop0;
                                        }
                                    } else if ((kVar.R & 262144) != 0 && (kVar instanceof k)) {
                                        q qVar2 = kVar.f9352e0;
                                        int i10 = 0;
                                        kVar = kVar;
                                        r62 = r62;
                                        while (qVar2 != null) {
                                            if ((qVar2.R & 262144) != 0) {
                                                i10++;
                                                r62 = r62;
                                                if (i10 == 1) {
                                                    kVar = qVar2;
                                                } else {
                                                    if (r62 == 0) {
                                                        r62 = new m2.e(new q[16]);
                                                    }
                                                    if (kVar != 0) {
                                                        r62.b(kVar);
                                                        kVar = 0;
                                                    }
                                                    r62.b(qVar2);
                                                }
                                            }
                                            qVar2 = qVar2.U;
                                            kVar = kVar;
                                            r62 = r62;
                                        }
                                        if (i10 == 1) {
                                        }
                                    }
                                    kVar = x3.l.e(r62);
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
                } else {
                    a2Var = null;
                    break;
                }
            }
            iVar = (i) a2Var;
        } else {
            iVar = null;
        }
        if (iVar != null) {
            xVar = iVar.O0();
        }
        if (xVar != null && z.p(xVar)) {
            return xVar;
        }
        x xVar2 = this.f7654e0.f7650d;
        if (xVar2 != null) {
            return xVar2;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    /* JADX WARN: Type inference failed for: r14v15, types: [x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [y2.q] */
    @Override // q3.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Z(long r18, long r20, h8.c r22) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q3.i.Z(long, long, h8.c):java.lang.Object");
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
    /* JADX WARN: Type inference failed for: r3v8, types: [x3.a2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9 */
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
    @Override // q3.a
    public final long i(long j7, int i10) {
        long j9;
        z0 z0Var;
        boolean z3 = this.f9666c0;
        i iVar = null;
        if (z3 && z3) {
            if (!this.P.f9666c0) {
                u3.a.b("visitAncestors called on an unattached node");
            }
            q qVar = this.P.T;
            f0 v10 = x3.l.v(this);
            loop0: while (true) {
                if (v10 == null) {
                    break;
                }
                if ((v10.v0.f9446f.S & 262144) != 0) {
                    while (qVar != null) {
                        if ((qVar.R & 262144) != 0) {
                            k kVar = qVar;
                            ?? r52 = 0;
                            while (kVar != 0) {
                                if (kVar instanceof a2) {
                                    ?? r32 = (a2) kVar;
                                    if (s8.j.b(l(), r32.l()) && i.class == r32.getClass()) {
                                        iVar = r32;
                                        break loop0;
                                    }
                                } else if ((kVar.R & 262144) != 0 && (kVar instanceof k)) {
                                    q qVar2 = kVar.f9352e0;
                                    int i11 = 0;
                                    kVar = kVar;
                                    r52 = r52;
                                    while (qVar2 != null) {
                                        if ((qVar2.R & 262144) != 0) {
                                            i11++;
                                            r52 = r52;
                                            if (i11 == 1) {
                                                kVar = qVar2;
                                            } else {
                                                if (r52 == 0) {
                                                    r52 = new m2.e(new q[16]);
                                                }
                                                if (kVar != 0) {
                                                    r52.b(kVar);
                                                    kVar = 0;
                                                }
                                                r52.b(qVar2);
                                            }
                                        }
                                        qVar2 = qVar2.U;
                                        kVar = kVar;
                                        r52 = r52;
                                    }
                                    if (i11 == 1) {
                                    }
                                }
                                kVar = x3.l.e(r52);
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
            iVar = iVar;
        }
        if (iVar != null) {
            j9 = iVar.i(j7, i10);
        } else {
            j9 = 0;
        }
        return e3.b.f(j9, this.f7653d0.i(e3.b.e(j7, j9), i10));
    }

    @Override // x3.a2
    public final Object l() {
        return this.f7656g0;
    }
}
