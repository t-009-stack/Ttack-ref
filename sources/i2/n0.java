package i2;

import android.view.accessibility.AccessibilityManager;
import k2.j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n0 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final j1 P = k2.s.x(Boolean.FALSE);

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z3) {
        this.P.setValue(Boolean.valueOf(z3));
    }
}
