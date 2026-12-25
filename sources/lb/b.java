package lb;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import javax.microedition.khronos.egl.EGL10;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends Thread implements TextureView.SurfaceTextureListener {
    public final org.maplibre.android.maps.renderer.b P;
    public final Object Q = new Object();
    public final LinkedList R = new LinkedList();
    public SurfaceTexture S;
    public boolean T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f6299a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f6300b0;

    /* renamed from: c0, reason: collision with root package name */
    public final a f6301c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f6302d0;

    public b(TextureView textureView, org.maplibre.android.maps.renderer.b bVar) {
        boolean z3 = bVar.f6304b;
        textureView.setOpaque(!z3);
        textureView.setSurfaceTextureListener(this);
        this.P = bVar;
        this.f6301c0 = new a(new WeakReference(textureView), z3);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
        synchronized (this.Q) {
            this.S = surfaceTexture;
            this.U = i10;
            this.V = i11;
            this.W = true;
            this.Q.notifyAll();
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        synchronized (this.Q) {
            this.S = null;
            this.Z = true;
            this.W = false;
            this.Q.notifyAll();
            while (this.T && !this.f6300b0) {
                try {
                    this.Q.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
        synchronized (this.Q) {
            this.U = i10;
            this.V = i11;
            this.X = true;
            this.W = true;
            this.Q.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i10;
        Runnable runnable;
        boolean z3;
        boolean z10;
        int i11;
        int i12;
        while (true) {
            try {
                synchronized (this.Q) {
                    while (!this.f6299a0) {
                        i10 = -1;
                        if (!this.R.isEmpty()) {
                            runnable = (Runnable) this.R.remove(0);
                            z3 = false;
                            z10 = false;
                            i11 = -1;
                        } else {
                            if (this.Z) {
                                this.f6301c0.d();
                                this.Z = false;
                                this.T = false;
                                this.Q.notifyAll();
                            } else if (this.f6302d0) {
                                this.f6301c0.c();
                                this.f6302d0 = false;
                            } else if (this.S != null && !this.Y && this.W) {
                                i10 = this.U;
                                int i13 = this.V;
                                a aVar = this.f6301c0;
                                if (aVar.f6297f == EGL10.EGL_NO_CONTEXT) {
                                    this.T = true;
                                    z3 = true;
                                    z10 = false;
                                } else if (aVar.f6298g == EGL10.EGL_NO_SURFACE) {
                                    this.T = true;
                                    z10 = true;
                                    z3 = false;
                                } else {
                                    this.W = false;
                                    z3 = false;
                                    z10 = false;
                                }
                                i11 = i13;
                                runnable = null;
                            } else {
                                this.Q.wait();
                            }
                            z3 = false;
                            z10 = false;
                            i11 = -1;
                            runnable = null;
                        }
                    }
                    this.f6301c0.a();
                    synchronized (this.Q) {
                        this.T = false;
                        this.f6300b0 = true;
                        this.Q.notifyAll();
                    }
                    return;
                }
                if (runnable != null) {
                    runnable.run();
                } else {
                    if (z3) {
                        this.f6301c0.e();
                        synchronized (this.Q) {
                            try {
                                if (!this.f6301c0.b()) {
                                    this.Z = true;
                                } else {
                                    this.P.onSurfaceCreated(null);
                                    this.P.onSurfaceChanged(i10, i11);
                                }
                            } finally {
                            }
                        }
                    } else if (z10) {
                        synchronized (this.Q) {
                            this.f6301c0.b();
                        }
                        this.P.onSurfaceChanged(i10, i11);
                    } else if (this.X) {
                        this.P.onSurfaceChanged(i10, i11);
                        this.X = false;
                    } else if (this.f6301c0.f6298g != EGL10.EGL_NO_SURFACE) {
                        this.P.onDrawFrame();
                        a aVar2 = this.f6301c0;
                        if (!aVar2.f6295c.eglSwapBuffers(aVar2.e, aVar2.f6298g)) {
                            i12 = aVar2.f6295c.eglGetError();
                        } else {
                            i12 = 12288;
                        }
                        if (i12 == 12288) {
                            continue;
                        } else if (i12 != 12302) {
                            Logger.w("Mbgl-TextureViewRenderThread", "eglSwapBuffer error: " + i12 + ". Waiting or new surface");
                            synchronized (this.Q) {
                                this.S = null;
                                this.Z = true;
                            }
                        } else {
                            Logger.w("Mbgl-TextureViewRenderThread", "Context lost. Waiting for re-aquire");
                            synchronized (this.Q) {
                                this.S = null;
                                this.Z = true;
                                this.f6302d0 = true;
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                this.f6301c0.a();
                synchronized (this.Q) {
                    this.T = false;
                    this.f6300b0 = true;
                    this.Q.notifyAll();
                    return;
                }
            } catch (Throwable th) {
                this.f6301c0.a();
                synchronized (this.Q) {
                    this.T = false;
                    this.f6300b0 = true;
                    this.Q.notifyAll();
                    throw th;
                }
            }
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }
}
