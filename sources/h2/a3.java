package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a3 {

    /* renamed from: a, reason: collision with root package name */
    public final long f4069a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4070b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4071c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4072d;

    public a3(long j7, long j9, long j10, long j11) {
        this.f4069a = j7;
        this.f4070b = j9;
        this.f4071c = j10;
        this.f4072d = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof a3)) {
            return false;
        }
        a3 a3Var = (a3) obj;
        if (f3.s.c(this.f4069a, a3Var.f4069a) && f3.s.c(this.f4070b, a3Var.f4070b) && f3.s.c(this.f4071c, a3Var.f4071c) && f3.s.c(this.f4072d, a3Var.f4072d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = f3.s.f3587h;
        return Long.hashCode(this.f4072d) + a1.a.g(this.f4071c, a1.a.g(this.f4070b, Long.hashCode(this.f4069a) * 31, 31), 31);
    }
}
