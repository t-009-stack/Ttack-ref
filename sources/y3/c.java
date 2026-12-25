package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends p7.f {

    /* renamed from: d, reason: collision with root package name */
    public static c f9677d;
    public static final t4.j e = t4.j.Q;

    /* renamed from: f, reason: collision with root package name */
    public static final t4.j f9678f = t4.j.P;

    /* renamed from: c, reason: collision with root package name */
    public i4.l0 f9679c;

    @Override // p7.f
    public final int[] a(int i10) {
        int i11;
        if (d().length() <= 0 || i10 >= d().length()) {
            return null;
        }
        t4.j jVar = e;
        if (i10 < 0) {
            i4.l0 l0Var = this.f9679c;
            if (l0Var != null) {
                i11 = l0Var.f4762b.d(0);
            } else {
                s8.j.k("layoutResult");
                throw null;
            }
        } else {
            i4.l0 l0Var2 = this.f9679c;
            if (l0Var2 != null) {
                int d10 = l0Var2.f4762b.d(i10);
                if (g(d10, jVar) == i10) {
                    i11 = d10;
                } else {
                    i11 = d10 + 1;
                }
            } else {
                s8.j.k("layoutResult");
                throw null;
            }
        }
        i4.l0 l0Var3 = this.f9679c;
        if (l0Var3 != null) {
            if (i11 >= l0Var3.f4762b.f4783f) {
                return null;
            }
            return c(g(i11, jVar), g(i11, f9678f) + 1);
        }
        s8.j.k("layoutResult");
        throw null;
    }

    @Override // p7.f
    public final int[] f(int i10) {
        int i11;
        if (d().length() <= 0 || i10 <= 0) {
            return null;
        }
        int length = d().length();
        t4.j jVar = f9678f;
        if (i10 > length) {
            i4.l0 l0Var = this.f9679c;
            if (l0Var != null) {
                i11 = l0Var.f4762b.d(d().length());
            } else {
                s8.j.k("layoutResult");
                throw null;
            }
        } else {
            i4.l0 l0Var2 = this.f9679c;
            if (l0Var2 != null) {
                int d10 = l0Var2.f4762b.d(i10);
                if (g(d10, jVar) + 1 == i10) {
                    i11 = d10;
                } else {
                    i11 = d10 - 1;
                }
            } else {
                s8.j.k("layoutResult");
                throw null;
            }
        }
        if (i11 < 0) {
            return null;
        }
        return c(g(i11, e), g(i11, jVar) + 1);
    }

    public final int g(int i10, t4.j jVar) {
        i4.l0 l0Var = this.f9679c;
        if (l0Var != null) {
            int h6 = l0Var.h(i10);
            i4.l0 l0Var2 = this.f9679c;
            if (l0Var2 != null) {
                if (jVar != l0Var2.i(h6)) {
                    i4.l0 l0Var3 = this.f9679c;
                    if (l0Var3 != null) {
                        return l0Var3.h(i10);
                    }
                    s8.j.k("layoutResult");
                    throw null;
                }
                if (this.f9679c != null) {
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
