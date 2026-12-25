package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final y2.e f60a;

    /* renamed from: b, reason: collision with root package name */
    public final r8.c f61b;

    /* renamed from: c, reason: collision with root package name */
    public final b1.y0 f62c;

    public n0(y2.e eVar, r8.c cVar, b1.y0 y0Var) {
        this.f60a = eVar;
        this.f61b = cVar;
        this.f62c = y0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof n0) {
            n0 n0Var = (n0) obj;
            if (s8.j.b(this.f60a, n0Var.f60a) && s8.j.b(this.f61b, n0Var.f61b) && this.f62c.equals(n0Var.f62c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + ((this.f62c.hashCode() + ((this.f61b.hashCode() + (this.f60a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ChangeSize(alignment=" + this.f60a + ", size=" + this.f61b + ", animationSpec=" + this.f62c + ", clip=true)";
    }
}
