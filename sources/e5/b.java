package e5;

import android.graphics.Insets;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {
    public static final b e = new b(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f3067a;

    /* renamed from: b, reason: collision with root package name */
    public final int f3068b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3069c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3070d;

    public b(int i10, int i11, int i12, int i13) {
        this.f3067a = i10;
        this.f3068b = i11;
        this.f3069c = i12;
        this.f3070d = i13;
    }

    public static b a(b bVar, b bVar2) {
        return c(Math.max(bVar.f3067a, bVar2.f3067a), Math.max(bVar.f3068b, bVar2.f3068b), Math.max(bVar.f3069c, bVar2.f3069c), Math.max(bVar.f3070d, bVar2.f3070d));
    }

    public static b b(b bVar, b bVar2) {
        return c(Math.min(bVar.f3067a, bVar2.f3067a), Math.min(bVar.f3068b, bVar2.f3068b), Math.min(bVar.f3069c, bVar2.f3069c), Math.min(bVar.f3070d, bVar2.f3070d));
    }

    public static b c(int i10, int i11, int i12, int i13) {
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return e;
        }
        return new b(i10, i11, i12, i13);
    }

    public static b d(Insets insets) {
        return c(insets.left, insets.top, insets.right, insets.bottom);
    }

    public final Insets e() {
        return Insets.of(this.f3067a, this.f3068b, this.f3069c, this.f3070d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f3070d == bVar.f3070d && this.f3067a == bVar.f3067a && this.f3069c == bVar.f3069c && this.f3068b == bVar.f3068b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return (((((this.f3067a * 31) + this.f3068b) * 31) + this.f3069c) * 31) + this.f3070d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Insets{left=");
        sb2.append(this.f3067a);
        sb2.append(", top=");
        sb2.append(this.f3068b);
        sb2.append(", right=");
        sb2.append(this.f3069c);
        sb2.append(", bottom=");
        return a1.a.o(sb2, this.f3070d, '}');
    }
}
