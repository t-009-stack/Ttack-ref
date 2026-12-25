package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {
    public static final long a(int i10, int i11, int i12, int i13) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (i11 >= i10) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (i13 >= i12) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z13 = z3 & z10;
        if (i10 >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z14 = z13 & z11;
        if (i12 >= 0) {
            z12 = true;
        }
        if (!(z12 & z14)) {
            i.a("maxWidth must be >= than minWidth,\nmaxHeight must be >= than minHeight,\nminWidth and minHeight must be >= 0");
        }
        return h(i10, i11, i12, i13);
    }

    public static /* synthetic */ long b(int i10, int i11, int i12) {
        if ((i12 & 2) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i12 & 8) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        return a(0, i10, 0, i11);
    }

    public static final int c(int i10) {
        if (i10 < 8191) {
            return 13;
        }
        if (i10 < 32767) {
            return 15;
        }
        if (i10 < 65535) {
            return 16;
        }
        if (i10 < 262143) {
            return 18;
        }
        return 255;
    }

    public static final long d(long j7, long j9) {
        int i10 = (int) (j9 >> 32);
        int j10 = a.j(j7);
        int h6 = a.h(j7);
        if (i10 < j10) {
            i10 = j10;
        }
        if (i10 <= h6) {
            h6 = i10;
        }
        int i11 = (int) (j9 & 4294967295L);
        int i12 = a.i(j7);
        int g5 = a.g(j7);
        if (i11 < i12) {
            i11 = i12;
        }
        if (i11 <= g5) {
            g5 = i11;
        }
        return (h6 << 32) | (g5 & 4294967295L);
    }

    public static final long e(long j7, long j9) {
        int j10 = a.j(j7);
        int h6 = a.h(j7);
        int i10 = a.i(j7);
        int g5 = a.g(j7);
        int j11 = a.j(j9);
        if (j11 < j10) {
            j11 = j10;
        }
        if (j11 > h6) {
            j11 = h6;
        }
        int h10 = a.h(j9);
        if (h10 >= j10) {
            j10 = h10;
        }
        if (j10 <= h6) {
            h6 = j10;
        }
        int i11 = a.i(j9);
        if (i11 < i10) {
            i11 = i10;
        }
        if (i11 > g5) {
            i11 = g5;
        }
        int g10 = a.g(j9);
        if (g10 >= i10) {
            i10 = g10;
        }
        if (i10 <= g5) {
            g5 = i10;
        }
        return a(j11, h6, i11, g5);
    }

    public static final int f(long j7, int i10) {
        int i11 = a.i(j7);
        int g5 = a.g(j7);
        if (i10 < i11) {
            i10 = i11;
        }
        if (i10 > g5) {
            return g5;
        }
        return i10;
    }

    public static final int g(long j7, int i10) {
        int j9 = a.j(j7);
        int h6 = a.h(j7);
        if (i10 < j9) {
            i10 = j9;
        }
        if (i10 > h6) {
            return h6;
        }
        return i10;
    }

    public static final long h(int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        if (i13 == Integer.MAX_VALUE) {
            i14 = i12;
        } else {
            i14 = i13;
        }
        int c10 = c(i14);
        if (i11 == Integer.MAX_VALUE) {
            i15 = i10;
        } else {
            i15 = i11;
        }
        int c11 = c(i15);
        if (c10 + c11 > 31) {
            k(i15, i14);
        }
        int i16 = i11 + 1;
        int i17 = i13 + 1;
        int i18 = c11 - 13;
        return ((i16 & (~(i16 >> 31))) << 33) | ((i18 >> 1) + (i18 & 1)) | (i10 << 2) | (i12 << (c11 + 2)) | ((i17 & (~(i17 >> 31))) << (c11 + 33));
    }

    public static final long i(long j7, int i10, int i11) {
        int j9 = a.j(j7) + i10;
        int i12 = 0;
        if (j9 < 0) {
            j9 = 0;
        }
        int h6 = a.h(j7);
        if (h6 != Integer.MAX_VALUE && (h6 = h6 + i10) < 0) {
            h6 = 0;
        }
        int i13 = a.i(j7) + i11;
        if (i13 < 0) {
            i13 = 0;
        }
        int g5 = a.g(j7);
        if (g5 == Integer.MAX_VALUE || (g5 = g5 + i11) >= 0) {
            i12 = g5;
        }
        return a(j9, h6, i13, i12);
    }

    public static /* synthetic */ long j(int i10, int i11, int i12, long j7) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return i(j7, i10, i11);
    }

    public static final void k(int i10, int i11) {
        throw new IllegalArgumentException("Can't represent a width of " + i10 + " and height of " + i11 + " in Constraints");
    }

    public static final Void l(int i10) {
        throw new IllegalArgumentException(e2.a.h(i10, "Can't represent a size of ", " in Constraints"));
    }
}
