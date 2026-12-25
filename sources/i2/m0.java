package i2;

import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;
import k2.j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 implements AccessibilityManager$AccessibilityServicesStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final j1 f4603a;

    /* renamed from: b, reason: collision with root package name */
    public final j1 f4604b;

    public m0(o0 o0Var) {
        Boolean bool = Boolean.FALSE;
        this.f4603a = k2.s.x(bool);
        this.f4604b = k2.s.x(bool);
    }

    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.f4603a.setValue(Boolean.valueOf(o0.a(accessibilityManager)));
        this.f4604b.setValue(Boolean.valueOf(o0.c(accessibilityManager)));
    }
}
