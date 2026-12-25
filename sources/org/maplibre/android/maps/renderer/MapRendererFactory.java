package org.maplibre.android.maps.renderer;

import android.content.Context;
import android.view.TextureView;
import kb.e;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@h.a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class MapRendererFactory {
    private MapRendererFactory() {
    }

    public static e newSurfaceViewMapRenderer(Context context, String str, boolean z3, Runnable runnable) {
        kb.b bVar = new kb.b(context);
        bVar.setZOrderMediaOverlay(z3);
        return new c(context, bVar, str, runnable);
    }

    public static lb.c newTextureViewMapRenderer(Context context, TextureView textureView, String str, boolean z3, Runnable runnable) {
        b bVar = new b(context, textureView, str, z3, runnable);
        lb.b bVar2 = new lb.b(textureView, bVar);
        bVar.f6303a = bVar2;
        bVar2.setName("TextureViewRenderer");
        bVar.f6303a.start();
        return bVar;
    }
}
