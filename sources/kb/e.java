package kb;

import android.content.Context;
import android.view.View;
import org.maplibre.android.maps.renderer.MapRenderer;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class e extends MapRenderer {

    /* renamed from: a, reason: collision with root package name */
    public final b f5901a;

    public e(Context context, b bVar, String str) {
        super(context, str);
        this.f5901a = bVar;
        bVar.setDetachedListener(new h3.c(8, this));
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final org.maplibre.android.maps.renderer.a getRenderingRefreshMode() {
        return this.f5901a.getRenderingRefreshMode();
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final View getView() {
        return this.f5901a;
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onStart() {
        a aVar = this.f5901a.R;
        synchronized (aVar.f5892e0) {
            aVar.R = false;
            aVar.Y = true;
            aVar.f5888a0 = false;
            aVar.f5892e0.notifyAll();
            while (!aVar.Q && aVar.S && !aVar.f5888a0) {
                try {
                    aVar.f5892e0.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void onStop() {
        a aVar = this.f5901a.R;
        synchronized (aVar.f5892e0) {
            aVar.R = true;
            aVar.f5892e0.notifyAll();
            while (!aVar.Q && !aVar.S) {
                try {
                    aVar.f5892e0.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void queueEvent(Runnable runnable) {
        a aVar = this.f5901a.R;
        synchronized (aVar.f5892e0) {
            aVar.f5889b0.add(runnable);
            aVar.f5892e0.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void requestRender() {
        a aVar = this.f5901a.R;
        synchronized (aVar.f5892e0) {
            aVar.Y = true;
            aVar.f5892e0.notifyAll();
        }
    }

    @Override // org.maplibre.android.maps.renderer.MapRenderer
    public final void setRenderingRefreshMode(org.maplibre.android.maps.renderer.a aVar) {
        this.f5901a.setRenderingRefreshMode(aVar);
    }

    @Override // org.maplibre.android.maps.renderer.MapRendererScheduler
    public final void waitForEmpty() {
        a aVar = this.f5901a.R;
        synchronized (aVar.f5892e0) {
            while (!aVar.f5889b0.isEmpty()) {
                try {
                    aVar.f5892e0.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}
