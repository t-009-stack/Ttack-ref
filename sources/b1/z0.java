package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z0 implements m {

    /* renamed from: a, reason: collision with root package name */
    public final m f714a;

    /* renamed from: b, reason: collision with root package name */
    public final long f715b;

    public z0(b0 b0Var, long j7) {
        this.f714a = b0Var;
        this.f715b = j7;
    }

    @Override // b1.m
    public final a2 a(z1 z1Var) {
        return new a1(this.f714a.a(z1Var), this.f715b);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        if (z0Var.f715b != this.f715b || !s8.j.b(z0Var.f714a, this.f714a)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f715b) + (this.f714a.hashCode() * 31);
    }
}
