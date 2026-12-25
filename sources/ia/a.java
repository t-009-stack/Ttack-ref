package ia;

import ha.f;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f4889a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(a9.b.f263a);
        j.e("this as java.lang.String).getBytes(charset)", bytes);
        f4889a = bytes;
    }

    public static final String a(f fVar, long j7) {
        if (j7 > 0) {
            long j9 = j7 - 1;
            if (fVar.g(j9) == 13) {
                String m10 = fVar.m(j9, a9.b.f263a);
                fVar.skip(2L);
                return m10;
            }
        }
        String m11 = fVar.m(j7, a9.b.f263a);
        fVar.skip(1L);
        return m11;
    }
}
