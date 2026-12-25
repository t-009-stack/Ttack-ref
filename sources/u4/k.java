package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {
    public static final k e = new k(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f8674a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8675b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8676c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8677d;

    public k(int i10, int i11, int i12, int i13) {
        this.f8674a = i10;
        this.f8675b = i11;
        this.f8676c = i12;
        this.f8677d = i13;
    }

    public final long a() {
        return (((b() / 2) + this.f8675b) & 4294967295L) | (((d() / 2) + this.f8674a) << 32);
    }

    public final int b() {
        return this.f8677d - this.f8675b;
    }

    public final long c() {
        return (this.f8674a << 32) | (this.f8675b & 4294967295L);
    }

    public final int d() {
        return this.f8676c - this.f8674a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f8674a == kVar.f8674a && this.f8675b == kVar.f8675b && this.f8676c == kVar.f8676c && this.f8677d == kVar.f8677d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8677d) + a1.a.c(this.f8676c, a1.a.c(this.f8675b, Integer.hashCode(this.f8674a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IntRect.fromLTRB(");
        sb2.append(this.f8674a);
        sb2.append(", ");
        sb2.append(this.f8675b);
        sb2.append(", ");
        sb2.append(this.f8676c);
        sb2.append(", ");
        return a1.a.o(sb2, this.f8677d, ')');
    }
}
