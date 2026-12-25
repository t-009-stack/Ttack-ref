package b5;

import android.app.Notification;
import android.graphics.Path;
import android.view.DisplayCutout;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c {
    public static Path a(DisplayCutout displayCutout) {
        return displayCutout.getCutoutPath();
    }

    public static void b(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void c(Notification.Builder builder, int i10) {
        builder.setForegroundServiceBehavior(i10);
    }
}
