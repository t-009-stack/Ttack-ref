package i2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g1 implements r0 {

    /* renamed from: a, reason: collision with root package name */
    public final y2.i f4587a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4588b;

    public g1(y2.i iVar, int i10) {
        this.f4587a = iVar;
        this.f4588b = i10;
    }

    @Override // i2.r0
    public final int a(u4.k kVar, long j7, int i10) {
        int i11 = (int) (j7 & 4294967295L);
        int i12 = this.f4588b;
        if (i10 >= i11 - (i12 * 2)) {
            return Math.round((1 + 0.0f) * ((i11 - i10) / 2.0f));
        }
        return f2.e.l(this.f4587a.a(i10, i11), i12, (i11 - i12) - i10);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof g1) {
                g1 g1Var = (g1) obj;
                if (!this.f4587a.equals(g1Var.f4587a) || this.f4588b != g1Var.f4588b) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4588b) + (Float.hashCode(this.f4587a.f9657a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Vertical(alignment=");
        sb2.append(this.f4587a);
        sb2.append(", margin=");
        return a1.a.o(sb2, this.f4588b, ')');
    }
}
