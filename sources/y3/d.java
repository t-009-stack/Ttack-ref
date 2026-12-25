package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends p7.f {
    public static d e;

    /* renamed from: f, reason: collision with root package name */
    public static final t4.j f9682f = t4.j.Q;

    /* renamed from: g, reason: collision with root package name */
    public static final t4.j f9683g = t4.j.P;

    /* renamed from: c, reason: collision with root package name */
    public i4.l0 f9684c;

    /* renamed from: d, reason: collision with root package name */
    public f4.r f9685d;

    @Override // p7.f
    public final int[] a(int i10) {
        int i11;
        if (d().length() <= 0 || i10 >= d().length()) {
            return null;
        }
        try {
            f4.r rVar = this.f9685d;
            if (rVar != null) {
                e3.c g5 = rVar.g();
                int round = Math.round(g5.f3045d - g5.f3043b);
                if (i10 <= 0) {
                    i10 = 0;
                }
                i4.l0 l0Var = this.f9684c;
                if (l0Var != null) {
                    int d10 = l0Var.f4762b.d(i10);
                    i4.l0 l0Var2 = this.f9684c;
                    if (l0Var2 != null) {
                        float f10 = l0Var2.f4762b.f(d10) + round;
                        i4.l0 l0Var3 = this.f9684c;
                        if (l0Var3 != null) {
                            if (l0Var3 != null) {
                                if (f10 < l0Var3.f4762b.f(r0.f4783f - 1)) {
                                    i4.l0 l0Var4 = this.f9684c;
                                    if (l0Var4 != null) {
                                        i11 = l0Var4.f4762b.e(f10);
                                    } else {
                                        s8.j.k("layoutResult");
                                        throw null;
                                    }
                                } else {
                                    i4.l0 l0Var5 = this.f9684c;
                                    if (l0Var5 != null) {
                                        i11 = l0Var5.f4762b.f4783f;
                                    } else {
                                        s8.j.k("layoutResult");
                                        throw null;
                                    }
                                }
                                return c(i10, g(i11 - 1, f9683g) + 1);
                            }
                            s8.j.k("layoutResult");
                            throw null;
                        }
                        s8.j.k("layoutResult");
                        throw null;
                    }
                    s8.j.k("layoutResult");
                    throw null;
                }
                s8.j.k("layoutResult");
                throw null;
            }
            s8.j.k("node");
            throw null;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p7.f
    public final int[] f(int i10) {
        int i11;
        if (d().length() <= 0 || i10 <= 0) {
            return null;
        }
        try {
            f4.r rVar = this.f9685d;
            if (rVar != null) {
                e3.c g5 = rVar.g();
                int round = Math.round(g5.f3045d - g5.f3043b);
                int length = d().length();
                if (length <= i10) {
                    i10 = length;
                }
                i4.l0 l0Var = this.f9684c;
                if (l0Var != null) {
                    int d10 = l0Var.f4762b.d(i10);
                    i4.l0 l0Var2 = this.f9684c;
                    if (l0Var2 != null) {
                        float f10 = l0Var2.f4762b.f(d10) - round;
                        if (f10 > 0.0f) {
                            i4.l0 l0Var3 = this.f9684c;
                            if (l0Var3 != null) {
                                i11 = l0Var3.f4762b.e(f10);
                            } else {
                                s8.j.k("layoutResult");
                                throw null;
                            }
                        } else {
                            i11 = 0;
                        }
                        if (i10 == d().length() && i11 < d10) {
                            i11++;
                        }
                        return c(g(i11, f9682f), i10);
                    }
                    s8.j.k("layoutResult");
                    throw null;
                }
                s8.j.k("layoutResult");
                throw null;
            }
            s8.j.k("node");
            throw null;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int g(int i10, t4.j jVar) {
        i4.l0 l0Var = this.f9684c;
        if (l0Var != null) {
            int h6 = l0Var.h(i10);
            i4.l0 l0Var2 = this.f9684c;
            if (l0Var2 != null) {
                if (jVar != l0Var2.i(h6)) {
                    i4.l0 l0Var3 = this.f9684c;
                    if (l0Var3 != null) {
                        return l0Var3.h(i10);
                    }
                    s8.j.k("layoutResult");
                    throw null;
                }
                if (this.f9684c != null) {
                    return r4.f4762b.c(i10, false) - 1;
                }
                s8.j.k("layoutResult");
                throw null;
            }
            s8.j.k("layoutResult");
            throw null;
        }
        s8.j.k("layoutResult");
        throw null;
    }
}
