package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 implements m {

    /* renamed from: a, reason: collision with root package name */
    public final x f605a;

    /* renamed from: b, reason: collision with root package name */
    public final long f606b;

    public g0(x xVar, long j7) {
        v0 v0Var = v0.P;
        this.f605a = xVar;
        this.f606b = j7;
    }

    @Override // b1.m
    public final a2 a(z1 z1Var) {
        c2 a10 = this.f605a.a(z1Var);
        v0 v0Var = v0.P;
        return new g2(a10, this.f606b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g0) {
            g0 g0Var = (g0) obj;
            if (g0Var.f605a.equals(this.f605a)) {
                v0 v0Var = v0.P;
                if (g0Var.f606b == this.f606b) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f606b) + ((v0.P.hashCode() + (this.f605a.hashCode() * 31)) * 31);
    }
}
