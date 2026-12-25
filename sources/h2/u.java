package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final long f4384a;

    /* renamed from: b, reason: collision with root package name */
    public final long f4385b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4386c;

    /* renamed from: d, reason: collision with root package name */
    public final long f4387d;

    public u(long j7, long j9, long j10, long j11) {
        this.f4384a = j7;
        this.f4385b = j9;
        this.f4386c = j10;
        this.f4387d = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (f3.s.c(this.f4384a, uVar.f4384a) && f3.s.c(this.f4385b, uVar.f4385b) && f3.s.c(this.f4386c, uVar.f4386c) && f3.s.c(this.f4387d, uVar.f4387d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = f3.s.f3587h;
        return Long.hashCode(this.f4387d) + a1.a.g(this.f4386c, a1.a.g(this.f4385b, Long.hashCode(this.f4384a) * 31, 31), 31);
    }
}
