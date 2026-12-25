package f4;

import java.util.ArrayList;
import java.util.List;
import x3.c1;
import x3.f0;
import x3.v1;
import y0.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {

    /* renamed from: a */
    public final y2.q f3664a;

    /* renamed from: b */
    public final boolean f3665b;

    /* renamed from: c */
    public final f0 f3666c;

    /* renamed from: d */
    public final n f3667d;
    public boolean e;

    /* renamed from: f */
    public r f3668f;

    /* renamed from: g */
    public final int f3669g;

    public r(y2.q qVar, boolean z3, f0 f0Var, n nVar) {
        this.f3664a = qVar;
        this.f3665b = z3;
        this.f3666c = f0Var;
        this.f3667d = nVar;
        this.f3669g = f0Var.Q;
    }

    public static /* synthetic */ List j(int i10, r rVar) {
        boolean z3;
        boolean z10 = false;
        if ((i10 & 1) != 0) {
            z3 = !rVar.f3665b;
        } else {
            z3 = false;
        }
        if ((i10 & 2) == 0) {
            z10 = true;
        }
        return rVar.i(z3, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v9 */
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
    public final e3.c a(c1 c1Var) {
        x3.k kVar;
        r l10 = l();
        if (l10 == null) {
            return e3.c.e;
        }
        y2.q qVar = l10.f3666c.v0.f9446f;
        c1 c1Var2 = null;
        if ((qVar.S & 8) != 0) {
            loop0: while (qVar != null) {
                if ((qVar.R & 8) != 0) {
                    kVar = qVar;
                    ?? r52 = 0;
                    while (kVar != 0) {
                        if (kVar instanceof v1) {
                            if (kVar.e()) {
                                break loop0;
                            }
                        } else if ((kVar.R & 8) != 0 && (kVar instanceof x3.k)) {
                            y2.q qVar2 = kVar.f9352e0;
                            int i10 = 0;
                            kVar = kVar;
                            r52 = r52;
                            while (qVar2 != null) {
                                if ((qVar2.R & 8) != 0) {
                                    i10++;
                                    r52 = r52;
                                    if (i10 == 1) {
                                        kVar = qVar2;
                                    } else {
                                        if (r52 == 0) {
                                            r52 = new m2.e(new y2.q[16]);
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
                            if (i10 == 1) {
                            }
                        }
                        kVar = x3.l.e(r52);
                    }
                }
                if ((qVar.S & 8) == 0) {
                    break;
                }
                qVar = qVar.U;
            }
        }
        kVar = 0;
        v1 v1Var = (v1) kVar;
        if (v1Var != null) {
            c1Var2 = x3.l.t(v1Var, 8);
        }
        if (c1Var2 == null) {
            return l10.a(c1Var);
        }
        return c1Var2.K(c1Var, true);
    }

    public final r b(j jVar, r8.c cVar) {
        int i10;
        n nVar = new n();
        nVar.R = false;
        nVar.S = false;
        cVar.g(nVar);
        q qVar = new q(cVar);
        int i11 = this.f3669g;
        if (jVar != null) {
            i10 = 1000000000;
        } else {
            i10 = 2000000000;
        }
        r rVar = new r(qVar, false, new f0(i11 + i10, true), nVar);
        rVar.e = true;
        rVar.f3668f = this;
        return rVar;
    }

    public final void c(f0 f0Var, ArrayList arrayList) {
        m2.e x10 = f0Var.x();
        Object[] objArr = x10.P;
        int i10 = x10.R;
        for (int i11 = 0; i11 < i10; i11++) {
            f0 f0Var2 = (f0) objArr[i11];
            if (f0Var2.H() && !f0Var2.G0) {
                if (f0Var2.v0.d(8)) {
                    arrayList.add(u.a(f0Var2, this.f3665b));
                } else {
                    c(f0Var2, arrayList);
                }
            }
        }
    }

    public final c1 d() {
        if (this.e) {
            r l10 = l();
            if (l10 != null) {
                return l10.d();
            }
            return null;
        }
        v1 f10 = f();
        if (f10 != null) {
            return x3.l.t(f10, 8);
        }
        return this.f3666c.v0.f9444c;
    }

    public final void e(ArrayList arrayList, ArrayList arrayList2) {
        q(arrayList, false);
        int size = arrayList.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            r rVar = (r) arrayList.get(size2);
            if (rVar.n()) {
                arrayList2.add(rVar);
            } else if (!rVar.f3667d.S) {
                rVar.e(arrayList, arrayList2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v14, types: [x3.v1] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [y2.q] */
    /* JADX WARN: Type inference failed for: r5v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [m2.e] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    public final v1 f() {
        y2.q qVar;
        boolean z3 = this.f3667d.R;
        f0 f0Var = this.f3666c;
        Object obj = null;
        if (z3) {
            y2.q qVar2 = f0Var.v0.f9446f;
            if ((qVar2.S & 8) != 0) {
                qVar = null;
                while (qVar2 != null) {
                    if ((qVar2.R & 8) != 0) {
                        x3.k kVar = qVar2;
                        ?? r62 = 0;
                        while (kVar != 0) {
                            if (kVar instanceof v1) {
                                ?? r52 = (v1) kVar;
                                if (r52.e()) {
                                    if (r52.j0()) {
                                        return r52;
                                    }
                                    if (qVar == null) {
                                        qVar = r52;
                                    }
                                }
                            } else if ((kVar.R & 8) != 0 && (kVar instanceof x3.k)) {
                                y2.q qVar3 = kVar.f9352e0;
                                int i10 = 0;
                                kVar = kVar;
                                r62 = r62;
                                while (qVar3 != null) {
                                    if ((qVar3.R & 8) != 0) {
                                        i10++;
                                        r62 = r62;
                                        if (i10 == 1) {
                                            kVar = qVar3;
                                        } else {
                                            if (r62 == 0) {
                                                r62 = new m2.e(new y2.q[16]);
                                            }
                                            if (kVar != 0) {
                                                r62.b(kVar);
                                                kVar = 0;
                                            }
                                            r62.b(qVar3);
                                        }
                                    }
                                    qVar3 = qVar3.U;
                                    kVar = kVar;
                                    r62 = r62;
                                }
                                if (i10 == 1) {
                                }
                            }
                            kVar = x3.l.e(r62);
                        }
                    }
                    if ((qVar2.S & 8) == 0) {
                        break;
                    }
                    qVar2 = qVar2.U;
                }
                obj = qVar;
            }
            return (v1) obj;
        }
        y2.q qVar4 = f0Var.v0.f9446f;
        if ((qVar4.S & 8) != 0) {
            loop3: while (qVar4 != null) {
                if ((qVar4.R & 8) != 0) {
                    qVar = qVar4;
                    m2.e eVar = null;
                    while (qVar != null) {
                        if (qVar instanceof v1) {
                            if (((v1) qVar).e()) {
                                obj = qVar;
                            }
                        } else if ((qVar.R & 8) != 0 && (qVar instanceof x3.k)) {
                            int i11 = 0;
                            for (y2.q qVar5 = ((x3.k) qVar).f9352e0; qVar5 != null; qVar5 = qVar5.U) {
                                if ((qVar5.R & 8) != 0) {
                                    i11++;
                                    if (i11 == 1) {
                                        qVar = qVar5;
                                    } else {
                                        if (eVar == null) {
                                            eVar = new m2.e(new y2.q[16]);
                                        }
                                        if (qVar != null) {
                                            eVar.b(qVar);
                                            qVar = null;
                                        }
                                        eVar.b(qVar5);
                                    }
                                }
                            }
                            if (i11 == 1) {
                            }
                        }
                        qVar = x3.l.e(eVar);
                    }
                }
                if ((qVar4.S & 8) == 0) {
                    break;
                }
                qVar4 = qVar4.U;
            }
        }
        return (v1) obj;
    }

    public final e3.c g() {
        c1 d10 = d();
        if (d10 != null) {
            if (!d10.X0().f9666c0) {
                d10 = null;
            }
            if (d10 != null) {
                return v3.x.h(d10).K(d10, true);
            }
        }
        return e3.c.e;
    }

    public final e3.c h() {
        c1 d10 = d();
        if (d10 != null) {
            if (!d10.X0().f9666c0) {
                d10 = null;
            }
            if (d10 != null) {
                return v3.x.f(d10, true);
            }
        }
        return e3.c.e;
    }

    public final List i(boolean z3, boolean z10) {
        if (!z3 && this.f3667d.S) {
            return d8.v.P;
        }
        ArrayList arrayList = new ArrayList();
        if (n()) {
            ArrayList arrayList2 = new ArrayList();
            e(arrayList, arrayList2);
            return arrayList2;
        }
        return q(arrayList, z10);
    }

    public final n k() {
        boolean n9 = n();
        n nVar = this.f3667d;
        if (n9) {
            n b10 = nVar.b();
            p(new ArrayList(), b10);
            return b10;
        }
        return nVar;
    }

    public final r l() {
        f0 f0Var;
        r rVar = this.f3668f;
        if (rVar != null) {
            return rVar;
        }
        f0 f0Var2 = this.f3666c;
        boolean z3 = this.f3665b;
        if (z3) {
            f0Var = f0Var2.u();
            while (f0Var != null) {
                n w10 = f0Var.w();
                if (w10 != null && w10.R) {
                    break;
                }
                f0Var = f0Var.u();
            }
        }
        f0Var = null;
        if (f0Var == null) {
            f0 u10 = f0Var2.u();
            while (true) {
                if (u10 != null) {
                    if (u10.v0.d(8)) {
                        f0Var = u10;
                        break;
                    }
                    u10 = u10.u();
                } else {
                    f0Var = null;
                    break;
                }
            }
        }
        if (f0Var == null) {
            return null;
        }
        return u.a(f0Var, z3);
    }

    public final n m() {
        return this.f3667d;
    }

    public final boolean n() {
        if (this.f3665b && this.f3667d.R) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        if (!this.e && j(4, this).isEmpty()) {
            f0 u10 = this.f3666c.u();
            while (true) {
                if (u10 != null) {
                    n w10 = u10.w();
                    if (w10 != null && w10.R) {
                        break;
                    }
                    u10 = u10.u();
                } else {
                    u10 = null;
                    break;
                }
            }
            if (u10 == null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p(ArrayList arrayList, n nVar) {
        if (!this.f3667d.S) {
            q(arrayList, false);
            int size = arrayList.size();
            for (int size2 = arrayList.size(); size2 < size; size2++) {
                r rVar = (r) arrayList.get(size2);
                if (!rVar.n()) {
                    nVar.d(rVar.f3667d);
                    rVar.p(arrayList, nVar);
                }
            }
        }
    }

    public final List q(ArrayList arrayList, boolean z3) {
        String str;
        if (this.e) {
            return d8.v.P;
        }
        c(this.f3666c, arrayList);
        if (z3) {
            n nVar = this.f3667d;
            h0 h0Var = nVar.P;
            Object g5 = h0Var.g(v.f3700y);
            if (g5 == null) {
                g5 = null;
            }
            j jVar = (j) g5;
            if (jVar != null && nVar.R && !arrayList.isEmpty()) {
                arrayList.add(b(jVar, new a1.h(9, jVar)));
            }
            z zVar = v.f3677a;
            if (h0Var.c(zVar) && !arrayList.isEmpty() && nVar.R) {
                Object g10 = h0Var.g(zVar);
                if (g10 == null) {
                    g10 = null;
                }
                List list = (List) g10;
                if (list != null) {
                    str = (String) d8.o.j0(list);
                } else {
                    str = null;
                }
                if (str != null) {
                    arrayList.add(0, b(null, new a1.h(10, str)));
                }
            }
        }
        return arrayList;
    }
}
