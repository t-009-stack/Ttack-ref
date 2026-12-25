package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s2 {

    /* renamed from: a, reason: collision with root package name */
    public final int f10194a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10195b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10196c;

    /* renamed from: d, reason: collision with root package name */
    public final int f10197d;
    public final int e;

    public s2(int i10, int i11, int i12, int i13, int i14) {
        this.f10194a = i10;
        this.f10195b = i11;
        this.f10196c = i12;
        this.f10197d = i13;
        this.e = i14;
    }

    public static s2 a(s2 s2Var, int i10, int i11, int i12, int i13, int i14) {
        int i15 = i10;
        int i16 = s2Var.f10194a;
        if ((i14 & 2) != 0) {
            i15 = s2Var.f10195b;
        }
        if ((i14 & 4) != 0) {
            i11 = s2Var.f10196c;
        }
        if ((i14 & 8) != 0) {
            i12 = s2Var.f10197d;
        }
        if ((i14 & 16) != 0) {
            i13 = s2Var.e;
        }
        int i17 = i13;
        int i18 = i12;
        return new s2(i16, i15, i11, i18, i17);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s2)) {
            return false;
        }
        s2 s2Var = (s2) obj;
        if (this.f10194a == s2Var.f10194a && this.f10195b == s2Var.f10195b && this.f10196c == s2Var.f10196c && this.f10197d == s2Var.f10197d && this.e == s2Var.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + a1.a.c(this.f10197d, a1.a.c(this.f10196c, a1.a.c(this.f10195b, Integer.hashCode(this.f10194a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "TileRect(z=" + this.f10194a + ", x0=" + this.f10195b + ", x1=" + this.f10196c + ", y0=" + this.f10197d + ", y1=" + this.e + ")";
    }
}
