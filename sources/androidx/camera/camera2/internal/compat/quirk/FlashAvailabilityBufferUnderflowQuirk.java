package androidx.camera.camera2.internal.compat.quirk;

import android.util.Pair;
import f0.v1;
import java.util.HashSet;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class FlashAvailabilityBufferUnderflowQuirk implements v1 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f398a;

    static {
        HashSet hashSet = new HashSet();
        f398a = hashSet;
        Locale locale = Locale.US;
        hashSet.add(new Pair("sprd".toLowerCase(locale), "lemp".toLowerCase(locale)));
        hashSet.add(new Pair("sprd".toLowerCase(locale), "DM20C".toLowerCase(locale)));
    }
}
