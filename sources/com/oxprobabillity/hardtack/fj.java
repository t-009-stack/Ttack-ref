package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class fj extends j8.i implements r8.e {
    public final /* synthetic */ int T;
    public final /* synthetic */ gj U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fj(gj gjVar, h8.c cVar, int i10) {
        super(2, cVar);
        this.T = i10;
        this.U = gjVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        d9.x xVar = (d9.x) obj;
        h8.c cVar = (h8.c) obj2;
        switch (this.T) {
            case 0:
                return ((fj) m(cVar, xVar)).o(c8.a0.f1343a);
            default:
                fj fjVar = (fj) m(cVar, xVar);
                c8.a0 a0Var = c8.a0.f1343a;
                fjVar.o(a0Var);
                return a0Var;
        }
    }

    @Override // j8.a
    public final h8.c m(h8.c cVar, Object obj) {
        switch (this.T) {
            case 0:
                return new fj(this.U, cVar, 0);
            default:
                return new fj(this.U, cVar, 1);
        }
    }

    @Override // j8.a
    public final Object o(Object obj) {
        String l10;
        b8.j jVar;
        String o10;
        int i10 = this.T;
        gj gjVar = this.U;
        switch (i10) {
            case 0:
                i8.a aVar = i8.a.P;
                za.b.H(obj);
                b8.y0 j7 = gjVar.j();
                if (j7 == null) {
                    return null;
                }
                b1.e2 e2Var = j7.Q;
                b8.n0 n0Var = (b8.n0) j7.W.getValue();
                if (n0Var == null && (n0Var = (b8.n0) j7.X.getValue()) == null) {
                    return null;
                }
                long j9 = n0Var.f967d;
                if (j9 <= 0) {
                    return null;
                }
                int i11 = 0;
                while (true) {
                    if (i11 < 64) {
                        try {
                            jVar = e2Var.p(n0Var.a(v8.d.Q.d(j9)));
                        } catch (b8.a1 unused) {
                            jVar = null;
                        }
                        if (jVar != null && (o10 = e2Var.o(jVar)) != null && a9.u.R(o10, "text/html", false)) {
                            l10 = j7.p(jVar);
                        } else {
                            i11++;
                        }
                    } else {
                        l10 = j7.l();
                    }
                }
                return l10;
            default:
                i8.a aVar2 = i8.a.P;
                za.b.H(obj);
                gjVar.g();
                return c8.a0.f1343a;
        }
    }
}
