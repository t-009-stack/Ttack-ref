package z0;

import java.util.NoSuchElementException;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f10572a = new int[0];

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f10573b = new long[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f10574c = new Object[0];

    public static final int a(int i10, int i11, int[] iArr) {
        j.f("array", iArr);
        int i12 = i10 - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i11) {
                i13 = i14 + 1;
            } else if (i15 > i11) {
                i12 = i14 - 1;
            } else {
                return i14;
            }
        }
        return ~i13;
    }

    public static final int b(long[] jArr, int i10, long j7) {
        j.f("array", jArr);
        int i11 = i10 - 1;
        int i12 = 0;
        while (i12 <= i11) {
            int i13 = (i12 + i11) >>> 1;
            long j9 = jArr[i13];
            if (j9 < j7) {
                i12 = i13 + 1;
            } else if (j9 > j7) {
                i11 = i13 - 1;
            } else {
                return i13;
            }
        }
        return ~i12;
    }

    public static final void c(String str) {
        j.f("message", str);
        throw new IllegalArgumentException(str);
    }

    public static final void d(String str) {
        j.f("message", str);
        throw new IndexOutOfBoundsException(str);
    }

    public static final void e(String str) {
        j.f("message", str);
        throw new NoSuchElementException(str);
    }
}
