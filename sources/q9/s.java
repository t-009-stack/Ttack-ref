package q9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s implements m9.a {

    /* renamed from: a, reason: collision with root package name */
    public static final s f7784a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final w0 f7785b = new w0("kotlin.time.Duration", o9.c.f7117p);

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        long j7;
        int f10;
        int f11;
        boolean z3;
        boolean z10;
        long j9 = ((b9.a) obj).P;
        a4.a aVar = b9.a.Q;
        StringBuilder sb2 = new StringBuilder();
        if (j9 < 0) {
            sb2.append('-');
        }
        sb2.append("PT");
        if (j9 < 0) {
            j7 = b9.a.g(j9);
        } else {
            j7 = j9;
        }
        long f12 = b9.a.f(j7, b9.c.U);
        boolean z11 = false;
        if (b9.a.d(j7)) {
            f10 = 0;
        } else {
            f10 = (int) (b9.a.f(j7, b9.c.T) % 60);
        }
        if (b9.a.d(j7)) {
            f11 = 0;
        } else {
            f11 = (int) (b9.a.f(j7, b9.c.S) % 60);
        }
        int c10 = b9.a.c(j7);
        if (b9.a.d(j9)) {
            f12 = 9999999999999L;
        }
        if (f12 != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (f11 == 0 && c10 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (f10 != 0 || (z10 && z3)) {
            z11 = true;
        }
        if (z3) {
            sb2.append(f12);
            sb2.append('H');
        }
        if (z11) {
            sb2.append(f10);
            sb2.append('M');
        }
        if (z10 || (!z3 && !z11)) {
            b9.a.b(sb2, f11, c10, 9, "S", true);
        }
        oVar.u(sb2.toString());
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        boolean z3;
        a4.a aVar = b9.a.Q;
        String u10 = bVar.u();
        s8.j.f("value", u10);
        try {
            long f10 = b9.g.f(u10);
            if (f10 == b9.a.T) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                return new b9.a(f10);
            }
            throw new IllegalStateException("invariant failed");
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(e2.a.t("Invalid ISO duration string format: '", u10, "'."), e);
        }
    }

    @Override // m9.a
    public final o9.e d() {
        return f7785b;
    }
}
