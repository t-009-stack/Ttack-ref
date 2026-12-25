package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d3 {

    /* renamed from: a, reason: collision with root package name */
    public final c3 f9988a;

    /* renamed from: b, reason: collision with root package name */
    public final double f9989b;

    /* renamed from: c, reason: collision with root package name */
    public final float f9990c;

    public d3(c3 c3Var) {
        double d10;
        float f10;
        s8.j.f("mode", c3Var);
        this.f9988a = c3Var;
        int ordinal = c3Var.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    d10 = 1000000.0d;
                } else {
                    throw new RuntimeException();
                }
            } else {
                d10 = 500000.0d;
            }
        } else {
            d10 = 300000.0d;
        }
        this.f9989b = d10;
        int ordinal2 = c3Var.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 != 1) {
                if (ordinal2 == 2) {
                    f10 = 0.034285713f;
                } else {
                    throw new RuntimeException();
                }
            } else {
                f10 = 0.18947367f;
            }
        } else {
            f10 = 0.71999997f;
        }
        this.f9990c = f10;
    }

    public static final boolean b(int i10, int i11) {
        if ((i10 & i11) != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0154 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(int r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.d3.a(int, int, boolean):float");
    }
}
