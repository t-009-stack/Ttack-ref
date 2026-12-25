package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f5079a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5080b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5081c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5082d;

    public w0(int i10, int i11, int i12, int i13) {
        this.f5079a = i10;
        this.f5080b = i11;
        this.f5081c = i12;
        this.f5082d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        if (this.f5079a == w0Var.f5079a && this.f5080b == w0Var.f5080b && this.f5081c == w0Var.f5081c && this.f5082d == w0Var.f5082d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f5079a * 31) + this.f5080b) * 31) + this.f5081c) * 31) + this.f5082d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InsetsValues(left=");
        sb2.append(this.f5079a);
        sb2.append(", top=");
        sb2.append(this.f5080b);
        sb2.append(", right=");
        sb2.append(this.f5081c);
        sb2.append(", bottom=");
        return a1.a.o(sb2, this.f5082d, ')');
    }
}
