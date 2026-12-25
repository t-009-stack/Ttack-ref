package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f8670a;

    public /* synthetic */ a(long j7) {
        this.f8670a = j7;
    }

    public static long a(long j7, int i10, int i11, int i12, int i13, int i14) {
        if ((i14 & 1) != 0) {
            i10 = j(j7);
        }
        if ((i14 & 2) != 0) {
            i11 = h(j7);
        }
        if ((i14 & 4) != 0) {
            i12 = i(j7);
        }
        if ((i14 & 8) != 0) {
            i13 = g(j7);
        }
        if (i11 < i10 || i13 < i12 || i10 < 0 || i12 < 0) {
            i.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return b.h(i10, i11, i12, i13);
    }

    public static final boolean b(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final boolean c(long j7) {
        int i10 = (int) (3 & j7);
        int i11 = (((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1);
        if ((((int) (j7 >> (i11 + 46))) & ((1 << (18 - i11)) - 1)) != 0) {
            return true;
        }
        return false;
    }

    public static final boolean d(long j7) {
        int i10 = (int) (3 & j7);
        if ((((int) (j7 >> 33)) & ((1 << (((((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1)) + 13)) - 1)) != 0) {
            return true;
        }
        return false;
    }

    public static final boolean e(long j7) {
        int i10;
        int i11 = (int) (3 & j7);
        int i12 = (((i11 & 2) >> 1) * 3) + ((i11 & 1) << 1);
        int i13 = (1 << (18 - i12)) - 1;
        int i14 = ((int) (j7 >> (i12 + 15))) & i13;
        int i15 = ((int) (j7 >> (i12 + 46))) & i13;
        if (i15 == 0) {
            i10 = Integer.MAX_VALUE;
        } else {
            i10 = i15 - 1;
        }
        if (i14 == i10) {
            return true;
        }
        return false;
    }

    public static final boolean f(long j7) {
        int i10;
        int i11 = (int) (3 & j7);
        int i12 = (1 << (((((i11 & 2) >> 1) * 3) + ((i11 & 1) << 1)) + 13)) - 1;
        int i13 = ((int) (j7 >> 2)) & i12;
        int i14 = ((int) (j7 >> 33)) & i12;
        if (i14 == 0) {
            i10 = Integer.MAX_VALUE;
        } else {
            i10 = i14 - 1;
        }
        if (i13 == i10) {
            return true;
        }
        return false;
    }

    public static final int g(long j7) {
        int i10 = (int) (3 & j7);
        int i11 = (((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1);
        int i12 = ((int) (j7 >> (i11 + 46))) & ((1 << (18 - i11)) - 1);
        if (i12 == 0) {
            return Integer.MAX_VALUE;
        }
        return i12 - 1;
    }

    public static final int h(long j7) {
        int i10 = (int) (3 & j7);
        int i11 = (int) (j7 >> 33);
        int i12 = i11 & ((1 << (((((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1)) + 13)) - 1);
        if (i12 == 0) {
            return Integer.MAX_VALUE;
        }
        return i12 - 1;
    }

    public static final int i(long j7) {
        int i10 = (int) (3 & j7);
        int i11 = (((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1);
        return ((int) (j7 >> (i11 + 15))) & ((1 << (18 - i11)) - 1);
    }

    public static final int j(long j7) {
        int i10 = (int) (3 & j7);
        return ((int) (j7 >> 2)) & ((1 << (((((i10 & 2) >> 1) * 3) + ((i10 & 1) << 1)) + 13)) - 1);
    }

    public static String k(long j7) {
        String valueOf;
        int h6 = h(j7);
        String str = "Infinity";
        if (h6 == Integer.MAX_VALUE) {
            valueOf = "Infinity";
        } else {
            valueOf = String.valueOf(h6);
        }
        int g5 = g(j7);
        if (g5 != Integer.MAX_VALUE) {
            str = String.valueOf(g5);
        }
        StringBuilder sb2 = new StringBuilder("Constraints(minWidth = ");
        sb2.append(j(j7));
        sb2.append(", maxWidth = ");
        sb2.append(valueOf);
        sb2.append(", minHeight = ");
        sb2.append(i(j7));
        sb2.append(", maxHeight = ");
        return e2.a.k(sb2, str, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            if (this.f8670a != ((a) obj).f8670a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f8670a);
    }

    public final String toString() {
        return k(this.f8670a);
    }
}
