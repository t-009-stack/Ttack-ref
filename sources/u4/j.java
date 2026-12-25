package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final long f8673a;

    public /* synthetic */ j(long j7) {
        this.f8673a = j7;
    }

    public static final boolean a(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final long b(long j7, long j9) {
        return ((((int) (j7 >> 32)) - ((int) (j9 >> 32))) << 32) | ((((int) (j7 & 4294967295L)) - ((int) (j9 & 4294967295L))) & 4294967295L);
    }

    public static final long c(long j7, long j9) {
        return ((((int) (j7 >> 32)) + ((int) (j9 >> 32))) << 32) | ((((int) (j7 & 4294967295L)) + ((int) (j9 & 4294967295L))) & 4294967295L);
    }

    public static String d(long j7) {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append((int) (j7 >> 32));
        sb2.append(", ");
        return a1.a.o(sb2, (int) (j7 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            if (this.f8673a != ((j) obj).f8673a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8673a);
    }

    public final String toString() {
        return d(this.f8673a);
    }
}
