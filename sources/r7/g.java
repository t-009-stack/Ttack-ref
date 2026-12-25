package r7;

import java.lang.reflect.Array;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final float[][] f8007a = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 2787, 8);

    static {
        int i10;
        for (int i11 = 0; i11 < 2787; i11++) {
            int i12 = q7.a.f7698b[i11];
            int i13 = i12 & 1;
            int i14 = 0;
            while (i14 < 8) {
                float f10 = 0.0f;
                while (true) {
                    i10 = i12 & 1;
                    if (i10 == i13) {
                        f10 += 1.0f;
                        i12 >>= 1;
                    }
                }
                f8007a[i11][7 - i14] = f10 / 17.0f;
                i14++;
                i13 = i10;
            }
        }
    }
}
