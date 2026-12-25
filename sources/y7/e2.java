package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f9995a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9996b;

    /* renamed from: c, reason: collision with root package name */
    public final e3 f9997c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9998d;
    public final double e;

    /* renamed from: f, reason: collision with root package name */
    public final u f9999f;

    /* renamed from: g, reason: collision with root package name */
    public final int f10000g;

    public e2(int i10, String str, e3 e3Var, String str2, double d10, u uVar, int i11) {
        s8.j.f("instruction", str);
        this.f9995a = i10;
        this.f9996b = str;
        this.f9997c = e3Var;
        this.f9998d = str2;
        this.e = d10;
        this.f9999f = uVar;
        this.f10000g = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e2)) {
            return false;
        }
        e2 e2Var = (e2) obj;
        if (this.f9995a == e2Var.f9995a && s8.j.b(this.f9996b, e2Var.f9996b) && this.f9997c == e2Var.f9997c && s8.j.b(this.f9998d, e2Var.f9998d) && Double.compare(this.e, e2Var.e) == 0 && s8.j.b(this.f9999f, e2Var.f9999f) && this.f10000g == e2Var.f10000g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f9997c.hashCode() + a1.a.e(Integer.hashCode(this.f9995a) * 31, 31, this.f9996b)) * 31;
        String str = this.f9998d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Integer.hashCode(this.f10000g) + ((this.f9999f.hashCode() + ((Double.hashCode(this.e) + ((hashCode2 + hashCode) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RouteStep(id=" + this.f9995a + ", instruction=" + this.f9996b + ", turn=" + this.f9997c + ", street=" + this.f9998d + ", distance=" + this.e + ", point=" + this.f9999f + ", pathIndex=" + this.f10000g + ")";
    }
}
