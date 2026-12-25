package h5;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.window.OnBackInvokedDispatcher;
import b6.l;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a {
    public static Object a(String str, Bundle bundle) {
        return bundle.getParcelable(str, f.a.class);
    }

    public static w b(t.b bVar) {
        Long l10 = (Long) bVar.a(CameraCharacteristics.REQUEST_RECOMMENDED_TEN_BIT_DYNAMIC_RANGE_PROFILE);
        if (l10 != null) {
            return (w) u.a.f8618a.get(l10);
        }
        return null;
    }

    public static String c(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static final void e(y4.w wVar, l lVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (lVar != null && (findOnBackInvokedDispatcher = wVar.findOnBackInvokedDispatcher()) != null) {
            findOnBackInvokedDispatcher.registerOnBackInvokedCallback(1000000, lVar);
        }
    }

    public static final void f(y4.w wVar, l lVar) {
        OnBackInvokedDispatcher findOnBackInvokedDispatcher;
        if (lVar != null && (findOnBackInvokedDispatcher = wVar.findOnBackInvokedDispatcher()) != null) {
            findOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(lVar);
        }
    }
}
