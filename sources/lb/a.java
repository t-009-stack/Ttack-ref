package lb;

import android.view.TextureView;
import java.lang.ref.WeakReference;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import org.maplibre.android.log.Logger;
import org.maplibre.android.maps.renderer.egl.d;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f6293a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f6294b;

    /* renamed from: c, reason: collision with root package name */
    public EGL10 f6295c;

    /* renamed from: d, reason: collision with root package name */
    public EGLConfig f6296d;
    public EGLDisplay e = EGL10.EGL_NO_DISPLAY;

    /* renamed from: f, reason: collision with root package name */
    public EGLContext f6297f = EGL10.EGL_NO_CONTEXT;

    /* renamed from: g, reason: collision with root package name */
    public EGLSurface f6298g = EGL10.EGL_NO_SURFACE;

    public a(WeakReference weakReference, boolean z3) {
        this.f6293a = weakReference;
        this.f6294b = z3;
    }

    public final void a() {
        d();
        c();
        EGLDisplay eGLDisplay = this.e;
        EGLDisplay eGLDisplay2 = EGL10.EGL_NO_DISPLAY;
        if (eGLDisplay == eGLDisplay2) {
            return;
        }
        if (!this.f6295c.eglTerminate(eGLDisplay)) {
            Logger.w("Mbgl-TextureViewRenderThread", String.format("Could not terminate egl. Display %s", this.e));
        }
        this.e = eGLDisplay2;
    }

    public final boolean b() {
        d();
        TextureView textureView = (TextureView) this.f6293a.get();
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        if (textureView != null && textureView.getSurfaceTexture() != null) {
            this.f6298g = this.f6295c.eglCreateWindowSurface(this.e, this.f6296d, textureView.getSurfaceTexture(), new int[]{12344});
        } else {
            this.f6298g = eGLSurface;
        }
        EGLSurface eGLSurface2 = this.f6298g;
        if (eGLSurface2 != null && eGLSurface2 != eGLSurface) {
            if (!this.f6295c.eglMakeCurrent(this.e, eGLSurface2, eGLSurface2, this.f6297f)) {
                Logger.w("Mbgl-TextureViewRenderThread", "eglMakeCurrent: " + this.f6295c.eglGetError());
                return false;
            }
            return true;
        }
        if (this.f6295c.eglGetError() == 12299) {
            Logger.e("Mbgl-TextureViewRenderThread", "createWindowSurface returned EGL_BAD_NATIVE_WINDOW.");
        }
        return false;
    }

    public final void c() {
        EGLContext eGLContext = this.f6297f;
        EGLContext eGLContext2 = EGL10.EGL_NO_CONTEXT;
        if (eGLContext == eGLContext2) {
            return;
        }
        if (!this.f6295c.eglDestroyContext(this.e, eGLContext)) {
            Logger.w("Mbgl-TextureViewRenderThread", String.format("Could not destroy egl context. Display %s, Context %s", this.e, this.f6297f));
        }
        this.f6297f = eGLContext2;
    }

    public final void d() {
        EGLSurface eGLSurface = this.f6298g;
        EGLSurface eGLSurface2 = EGL10.EGL_NO_SURFACE;
        if (eGLSurface == eGLSurface2) {
            return;
        }
        if (!this.f6295c.eglDestroySurface(this.e, eGLSurface)) {
            Logger.w("Mbgl-TextureViewRenderThread", String.format("Could not destroy egl surface. Display %s, Surface %s", this.e, this.f6298g));
        }
        this.f6298g = eGLSurface2;
    }

    public final void e() {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        this.f6295c = egl10;
        EGLDisplay eGLDisplay = this.e;
        EGLDisplay eGLDisplay2 = EGL10.EGL_NO_DISPLAY;
        if (eGLDisplay == eGLDisplay2) {
            EGLDisplay eglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            this.e = eglGetDisplay;
            if (eglGetDisplay != eGLDisplay2) {
                if (!this.f6295c.eglInitialize(eglGetDisplay, new int[2])) {
                    throw new RuntimeException("eglInitialize failed");
                }
            } else {
                throw new RuntimeException("eglGetDisplay failed");
            }
        }
        WeakReference weakReference = this.f6293a;
        EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
        if (weakReference == null) {
            this.f6296d = null;
            this.f6297f = eGLContext;
        } else if (this.f6297f == eGLContext) {
            EGLConfig chooseConfig = new d(this.f6294b).chooseConfig(this.f6295c, this.e);
            this.f6296d = chooseConfig;
            this.f6297f = this.f6295c.eglCreateContext(this.e, chooseConfig, eGLContext, new int[]{12440, 2, 12344});
        }
        if (this.f6297f != eGLContext) {
        } else {
            throw new RuntimeException("createContext");
        }
    }
}
