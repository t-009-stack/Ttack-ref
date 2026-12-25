package n0;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import b.y;
import f0.c0;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements Closeable {
    public final Surface Q;
    public final int R;
    public final Size S;
    public final float[] T;
    public final float[] U;
    public k5.a V;
    public Executor W;
    public final z4.l Z;

    /* renamed from: a0, reason: collision with root package name */
    public z4.i f6707a0;
    public final Object P = new Object();
    public boolean X = false;
    public boolean Y = false;

    public l(Surface surface, int i10, Size size, z.g gVar, z.g gVar2) {
        float[] fArr = new float[16];
        this.T = fArr;
        float[] fArr2 = new float[16];
        this.U = fArr2;
        this.Q = surface;
        this.R = i10;
        this.S = size;
        c(fArr, new float[16], gVar);
        c(fArr2, new float[16], gVar2);
        this.Z = f2.a.o(new y(6, this));
    }

    public static void c(float[] fArr, float[] fArr2, z.g gVar) {
        Matrix.setIdentityM(fArr, 0);
        if (gVar == null) {
            return;
        }
        Size size = gVar.f10473a;
        boolean z3 = gVar.e;
        int i10 = gVar.f10476d;
        f2.h.h0(fArr);
        f2.h.g0(fArr, i10);
        if (z3) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        android.graphics.Matrix a10 = g0.f.a(g0.f.h(size), g0.f.h(g0.f.g(size, i10)), i10, z3);
        RectF rectF = new RectF(gVar.f10474b);
        a10.mapRect(rectF);
        float width = rectF.left / r7.getWidth();
        float height = ((r7.getHeight() - rectF.height()) - rectF.top) / r7.getHeight();
        float width2 = rectF.width() / r7.getWidth();
        float height2 = rectF.height() / r7.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, width2, height2, 1.0f);
        c0 c0Var = gVar.f10475c;
        Matrix.setIdentityM(fArr2, 0);
        f2.h.h0(fArr2);
        if (c0Var != null) {
            f2.c.m("Camera has no transform.", c0Var.l());
            f2.h.g0(fArr2, c0Var.b().e());
            if (c0Var.i()) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.P) {
            try {
                if (!this.Y) {
                    this.Y = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6707a0.a(null);
    }

    public final Surface e(h0.e eVar, k5.a aVar) {
        boolean z3;
        synchronized (this.P) {
            this.W = eVar;
            this.V = aVar;
            z3 = this.X;
        }
        if (z3) {
            g();
        }
        return this.Q;
    }

    public final void g() {
        Executor executor;
        k5.a aVar;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.P) {
            try {
                if (this.W != null && (aVar = this.V) != null) {
                    if (!this.Y) {
                        atomicReference.set(aVar);
                        executor = this.W;
                        this.X = false;
                    }
                    executor = null;
                }
                this.X = true;
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new a3.d(16, this, atomicReference));
            } catch (RejectedExecutionException e) {
                f2.c.r("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e);
            }
        }
    }
}
