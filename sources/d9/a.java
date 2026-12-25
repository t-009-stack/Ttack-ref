package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a extends i1 implements h8.c, x {
    public final h8.h R;

    public a(h8.h hVar, boolean z3) {
        super(z3);
        S((b1) hVar.C(u.Q));
        this.R = hVar.G(this);
    }

    @Override // d9.i1
    public final String H() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // d9.i1
    public final void R(c8.f fVar) {
        z.n(this.R, fVar);
    }

    @Override // d9.i1
    public final void b0(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            Throwable th = rVar.f2968a;
            boolean z3 = true;
            if (r.f2967b.get(rVar) != 1) {
                z3 = false;
            }
            j0(th, z3);
            return;
        }
        k0(obj);
    }

    @Override // h8.c
    public final h8.h h() {
        return this.R;
    }

    @Override // d9.x
    public final h8.h i() {
        return this.R;
    }

    public final void l0(y yVar, a aVar, r8.e eVar) {
        Object e;
        int ordinal = yVar.ordinal();
        c8.a0 a0Var = c8.a0.f1343a;
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal != 2) {
                    if (ordinal == 3) {
                        try {
                            h8.h hVar = this.R;
                            Object n9 = i9.b.n(hVar, null);
                            try {
                                if (!(eVar instanceof j8.a)) {
                                    e = f2.f.K(eVar, aVar, this);
                                } else {
                                    s8.w.b(2, eVar);
                                    e = eVar.e(aVar, this);
                                }
                                i9.b.g(hVar, n9);
                                if (e != i8.a.P) {
                                    q(e);
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                i9.b.g(hVar, n9);
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            return;
                        }
                    }
                    throw new RuntimeException();
                }
                s8.j.f("<this>", eVar);
                f2.f.B(f2.f.k(aVar, this, eVar)).q(a0Var);
                return;
            }
            return;
        }
        try {
            i9.b.h(f2.f.B(f2.f.k(aVar, this, eVar)), a0Var);
        } finally {
            th = th;
            if (th instanceof g0) {
                th = ((g0) th).P;
            }
            q(za.b.d(th));
        }
    }

    @Override // h8.c
    public final void q(Object obj) {
        Throwable a10 = c8.m.a(obj);
        if (a10 != null) {
            obj = new r(a10, false);
        }
        Object X = X(obj);
        if (X == z.e) {
            return;
        }
        x(X);
    }

    public void k0(Object obj) {
    }

    public void j0(Throwable th, boolean z3) {
    }
}
