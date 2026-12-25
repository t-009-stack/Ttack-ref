package org.maplibre.android.maps.renderer;

import android.content.Context;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.s;
import org.maplibre.android.maps.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@h.a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class MapRenderer implements MapRendererScheduler {
    private static final String TAG = "Mbgl-MapRenderer";
    private s onFpsChangedListener;
    private long timeElapsed;
    private long nativePtr = 0;
    private double expectedRenderTime = 0.0d;

    static {
        za.a.a();
    }

    public MapRenderer(Context context, String str) {
        nativeInitialize(this, context.getResources().getDisplayMetrics().density, str);
    }

    public static MapRenderer create(w wVar, Context context, Runnable runnable) {
        String str;
        if (wVar.f7484r0) {
            str = wVar.f7485s0;
        } else {
            str = null;
        }
        if (wVar.v0) {
            return MapRendererFactory.newTextureViewMapRenderer(context, new TextureView(context), str, wVar.f7488w0, runnable);
        }
        return MapRendererFactory.newSurfaceViewMapRenderer(context, str, wVar.f7483q0, runnable);
    }

    private native void nativeInitialize(MapRenderer mapRenderer, float f10, String str);

    private native void nativeOnSurfaceChanged(int i10, int i11);

    private native void nativeOnSurfaceCreated(Surface surface);

    private native void nativeOnSurfaceDestroyed();

    private native void nativeRender();

    private native void nativeSetSwapBehaviorFlush(boolean z3);

    private void updateFps() {
        long nanoTime = System.nanoTime();
        if (this.timeElapsed <= 0) {
            this.timeElapsed = nanoTime;
            return;
        }
        throw null;
    }

    public native void finalize() throws Throwable;

    public abstract a getRenderingRefreshMode();

    public abstract View getView();

    public native void nativeReset();

    public void onDrawFrame() {
        long nanoTime = System.nanoTime();
        try {
            nativeRender();
        } catch (Error e) {
            Logger.e(TAG, e.getMessage());
        }
        double nanoTime2 = System.nanoTime() - nanoTime;
        double d10 = this.expectedRenderTime;
        if (nanoTime2 < d10) {
            try {
                Thread.sleep((long) ((d10 - nanoTime2) / 1000000.0d));
            } catch (InterruptedException e10) {
                Logger.e(TAG, e10.getMessage());
            }
        }
    }

    public void onSurfaceChanged(int i10, int i11) {
        nativeOnSurfaceChanged(i10, i11);
    }

    public void onSurfaceCreated(Surface surface) {
        nativeOnSurfaceCreated(surface);
    }

    public void onSurfaceDestroyed() {
        nativeOnSurfaceDestroyed();
    }

    public void queueEvent(MapRendererRunnable mapRendererRunnable) {
        queueEvent((Runnable) mapRendererRunnable);
    }

    public void setMaximumFps(int i10) {
        if (i10 <= 0) {
            return;
        }
        this.expectedRenderTime = 1.0E9d / i10;
    }

    public abstract void setRenderingRefreshMode(a aVar);

    public void setSwapBehaviorFlush(boolean z3) {
        nativeSetSwapBehaviorFlush(z3);
    }

    public void onDestroy() {
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onStop() {
    }

    public void setOnFpsChangedListener(s sVar) {
    }
}
