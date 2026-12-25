package n0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import b1.i2;
import c8.p;
import com.oxprobabillity.hardtack.l0;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import z.n1;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements m, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public final i2 f6679a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f6680b;

    /* renamed from: c, reason: collision with root package name */
    public final h0.e f6681c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f6682d;
    public final AtomicBoolean e;

    /* renamed from: f, reason: collision with root package name */
    public final float[] f6683f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f6684g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f6685h;

    /* renamed from: i, reason: collision with root package name */
    public int f6686i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f6687j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f6688k;

    public d(w wVar) {
        Map map = Collections.EMPTY_MAP;
        this.e = new AtomicBoolean(false);
        this.f6683f = new float[16];
        this.f6684g = new float[16];
        this.f6685h = new LinkedHashMap();
        this.f6686i = 0;
        this.f6687j = false;
        this.f6688k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f6680b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f6682d = handler;
        this.f6681c = new h0.e(handler);
        this.f6679a = new i2();
        try {
            try {
                f2.a.o(new e0.h(this, wVar)).get();
            } catch (InterruptedException | ExecutionException e) {
                e = e;
                e = e instanceof ExecutionException ? e.getCause() : e;
                if (e instanceof RuntimeException) {
                    throw ((RuntimeException) e);
                }
                throw new IllegalStateException("Failed to create DefaultSurfaceProcessor", e);
            }
        } catch (RuntimeException e10) {
            a();
            throw e10;
        }
    }

    @Override // n0.m
    public final void a() {
        if (this.e.getAndSet(true)) {
            return;
        }
        e(new a3.a(18, this), new s.f(0));
    }

    @Override // n0.m
    public final void b(n1 n1Var) {
        if (this.e.get()) {
            n1Var.c();
        } else {
            e(new a3.d(15, this, n1Var), new b(n1Var, 0));
        }
    }

    @Override // n0.m
    public final void c(l lVar) {
        if (this.e.get()) {
            lVar.close();
            return;
        }
        a3.d dVar = new a3.d(14, this, lVar);
        Objects.requireNonNull(lVar);
        e(dVar, new a3.a(17, lVar));
    }

    public final void d() {
        if (this.f6687j && this.f6686i == 0) {
            LinkedHashMap linkedHashMap = this.f6685h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((l) it.next()).close();
            }
            ArrayList arrayList = this.f6688k;
            if (arrayList.size() <= 0) {
                linkedHashMap.clear();
                i2 i2Var = this.f6679a;
                if (((AtomicBoolean) i2Var.R).getAndSet(false)) {
                    p0.i.c((Thread) i2Var.T);
                    i2Var.o();
                }
                this.f6680b.quit();
                return;
            }
            ((a) arrayList.get(0)).getClass();
            new Exception("Failed to snapshot: DefaultSurfaceProcessor is released.");
            throw null;
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.f6681c.execute(new l0(this, runnable2, runnable, 4));
        } catch (RejectedExecutionException e) {
            f2.c.U("DefaultSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void f(Exception exc) {
        ArrayList arrayList = this.f6688k;
        if (arrayList.size() <= 0) {
            arrayList.clear();
        } else {
            ((a) arrayList.get(0)).getClass();
            throw null;
        }
    }

    public final Bitmap g(Size size, float[] fArr, int i10) {
        boolean z3;
        float[] fArr2 = (float[]) fArr.clone();
        f2.h.g0(fArr2, i10);
        f2.h.h0(fArr2);
        Size g5 = g0.f.g(size, i10);
        i2 i2Var = this.f6679a;
        i2Var.getClass();
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(g5.getHeight() * g5.getWidth() * 4);
        if (allocateDirect.capacity() == g5.getHeight() * g5.getWidth() * 4) {
            z3 = true;
        } else {
            z3 = false;
        }
        f2.c.d("ByteBuffer capacity is not equal to width * height * 4.", z3);
        f2.c.d("ByteBuffer is not direct.", allocateDirect.isDirect());
        int[] iArr = p0.i.f7526a;
        int[] iArr2 = new int[1];
        GLES20.glGenTextures(1, iArr2, 0);
        p0.i.b("glGenTextures");
        int i11 = iArr2[0];
        GLES20.glActiveTexture(33985);
        p0.i.b("glActiveTexture");
        GLES20.glBindTexture(3553, i11);
        p0.i.b("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, g5.getWidth(), g5.getHeight(), 0, 6407, 5121, null);
        p0.i.b("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int[] iArr3 = new int[1];
        GLES20.glGenFramebuffers(1, iArr3, 0);
        p0.i.b("glGenFramebuffers");
        int i12 = iArr3[0];
        GLES20.glBindFramebuffer(36160, i12);
        p0.i.b("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i11, 0);
        p0.i.b("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        p0.i.b("glActiveTexture");
        GLES20.glBindTexture(36197, i2Var.Q);
        p0.i.b("glBindTexture");
        i2Var.Y = null;
        GLES20.glViewport(0, 0, g5.getWidth(), g5.getHeight());
        GLES20.glScissor(0, 0, g5.getWidth(), g5.getHeight());
        p0.g gVar = (p0.g) i2Var.f619a0;
        gVar.getClass();
        if (gVar instanceof p0.h) {
            GLES20.glUniformMatrix4fv(((p0.h) gVar).f7524f, 1, false, fArr2, 0);
            p0.i.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        p0.i.b("glDrawArrays");
        GLES20.glReadPixels(0, 0, g5.getWidth(), g5.getHeight(), 6408, 5121, allocateDirect);
        p0.i.b("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteTextures(1, new int[]{i11}, 0);
        p0.i.b("glDeleteTextures");
        GLES20.glDeleteFramebuffers(1, new int[]{i12}, 0);
        p0.i.b("glDeleteFramebuffers");
        int i13 = i2Var.Q;
        GLES20.glActiveTexture(33984);
        p0.i.b("glActiveTexture");
        GLES20.glBindTexture(36197, i13);
        p0.i.b("glBindTexture");
        Bitmap createBitmap = Bitmap.createBitmap(g5.getWidth(), g5.getHeight(), Bitmap.Config.ARGB_8888);
        allocateDirect.rewind();
        ImageProcessingUtil.c(createBitmap, allocateDirect, g5.getWidth() * 4);
        return createBitmap;
    }

    public final void h(p pVar) {
        ArrayList arrayList = this.f6688k;
        if (arrayList.isEmpty()) {
            return;
        }
        if (pVar == null) {
            f(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = arrayList.iterator();
                if (!it.hasNext()) {
                    byteArrayOutputStream.close();
                    return;
                }
                ((a) it.next()).getClass();
                Bitmap g5 = g((Size) pVar.Q, (float[]) pVar.R, 0);
                byteArrayOutputStream.reset();
                g5.compress(Bitmap.CompressFormat.JPEG, 0, byteArrayOutputStream);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                Surface surface = (Surface) pVar.P;
                Objects.requireNonNull(byteArray);
                ImageProcessingUtil.h(byteArray, surface);
                throw null;
            } finally {
            }
        } catch (IOException e) {
            f(e);
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        boolean z3;
        if (!this.e.get()) {
            surfaceTexture.updateTexImage();
            float[] fArr = this.f6683f;
            surfaceTexture.getTransformMatrix(fArr);
            p pVar = null;
            for (Map.Entry entry : this.f6685h.entrySet()) {
                Surface surface = (Surface) entry.getValue();
                l lVar = (l) entry.getKey();
                float[] fArr2 = lVar.T;
                float[] fArr3 = this.f6684g;
                Matrix.multiplyMM(fArr3, 0, fArr, 0, fArr2, 0);
                int i10 = lVar.R;
                if (i10 == 34) {
                    try {
                        this.f6679a.s(surfaceTexture.getTimestamp(), fArr3, surface);
                    } catch (RuntimeException e) {
                        f2.c.v("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e);
                    }
                } else {
                    boolean z10 = false;
                    if (i10 == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    f2.c.m("Unsupported format: " + i10, z3);
                    if (pVar == null) {
                        z10 = true;
                    }
                    f2.c.m("Only one JPEG output is supported.", z10);
                    pVar = new p(surface, lVar.S, (float[]) fArr3.clone());
                }
            }
            try {
                h(pVar);
            } catch (RuntimeException e10) {
                f(e10);
            }
        }
    }
}
