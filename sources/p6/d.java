package p6;

import android.app.Activity;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.WindowManager;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements b, g {

    /* renamed from: b, reason: collision with root package name */
    public static final d f7583b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final d f7584c = new Object();

    @Override // p6.b
    public Rect a(Activity activity) {
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
        j.e("getBounds(...)", bounds);
        return bounds;
    }

    @Override // p6.g
    public o6.a c(ContextWrapper contextWrapper, e eVar) {
        j.f("densityCompatHelper", eVar);
        WindowManager windowManager = (WindowManager) contextWrapper.getSystemService(WindowManager.class);
        float f10 = contextWrapper.getResources().getDisplayMetrics().density;
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        j.e("getBounds(...)", bounds);
        return new o6.a(bounds, f10);
    }
}
