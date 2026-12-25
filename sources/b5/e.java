package b5;

import android.app.NotificationManager;
import com.oxprobabillity.hardtack.MainActivity;
import java.util.HashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final NotificationManager f824a;

    static {
        new HashSet();
    }

    public e(MainActivity mainActivity) {
        this.f824a = (NotificationManager) mainActivity.getSystemService("notification");
    }
}
