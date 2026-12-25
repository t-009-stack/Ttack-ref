package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i5 implements d1.b1 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4189a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4190b;

    /* renamed from: c, reason: collision with root package name */
    public final long f4191c;

    public i5(boolean z3, float f10, long j7) {
        this.f4189a = z3;
        this.f4190b = f10;
        this.f4191c = j7;
    }

    @Override // d1.b1
    public final x3.j a(h1.k kVar) {
        return new w2(kVar, this.f4189a, this.f4190b, new v2(1, this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i5) {
            i5 i5Var = (i5) obj;
            if (this.f4189a != i5Var.f4189a || !u4.f.b(this.f4190b, i5Var.f4190b)) {
                return false;
            }
            return f3.s.c(this.f4191c, i5Var.f4191c);
        }
        return false;
    }

    @Override // d1.b1
    public final int hashCode() {
        int b10 = a1.a.b(this.f4190b, Boolean.hashCode(this.f4189a) * 31, 961);
        int i10 = f3.s.f3587h;
        return Long.hashCode(this.f4191c) + b10;
    }
}
