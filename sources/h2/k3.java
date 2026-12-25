package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k3 {

    /* renamed from: a, reason: collision with root package name */
    public final long f4230a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4231b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4232c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4233d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4234f;

    public k3(long j7, long j9, long j10, long j11, long j12, long j13) {
        this.f4230a = j7;
        this.f4231b = j9;
        this.f4232c = j10;
        this.f4233d = j11;
        this.e = j12;
        this.f4234f = j13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof k3)) {
            return false;
        }
        k3 k3Var = (k3) obj;
        if (f3.s.c(this.f4230a, k3Var.f4230a) && f3.s.c(this.f4231b, k3Var.f4231b) && f3.s.c(this.f4232c, k3Var.f4232c) && f3.s.c(this.f4233d, k3Var.f4233d) && f3.s.c(this.e, k3Var.e) && f3.s.c(this.f4234f, k3Var.f4234f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = f3.s.f3587h;
        return Long.hashCode(this.f4234f) + a1.a.g(this.e, a1.a.g(this.f4233d, a1.a.g(this.f4232c, a1.a.g(this.f4231b, Long.hashCode(this.f4230a) * 31, 31), 31), 31), 31);
    }
}
