package f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i1 {

    /* renamed from: a, reason: collision with root package name */
    public final long f3377a;

    /* renamed from: b, reason: collision with root package name */
    public final long f3378b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f3379c;

    public i1(long j7, long j9, boolean z3) {
        this.f3377a = j7;
        this.f3378b = j9;
        this.f3379c = z3;
    }

    public final i1 a(i1 i1Var) {
        return new i1(e3.b.f(this.f3377a, i1Var.f3377a), Math.max(this.f3378b, i1Var.f3378b), this.f3379c);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof i1) {
                i1 i1Var = (i1) obj;
                if (!e3.b.c(this.f3377a, i1Var.f3377a) || this.f3378b != i1Var.f3378b || this.f3379c != i1Var.f3379c) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f3379c) + a1.a.g(this.f3378b, Long.hashCode(this.f3377a) * 31, 31);
    }

    public final String toString() {
        return "MouseWheelScrollDelta(value=" + ((Object) e3.b.h(this.f3377a)) + ", timeMillis=" + this.f3378b + ", shouldApplyImmediately=" + this.f3379c + ')';
    }
}
