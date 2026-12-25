package org.maplibre.android;

import android.content.Context;
import h.a;
import za.e;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class RenderingEngine {
    private static volatile e currentType = e.OPENGL;

    private RenderingEngine() {
    }

    public static e getCurrentType() {
        return currentType;
    }

    public static e getDefaultRenderingEngine(Context context) {
        return e.OPENGL;
    }

    public static void setCurrentType(e eVar) {
        if (!MapLibre.hasInstance()) {
            e eVar2 = e.OPENGL;
            if (eVar == eVar2) {
                currentType = eVar;
                return;
            }
            throw new UnsupportedOperationException("This MapLibre Android build supports only " + eVar2 + ". Use the multiBackend flavor to switch backends at runtime.");
        }
        throw new IllegalStateException("RenderingEngine.setCurrentType() must be called before MapLibre.getInstance().");
    }
}
