package n1;

import f1.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends y2.q implements x3.w, x3.j {

    /* renamed from: h0, reason: collision with root package name */
    public static final n f6773h0 = new Object();

    /* renamed from: d0, reason: collision with root package name */
    public q f6774d0;

    /* renamed from: e0, reason: collision with root package name */
    public f1.a f6775e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f6776f0;

    /* renamed from: g0, reason: collision with root package name */
    public n1 f6777g0;

    public final boolean O0(k kVar, int i10) {
        if (i10 == 5 || i10 == 6) {
            if (this.f6777g0 == n1.Q) {
                return false;
            }
        } else if (i10 == 3 || i10 == 4) {
            if (this.f6777g0 == n1.P) {
                return false;
            }
        } else if (i10 != 1 && i10 != 2) {
            throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
        }
        if (P0(i10)) {
            if (kVar.f6750b >= this.f6774d0.a() - 1) {
                return false;
            }
        } else if (kVar.f6749a <= 0) {
            return false;
        }
        return true;
    }

    public final boolean P0(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 5) {
                    return this.f6776f0;
                }
                if (i10 == 6) {
                    if (this.f6776f0) {
                        return false;
                    }
                } else if (i10 == 3) {
                    int ordinal = x3.l.v(this).f9306p0.ordinal();
                    if (ordinal != 0) {
                        if (ordinal == 1) {
                            if (this.f6776f0) {
                                return false;
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    } else {
                        return this.f6776f0;
                    }
                } else if (i10 == 4) {
                    int ordinal2 = x3.l.v(this).f9306p0.ordinal();
                    if (ordinal2 != 0) {
                        if (ordinal2 == 1) {
                            return this.f6776f0;
                        }
                        throw new RuntimeException();
                    }
                    if (this.f6776f0) {
                        return false;
                    }
                } else {
                    throw new IllegalStateException("Lazy list does not support beyond bounds layout for the specified direction");
                }
            }
            return true;
        }
        return false;
    }

    @Override // x3.w
    public final v3.o0 d(v3.p0 p0Var, v3.m0 m0Var, long j7) {
        v3.c1 e = m0Var.e(j7);
        return p0Var.x0(e.P, e.Q, d8.w.P, new c2.q(e, 11));
    }
}
