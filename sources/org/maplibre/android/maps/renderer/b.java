package org.maplibre.android.maps.renderer;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends lb.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f7453d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context, TextureView textureView, String str, boolean z3, Runnable runnable) {
        super(context, str);
        this.f7453d = runnable;
        this.f6305c = textureView;
        this.f6304b = z3;
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onSurfaceCreated(Surface surface) {
        this.f7453d.run();
        super.onSurfaceCreated(surface);
    }
}
