package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u5 {

    /* renamed from: a, reason: collision with root package name */
    public final long f4388a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4389b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4390c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4391d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4392f;

    /* renamed from: g, reason: collision with root package name */
    public final long f4393g;

    /* renamed from: h, reason: collision with root package name */
    public final long f4394h;

    /* renamed from: i, reason: collision with root package name */
    public final long f4395i;

    /* renamed from: j, reason: collision with root package name */
    public final long f4396j;

    public u5(long j7, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        this.f4388a = j7;
        this.f4389b = j9;
        this.f4390c = j10;
        this.f4391d = j11;
        this.e = j12;
        this.f4392f = j13;
        this.f4393g = j14;
        this.f4394h = j15;
        this.f4395i = j16;
        this.f4396j = j17;
    }

    public final long a(boolean z3, boolean z10) {
        if (z3) {
            if (z10) {
                return this.f4389b;
            }
            return this.f4391d;
        }
        if (z10) {
            return this.f4393g;
        }
        return this.f4395i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u5)) {
            return false;
        }
        u5 u5Var = (u5) obj;
        if (f3.s.c(this.f4388a, u5Var.f4388a) && f3.s.c(this.f4389b, u5Var.f4389b) && f3.s.c(this.f4390c, u5Var.f4390c) && f3.s.c(this.f4391d, u5Var.f4391d) && f3.s.c(this.e, u5Var.e) && f3.s.c(this.f4392f, u5Var.f4392f) && f3.s.c(this.f4393g, u5Var.f4393g) && f3.s.c(this.f4394h, u5Var.f4394h) && f3.s.c(this.f4395i, u5Var.f4395i) && f3.s.c(this.f4396j, u5Var.f4396j)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = f3.s.f3587h;
        return Long.hashCode(this.f4396j) + a1.a.g(this.f4395i, a1.a.g(this.f4394h, a1.a.g(this.f4393g, a1.a.g(this.f4392f, a1.a.g(this.e, a1.a.g(this.f4391d, a1.a.g(this.f4390c, a1.a.g(this.f4389b, Long.hashCode(this.f4388a) * 31, 31), 31), 31), 31), 31), 31), 31), 31);
    }
}
