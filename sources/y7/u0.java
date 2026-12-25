package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f10212a;

    /* renamed from: b, reason: collision with root package name */
    public final long f10213b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10214c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10215d;
    public final long e;

    public u0(long j7, long j9, int i10, int i11, long j10) {
        this.f10212a = j7;
        this.f10213b = j9;
        this.f10214c = i10;
        this.f10215d = i11;
        this.e = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u0)) {
            return false;
        }
        u0 u0Var = (u0) obj;
        if (this.f10212a == u0Var.f10212a && this.f10213b == u0Var.f10213b && this.f10214c == u0Var.f10214c && this.f10215d == u0Var.f10215d && this.e == u0Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + a1.a.c(this.f10215d, a1.a.c(this.f10214c, a1.a.g(this.f10213b, Long.hashCode(this.f10212a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "PlannedChunk(start=" + this.f10212a + ", end=" + this.f10213b + ", first=" + this.f10214c + ", last=" + this.f10215d + ", tileBytes=" + this.e + ")";
    }
}
