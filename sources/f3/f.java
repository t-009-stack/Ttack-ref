package f3;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f3526a;

    public f(Bitmap bitmap) {
        this.f3526a = bitmap;
    }

    public final int a() {
        Bitmap.Config config = this.f3526a.getConfig();
        s8.j.c(config);
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config != Bitmap.Config.ARGB_4444) {
            if (config == Bitmap.Config.RGBA_F16) {
                return 3;
            }
            if (config == Bitmap.Config.HARDWARE) {
                return 4;
            }
            return 0;
        }
        return 0;
    }
}
