package lb;

import android.view.TextureView;
import android.view.View;
import org.maplibre.android.maps.renderer.MapRenderer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class c extends MapRenderer {

    /* renamed from: a, reason: collision with root package name */
    public b f6303a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f6304b;

    /* renamed from: c, reason: collision with root package name */
    public TextureView f6305c;

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final org.maplibre.android.maps.renderer.a getRenderingRefreshMode() {
        throw new RuntimeException("getRenderingRefreshMode is not supported for TextureViewMapRenderer. Use SurfaceViewMapRenderer to set the rendering refresh mode.");
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final View getView() {
        return this.f6305c;
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onDestroy() {
        b bVar = this.f6303a;
        synchronized (bVar.Q) {
            bVar.f6299a0 = true;
            bVar.Q.notifyAll();
            while (!bVar.f6300b0) {
                try {
                    bVar.Q.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onStart() {
        b bVar = this.f6303a;
        synchronized (bVar.Q) {
            bVar.Y = false;
            bVar.Q.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onStop() {
        b bVar = this.f6303a;
        synchronized (bVar.Q) {
            bVar.Y = true;
            bVar.Q.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void queueEvent(Runnable runnable) {
        b bVar = this.f6303a;
        if (runnable != null) {
            synchronized (bVar.Q) {
                bVar.R.add(runnable);
                bVar.Q.notifyAll();
            }
            return;
        }
        bVar.getClass();
        throw new IllegalArgumentException("runnable must not be null");
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void requestRender() {
        b bVar = this.f6303a;
        synchronized (bVar.Q) {
            bVar.W = true;
            bVar.Q.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void setRenderingRefreshMode(org.maplibre.android.maps.renderer.a aVar) {
        throw new RuntimeException("setRenderingRefreshMode is not supported for TextureViewMapRenderer. Use SurfaceViewMapRenderer to set the rendering refresh mode.");
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void waitForEmpty() {
        b bVar = this.f6303a;
        synchronized (bVar.Q) {
            while (!bVar.R.isEmpty()) {
                try {
                    bVar.Q.wait(0L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
