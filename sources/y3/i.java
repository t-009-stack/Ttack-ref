package y3;

import android.content.ClipboardManager;
import android.content.Context;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements a1 {

    /* renamed from: a, reason: collision with root package name */
    public final ClipboardManager f9742a;

    public i(Context context) {
        Object systemService = context.getSystemService("clipboard");
        s8.j.d("null cannot be cast to non-null type android.content.ClipboardManager", systemService);
        this.f9742a = (ClipboardManager) systemService;
    }
}
