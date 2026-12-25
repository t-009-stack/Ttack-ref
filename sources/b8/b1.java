package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f870a;

    /* renamed from: b, reason: collision with root package name */
    public final String f871b;

    /* renamed from: c, reason: collision with root package name */
    public final double f872c;

    public b1(double d10, String str, String str2) {
        s8.j.f("path", str);
        this.f870a = str;
        this.f871b = str2;
        this.f872c = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        if (s8.j.b(this.f870a, b1Var.f870a) && s8.j.b(this.f871b, b1Var.f871b) && Double.compare(this.f872c, b1Var.f872c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f872c) + a1.a.e(this.f870a.hashCode() * 31, 31, this.f871b);
    }

    public final String toString() {
        StringBuilder e = s.y.e("ZimHit(path=", this.f870a, ", title=", this.f871b, ", score=");
        e.append(this.f872c);
        e.append(")");
        return e.toString();
    }
}
