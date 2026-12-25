package kb;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import e0.g;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class d extends SurfaceView implements SurfaceHolder.Callback2 {
    public final g P;
    public e Q;
    public a R;
    public c S;
    public boolean T;

    public d(Context context) {
        super(context);
        this.P = new g(15);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-2);
        holder.addCallback(this);
    }

    public final void finalize() {
        try {
            a aVar = this.R;
            if (aVar != null && aVar.isAlive()) {
                this.R.c();
            }
        } finally {
            super.finalize();
        }
    }

    public org.maplibre.android.maps.renderer.a getRenderingRefreshMode() {
        org.maplibre.android.maps.renderer.a aVar;
        a aVar2 = this.R;
        synchronized (aVar2.f5892e0) {
            aVar = aVar2.X;
        }
        return aVar;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        org.maplibre.android.maps.renderer.a aVar;
        super.onAttachedToWindow();
        if (this.T && this.Q != null) {
            org.maplibre.android.maps.renderer.a aVar2 = org.maplibre.android.maps.renderer.a.WHEN_DIRTY;
            a aVar3 = this.R;
            if (aVar3 != null) {
                synchronized (aVar3.f5892e0) {
                    aVar = aVar3.X;
                }
            } else {
                aVar = aVar2;
            }
            b bVar = (b) this;
            bVar.R = new a(bVar.U);
            if (aVar != aVar2) {
                a aVar4 = this.R;
                synchronized (aVar4.f5892e0) {
                    aVar4.X = aVar;
                    aVar4.f5892e0.notifyAll();
                }
            }
            this.R.start();
        }
        this.T = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        c cVar = this.S;
        if (cVar != null) {
            ((e) ((h3.c) cVar).Q).nativeReset();
        }
        a aVar = this.R;
        if (aVar != null && aVar.isAlive()) {
            this.R.c();
        }
        this.T = true;
        super.onDetachedFromWindow();
    }

    public void setDetachedListener(c cVar) {
        if (this.S == null) {
            this.S = cVar;
            return;
        }
        throw new IllegalArgumentException("Detached from window listener has been already set.");
    }

    public void setRenderer(e eVar) {
        if (this.R == null) {
            this.Q = eVar;
            b bVar = (b) this;
            bVar.R = new a(bVar.U);
            this.R.start();
            return;
        }
        throw new IllegalStateException("setRenderer has already been called for this instance.");
    }

    public void setRenderingRefreshMode(org.maplibre.android.maps.renderer.a aVar) {
        a aVar2 = this.R;
        synchronized (aVar2.f5892e0) {
            aVar2.X = aVar;
            aVar2.f5892e0.notifyAll();
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        a aVar = this.R;
        synchronized (aVar.f5892e0) {
            try {
                aVar.V = i11;
                aVar.W = i12;
                aVar.f5890c0 = true;
                aVar.Y = true;
                aVar.f5888a0 = false;
                if (Thread.currentThread() == aVar) {
                    return;
                }
                aVar.f5892e0.notifyAll();
                while (!aVar.Q && !aVar.S && !aVar.f5888a0 && aVar.f5894g0 && aVar.f5895h0 && aVar.b()) {
                    try {
                        aVar.f5892e0.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        a aVar = this.R;
        synchronized (aVar.f5892e0) {
            aVar.T = true;
            aVar.f5896i0 = false;
            aVar.f5892e0.notifyAll();
            while (aVar.U && !aVar.f5896i0 && !aVar.Q) {
                try {
                    aVar.f5892e0.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        a aVar = this.R;
        synchronized (aVar.f5892e0) {
            aVar.T = false;
            aVar.f5892e0.notifyAll();
            while (!aVar.Q && !aVar.U) {
                try {
                    aVar.f5892e0.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeededAsync(SurfaceHolder surfaceHolder, Runnable runnable) {
        a aVar = this.R;
        if (aVar != null) {
            synchronized (aVar.f5892e0) {
                try {
                    if (Thread.currentThread() == aVar) {
                        return;
                    }
                    aVar.Z = true;
                    aVar.Y = true;
                    aVar.f5888a0 = false;
                    aVar.f5891d0 = new a3.d(13, aVar.f5891d0, runnable);
                    aVar.f5892e0.notifyAll();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback2
    public final void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
    }
}
