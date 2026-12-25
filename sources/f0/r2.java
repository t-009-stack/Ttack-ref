package f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r2 implements z.g1 {

    /* renamed from: b, reason: collision with root package name */
    public final long f3277b;

    /* renamed from: c, reason: collision with root package name */
    public final z.g1 f3278c;

    public r2(long j7, z.g1 g1Var) {
        boolean z3;
        if (j7 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.d("Timeout must be non-negative.", z3);
        this.f3277b = j7;
        this.f3278c = g1Var;
    }

    @Override // z.g1
    public final long a() {
        return this.f3277b;
    }

    @Override // z.g1
    public final z.f1 b(g0 g0Var) {
        z.f1 b10 = this.f3278c.b(g0Var);
        long j7 = this.f3277b;
        if (j7 > 0 && g0Var.f3186b >= j7 - b10.f10470a) {
            return z.f1.f10468d;
        }
        return b10;
    }
}
