package kb;

import e0.g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import s.b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a extends Thread {
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public int V;
    public int W;
    public org.maplibre.android.maps.renderer.a X;
    public boolean Y;
    public boolean Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f5888a0;

    /* renamed from: b0, reason: collision with root package name */
    public final ArrayList f5889b0;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f5890c0;

    /* renamed from: d0, reason: collision with root package name */
    public a3.d f5891d0;

    /* renamed from: e0, reason: collision with root package name */
    public final g f5892e0;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f5893f0;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f5894g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f5895h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f5896i0;

    /* renamed from: j0, reason: collision with root package name */
    public b1 f5897j0;

    /* renamed from: k0, reason: collision with root package name */
    public final WeakReference f5898k0;

    public a(WeakReference weakReference) {
        g gVar = ((b) weakReference.get()).P;
        this.U = true;
        this.f5889b0 = new ArrayList();
        this.f5890c0 = true;
        this.f5891d0 = null;
        this.V = 0;
        this.W = 0;
        this.Y = true;
        this.X = org.maplibre.android.maps.renderer.a.WHEN_DIRTY;
        this.Z = false;
        this.f5892e0 = gVar;
        this.f5898k0 = weakReference;
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x01fd A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kb.a.a():void");
    }

    public final boolean b() {
        if (!this.S && this.T && this.V > 0 && this.W > 0) {
            if ((this.Y || this.X == org.maplibre.android.maps.renderer.a.CONTINUOUS) && !this.f5893f0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void c() {
        synchronized (this.f5892e0) {
            this.P = true;
            this.f5892e0.notifyAll();
            while (!this.Q && isAlive()) {
                try {
                    this.f5892e0.wait(100L);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    public final void d() {
        if (this.f5894g0) {
            b1 b1Var = this.f5897j0;
            EGLDisplay eGLDisplay = (EGLDisplay) b1Var.f8085d;
            if (eGLDisplay != null) {
                EGL10 egl10 = (EGL10) b1Var.f8084c;
                EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                egl10.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
            }
            if (((EGLContext) b1Var.f8087g) != null) {
                b bVar = (b) ((WeakReference) b1Var.f8083b).get();
                if (bVar != null) {
                    bVar.W.destroyContext((EGL10) b1Var.f8084c, (EGLDisplay) b1Var.f8085d, (EGLContext) b1Var.f8087g);
                }
                b1Var.f8087g = null;
            }
            EGLDisplay eGLDisplay2 = (EGLDisplay) b1Var.f8085d;
            if (eGLDisplay2 != null) {
                ((EGL10) b1Var.f8084c).eglTerminate(eGLDisplay2);
                b1Var.f8085d = null;
            }
            this.f5894g0 = false;
            this.f5892e0.notifyAll();
        }
    }

    public final void e() {
        if (this.f5895h0) {
            this.f5895h0 = false;
            this.f5897j0.g();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        g gVar = this.f5892e0;
        setName("RenderThread " + getId());
        try {
            a();
        } catch (InterruptedException unused) {
        } finally {
            gVar.m(this);
        }
    }
}
