package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f10051a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10052b;

    /* renamed from: c, reason: collision with root package name */
    public final s0 f10053c;

    /* renamed from: d, reason: collision with root package name */
    public final String f10054d;

    public k0(int i10, int i11, s0 s0Var, String str) {
        this.f10051a = i10;
        this.f10052b = i11;
        this.f10053c = s0Var;
        this.f10054d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        if (this.f10051a == k0Var.f10051a && this.f10052b == k0Var.f10052b && this.f10053c == k0Var.f10053c && s8.j.b(this.f10054d, k0Var.f10054d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int c10 = a1.a.c(this.f10052b, Integer.hashCode(this.f10051a) * 31, 31);
        s0 s0Var = this.f10053c;
        if (s0Var == null) {
            hashCode = 0;
        } else {
            hashCode = s0Var.hashCode();
        }
        return this.f10054d.hashCode() + ((c10 + hashCode) * 31);
    }

    public final String toString() {
        return "Spot(x=" + this.f10051a + ", y=" + this.f10052b + ", poi=" + this.f10053c + ", name=" + this.f10054d + ")";
    }
}
