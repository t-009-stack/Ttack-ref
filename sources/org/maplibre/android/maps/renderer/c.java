package org.maplibre.android.maps.renderer;

import android.content.Context;
import android.view.Surface;
import kb.e;
import org.maplibre.android.maps.renderer.egl.d;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends e {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Runnable f7454b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [android.opengl.GLSurfaceView$EGLContextFactory, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.opengl.GLSurfaceView$EGLWindowSurfaceFactory, java.lang.Object] */
    public c(Context context, kb.b bVar, String str, Runnable runnable) {
        super(context, bVar, str);
        this.f7454b = runnable;
        bVar.setEGLContextFactory(new Object());
        bVar.setEGLWindowSurfaceFactory(new Object());
        bVar.setEGLConfigChooser(new d(false));
        bVar.setRenderer(this);
        bVar.setRenderingRefreshMode(a.WHEN_DIRTY);
        bVar.setPreserveEGLContextOnPause(true);
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onSurfaceCreated(Surface surface) {
        this.f7454b.run();
        super.onSurfaceCreated(surface);
    }
}
