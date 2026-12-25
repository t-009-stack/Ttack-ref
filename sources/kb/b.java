package kb;

import android.content.Context;
import android.opengl.GLSurfaceView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends d {
    public final WeakReference U;
    public GLSurfaceView.EGLConfigChooser V;
    public GLSurfaceView.EGLContextFactory W;

    /* renamed from: a0, reason: collision with root package name */
    public GLSurfaceView.EGLWindowSurfaceFactory f5899a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f5900b0;

    public b(Context context) {
        super(context);
        this.U = new WeakReference(this);
    }

    public boolean getPreserveEGLContextOnPause() {
        return this.f5900b0;
    }

    public void setEGLConfigChooser(GLSurfaceView.EGLConfigChooser eGLConfigChooser) {
        if (this.R == null) {
            this.V = eGLConfigChooser;
            return;
        }
        throw new IllegalStateException("setRenderer has already been called for this instance.");
    }

    public void setEGLContextFactory(GLSurfaceView.EGLContextFactory eGLContextFactory) {
        if (this.R == null) {
            this.W = eGLContextFactory;
            return;
        }
        throw new IllegalStateException("setRenderer has already been called for this instance.");
    }

    public void setEGLWindowSurfaceFactory(GLSurfaceView.EGLWindowSurfaceFactory eGLWindowSurfaceFactory) {
        if (this.R == null) {
            this.f5899a0 = eGLWindowSurfaceFactory;
            return;
        }
        throw new IllegalStateException("setRenderer has already been called for this instance.");
    }

    public void setPreserveEGLContextOnPause(boolean z3) {
        this.f5900b0 = z3;
    }

    @Override // kb.d
    public void setRenderer(e eVar) {
        if (this.V != null) {
            if (this.W != null) {
                if (this.f5899a0 != null) {
                    super.setRenderer(eVar);
                    return;
                }
                throw new IllegalStateException("No eglWindowSurfaceFactory provided");
            }
            throw new IllegalStateException("No eglContextFactory provided");
        }
        throw new IllegalStateException("No eglConfigChooser provided");
    }
}
