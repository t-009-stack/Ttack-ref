package y0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final long f9575a;

    public static long a(int i10, int i11) {
        return (i11 & 4294967295L) | (i10 << 32);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            if (this.f9575a != ((i) obj).f9575a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f9575a);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        long j7 = this.f9575a;
        sb2.append((int) (j7 >> 32));
        sb2.append(", ");
        return a1.a.o(sb2, (int) (j7 & 4294967295L), ')');
    }
}
