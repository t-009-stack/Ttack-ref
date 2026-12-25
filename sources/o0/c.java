package o0;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import b1.i2;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import n0.l;
import p0.g;
import p0.h;
import p0.i;
import z.v;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends i2 {

    /* renamed from: c0, reason: collision with root package name */
    public int f6928c0 = -1;

    /* renamed from: d0, reason: collision with root package name */
    public int f6929d0 = -1;

    /* renamed from: e0, reason: collision with root package name */
    public final v f6930e0;

    /* renamed from: f0, reason: collision with root package name */
    public final v f6931f0;

    public c(v vVar, v vVar2) {
        this.f6930e0 = vVar;
        this.f6931f0 = vVar2;
    }

    @Override // b1.i2
    public final p0.a i(w wVar) {
        Map map = Collections.EMPTY_MAP;
        p0.a i10 = super.i(wVar);
        this.f6928c0 = i.h();
        this.f6929d0 = i.h();
        return i10;
    }

    public final void u(long j7, Surface surface, l lVar, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
        i.d((AtomicBoolean) this.R, true);
        i.c((Thread) this.T);
        HashMap hashMap = (HashMap) this.S;
        f2.c.m("The surface is not registered.", hashMap.containsKey(surface));
        p0.c cVar = (p0.c) hashMap.get(surface);
        Objects.requireNonNull(cVar);
        if (cVar == i.f7534j) {
            cVar = b(surface);
            if (cVar != null) {
                hashMap.put(surface, cVar);
            } else {
                return;
            }
        }
        p0.c cVar2 = cVar;
        EGLSurface eGLSurface = cVar2.f7516a;
        if (surface != ((Surface) this.Y)) {
            k(eGLSurface);
            this.Y = surface;
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        v(cVar2, lVar, surfaceTexture, this.f6930e0, this.f6928c0, true);
        v(cVar2, lVar, surfaceTexture2, this.f6931f0, this.f6929d0, false);
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.U, eGLSurface, j7);
        if (!EGL14.eglSwapBuffers((EGLDisplay) this.U, eGLSurface)) {
            f2.c.T("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
            p(surface, false);
        }
    }

    public final void v(p0.c cVar, l lVar, SurfaceTexture surfaceTexture, v vVar, int i10, boolean z3) {
        float[] fArr;
        t(i10);
        int i11 = cVar.f7517b;
        int i12 = cVar.f7518c;
        GLES20.glViewport(0, 0, i11, i12);
        GLES20.glScissor(0, 0, i11, i12);
        float[] fArr2 = new float[16];
        surfaceTexture.getTransformMatrix(fArr2);
        float[] fArr3 = new float[16];
        if (z3) {
            fArr = lVar.T;
        } else {
            fArr = lVar.U;
        }
        Matrix.multiplyMM(fArr3, 0, fArr2, 0, fArr, 0);
        g gVar = (g) this.f619a0;
        gVar.getClass();
        if (gVar instanceof h) {
            GLES20.glUniformMatrix4fv(((h) gVar).f7524f, 1, false, fArr3, 0);
            i.b("glUniformMatrix4fv");
        }
        k5.b bVar = (k5.b) vVar.R;
        Object obj = bVar.f5874a;
        Object obj2 = bVar.f5875b;
        Size size = new Size((int) (((Float) bVar.f5874a).floatValue() * i11), (int) (((Float) obj2).floatValue() * i12));
        Size size2 = new Size(i11, i12);
        float[] fArr4 = new float[16];
        Matrix.setIdentityM(fArr4, 0);
        float[] fArr5 = new float[16];
        Matrix.setIdentityM(fArr5, 0);
        float[] fArr6 = new float[16];
        Matrix.setIdentityM(fArr6, 0);
        Matrix.scaleM(fArr4, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        k5.b bVar2 = (k5.b) vVar.Q;
        if (((Float) obj).floatValue() != 0.0f || ((Float) obj2).floatValue() != 0.0f) {
            Matrix.translateM(fArr5, 0, ((Float) bVar2.f5874a).floatValue() / ((Float) obj).floatValue(), ((Float) bVar2.f5875b).floatValue() / ((Float) obj2).floatValue(), 0.0f);
        }
        Matrix.multiplyMM(fArr6, 0, fArr4, 0, fArr5, 0);
        GLES20.glUniformMatrix4fv(gVar.f7521b, 1, false, fArr6, 0);
        i.b("glUniformMatrix4fv");
        GLES20.glUniform1f(gVar.f7522c, 1.0f);
        i.b("glUniform1f");
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        i.b("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
