package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final u4.c f5070a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5071b;

    public v(v3.n1 n1Var, long j7) {
        this.f5070a = n1Var;
        this.f5071b = j7;
    }

    public final float a() {
        long j7 = this.f5071b;
        if (u4.a.c(j7)) {
            return this.f5070a.t0(u4.a.g(j7));
        }
        return Float.POSITIVE_INFINITY;
    }

    public final float b() {
        long j7 = this.f5071b;
        if (u4.a.d(j7)) {
            return this.f5070a.t0(u4.a.h(j7));
        }
        return Float.POSITIVE_INFINITY;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof v) {
                v vVar = (v) obj;
                if (!s8.j.b(this.f5070a, vVar.f5070a) || !u4.a.b(this.f5071b, vVar.f5071b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f5071b) + (this.f5070a.hashCode() * 31);
    }

    public final String toString() {
        return "BoxWithConstraintsScopeImpl(density=" + this.f5070a + ", constraints=" + ((Object) u4.a.k(this.f5071b)) + ')';
    }
}
