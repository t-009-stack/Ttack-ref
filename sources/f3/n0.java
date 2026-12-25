package f3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n0 {

    /* renamed from: d, reason: collision with root package name */
    public static final n0 f3559d = new n0(0, 7);

    /* renamed from: a, reason: collision with root package name */
    public final long f3560a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3561b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3562c;

    public n0(long j7, long j9, float f10) {
        this.f3560a = j7;
        this.f3561b = j9;
        this.f3562c = f10;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof n0) {
                n0 n0Var = (n0) obj;
                if (s.c(this.f3560a, n0Var.f3560a) && e3.b.c(this.f3561b, n0Var.f3561b) && this.f3562c == n0Var.f3562c) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10 = s.f3587h;
        return Float.hashCode(this.f3562c) + a1.a.g(this.f3561b, Long.hashCode(this.f3560a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Shadow(color=");
        a1.a.r(this.f3560a, sb2, ", offset=");
        sb2.append((Object) e3.b.h(this.f3561b));
        sb2.append(", blurRadius=");
        return a1.a.n(sb2, this.f3562c, ')');
    }

    public /* synthetic */ n0(long j7, int i10) {
        this((i10 & 1) != 0 ? y.d(4278190080L) : j7, 0L, (i10 & 4) != 0 ? 0.0f : 24.0f);
    }
}
