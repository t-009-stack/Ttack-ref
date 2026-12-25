package y0;

import java.util.ConcurrentModificationException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f9599a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f9600b = new long[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Object f9601c = new Object();

    public static final int a(f fVar, Object obj, int i10) {
        int i11 = fVar.R;
        if (i11 == 0) {
            return -1;
        }
        try {
            int a10 = z0.a.a(i11, i10, fVar.P);
            if (a10 < 0 || s8.j.b(obj, fVar.Q[a10])) {
                return a10;
            }
            int i12 = a10 + 1;
            while (i12 < i11 && fVar.P[i12] == i10) {
                if (s8.j.b(obj, fVar.Q[i12])) {
                    return i12;
                }
                i12++;
            }
            for (int i13 = a10 - 1; i13 >= 0 && fVar.P[i13] == i10; i13--) {
                if (s8.j.b(obj, fVar.Q[i13])) {
                    return i13;
                }
            }
            return ~i12;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }
}
