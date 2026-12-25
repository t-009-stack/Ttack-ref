package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final s1.e0 f2727a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2728b;

    /* renamed from: c, reason: collision with root package name */
    public final q0 f2729c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f2730d;

    public r0(s1.e0 e0Var, long j7, q0 q0Var, boolean z3) {
        this.f2727a = e0Var;
        this.f2728b = j7;
        this.f2729c = q0Var;
        this.f2730d = z3;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r0) {
                r0 r0Var = (r0) obj;
                if (this.f2727a != r0Var.f2727a || !e3.b.c(this.f2728b, r0Var.f2728b) || this.f2729c != r0Var.f2729c || this.f2730d != r0Var.f2730d) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2730d) + ((this.f2729c.hashCode() + a1.a.g(this.f2728b, this.f2727a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "SelectionHandleInfo(handle=" + this.f2727a + ", position=" + ((Object) e3.b.h(this.f2728b)) + ", anchor=" + this.f2729c + ", visible=" + this.f2730d + ')';
    }
}
