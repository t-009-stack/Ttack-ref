package p6;

import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.WindowManager;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f implements e, g {

    /* renamed from: b, reason: collision with root package name */
    public static final f f7585b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final f f7586c = new Object();

    @Override // p6.e
    public float b(ContextWrapper contextWrapper) {
        return ((WindowManager) contextWrapper.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getDensity();
    }

    @Override // p6.g
    public o6.a c(ContextWrapper contextWrapper, e eVar) {
        WindowManager windowManager;
        j.f("densityCompatHelper", eVar);
        if (contextWrapper.isUiContext()) {
            windowManager = (WindowManager) contextWrapper.getSystemService(WindowManager.class);
        } else {
            windowManager = (WindowManager) contextWrapper.getApplicationContext().getSystemService(WindowManager.class);
        }
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        j.e("getBounds(...)", bounds);
        return new o6.a(bounds, windowManager.getCurrentWindowMetrics().getDensity());
    }
}
