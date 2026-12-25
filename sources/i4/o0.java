package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 {

    /* renamed from: b, reason: collision with root package name */
    public static final long f4776b = f0.b(0, 0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f4777c = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f4778a;

    public /* synthetic */ o0(long j7) {
        this.f4778a = j7;
    }

    public static boolean a(long j7, Object obj) {
        if (!(obj instanceof o0) || j7 != ((o0) obj).f4778a) {
            return false;
        }
        return true;
    }

    public static final boolean b(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final boolean c(long j7) {
        if (((int) (j7 >> 32)) == ((int) (j7 & 4294967295L))) {
            return true;
        }
        return false;
    }

    public static final int d(long j7) {
        return e(j7) - f(j7);
    }

    public static final int e(long j7) {
        return Math.max((int) (j7 >> 32), (int) (j7 & 4294967295L));
    }

    public static final int f(long j7) {
        return Math.min((int) (j7 >> 32), (int) (j7 & 4294967295L));
    }

    public static final boolean g(long j7) {
        if (((int) (j7 >> 32)) > ((int) (j7 & 4294967295L))) {
            return true;
        }
        return false;
    }

    public static String h(long j7) {
        StringBuilder sb2 = new StringBuilder("TextRange(");
        sb2.append((int) (j7 >> 32));
        sb2.append(", ");
        return a1.a.o(sb2, (int) (j7 & 4294967295L), ')');
    }

    public final boolean equals(Object obj) {
        return a(this.f4778a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.f4778a);
    }

    public final String toString() {
        return h(this.f4778a);
    }
}
