package androidx.camera.camera2.internal.compat.quirk;

import android.os.Build;
import f0.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class ExcludedSupportedSizesQuirk implements v1 {
    public static boolean b() {
        if ("Nokia".equalsIgnoreCase(Build.BRAND)) {
            String str = Build.DEVICE;
            if ("B2N".equalsIgnoreCase(str) || "B2N_sprout".equalsIgnoreCase(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean c() {
        if ("SAMSUNG".equalsIgnoreCase(Build.BRAND) && "a05s".equalsIgnoreCase(Build.DEVICE) && Build.MODEL.toUpperCase().contains("SM-A057")) {
            return true;
        }
        return false;
    }
}
