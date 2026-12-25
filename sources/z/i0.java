package z;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.camera.core.ImageProcessingUtil;
import f0.q2;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class i0 implements f0.f1 {
    public b0 P;
    public volatile int Q;
    public volatile int R;
    public volatile boolean T;
    public volatile boolean U;
    public Executor V;
    public f0.q0 W;
    public ImageWriter X;

    /* renamed from: c0, reason: collision with root package name */
    public ByteBuffer f10483c0;

    /* renamed from: d0, reason: collision with root package name */
    public ByteBuffer f10484d0;

    /* renamed from: e0, reason: collision with root package name */
    public ByteBuffer f10485e0;

    /* renamed from: f0, reason: collision with root package name */
    public ByteBuffer f10486f0;

    /* renamed from: g0, reason: collision with root package name */
    public ByteBuffer f10487g0;

    /* renamed from: h0, reason: collision with root package name */
    public ByteBuffer f10488h0;
    public volatile int S = 1;
    public Rect Y = new Rect();
    public Rect Z = new Rect();

    /* renamed from: a0, reason: collision with root package name */
    public Matrix f10481a0 = new Matrix();

    /* renamed from: b0, reason: collision with root package name */
    public Matrix f10482b0 = new Matrix();

    /* renamed from: i0, reason: collision with root package name */
    public final Object f10489i0 = new Object();

    /* renamed from: j0, reason: collision with root package name */
    public boolean f10490j0 = true;

    public abstract x0 a(f0.g1 g1Var);

    public final q6.a b(final x0 x0Var) {
        int i10;
        Object obj;
        final Executor executor;
        final b0 b0Var;
        boolean z3;
        f0.q0 q0Var;
        ImageWriter imageWriter;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        ByteBuffer byteBuffer3;
        ByteBuffer byteBuffer4;
        ByteBuffer byteBuffer5;
        ByteBuffer byteBuffer6;
        m0 g5;
        m0 m0Var;
        boolean z10;
        final x0 x0Var2;
        if (this.T) {
            i10 = this.Q;
        } else {
            i10 = 0;
        }
        Object obj2 = this.f10489i0;
        synchronized (obj2) {
            try {
                try {
                    executor = this.V;
                    b0Var = this.P;
                    if (this.T && i10 != this.R) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        h(x0Var, i10);
                    }
                    try {
                        try {
                            if (!this.T) {
                                if (this.S == 3) {
                                }
                                q0Var = this.W;
                                imageWriter = this.X;
                                byteBuffer = this.f10483c0;
                                byteBuffer2 = this.f10484d0;
                                byteBuffer3 = this.f10485e0;
                                byteBuffer4 = this.f10486f0;
                                byteBuffer5 = this.f10487g0;
                                byteBuffer6 = this.f10488h0;
                            }
                            imageWriter = this.X;
                            byteBuffer = this.f10483c0;
                            byteBuffer2 = this.f10484d0;
                            byteBuffer3 = this.f10485e0;
                            byteBuffer4 = this.f10486f0;
                            byteBuffer5 = this.f10487g0;
                            byteBuffer6 = this.f10488h0;
                        } catch (Throwable th) {
                            th = th;
                            obj = obj2;
                            throw th;
                        }
                        q0Var = this.W;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = obj2;
                    }
                    e(x0Var);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
        if (b0Var != null && executor != null && this.f10490j0) {
            if (q0Var != null) {
                if (this.S == 2) {
                    g5 = ImageProcessingUtil.b(x0Var, q0Var, byteBuffer, i10, this.U);
                } else {
                    if (this.S == 1) {
                        if (this.U) {
                            ImageProcessingUtil.a(x0Var);
                        }
                        if (imageWriter != null && byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null) {
                            g5 = ImageProcessingUtil.f(x0Var, q0Var, imageWriter, byteBuffer2, byteBuffer3, byteBuffer4, i10);
                        }
                    }
                    m0Var = null;
                }
                m0Var = g5;
            } else {
                if (this.S == 3) {
                    if (this.U) {
                        ImageProcessingUtil.a(x0Var);
                    }
                    if (byteBuffer2 != null && byteBuffer3 != null && byteBuffer4 != null && byteBuffer5 != null && byteBuffer6 != null) {
                        g5 = ImageProcessingUtil.g(x0Var, byteBuffer2, byteBuffer3, byteBuffer4, byteBuffer5, byteBuffer6, i10);
                        m0Var = g5;
                    }
                }
                m0Var = null;
            }
            if (m0Var == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                x0Var2 = x0Var;
            } else {
                x0Var2 = m0Var;
            }
            final Rect rect = new Rect();
            final Matrix matrix = new Matrix();
            synchronized (this.f10489i0) {
                if (z3 && !z10) {
                    try {
                        g(x0Var.b(), x0Var.a(), x0Var2.b(), x0Var2.a());
                    } finally {
                    }
                }
                this.R = i10;
                rect.set(this.Z);
                matrix.set(this.f10482b0);
            }
            return f2.a.o(new z4.j() { // from class: z.g0
                @Override // z4.j
                public final Object b(final z4.i iVar) {
                    final i0 i0Var = i0.this;
                    final x0 x0Var3 = x0Var;
                    final Matrix matrix2 = matrix;
                    final x0 x0Var4 = x0Var2;
                    final Rect rect2 = rect;
                    final b0 b0Var2 = b0Var;
                    executor.execute(new Runnable() { // from class: z.h0
                        @Override // java.lang.Runnable
                        public final void run() {
                            int i11;
                            i0 i0Var2 = i0.this;
                            x0 x0Var5 = x0Var3;
                            Matrix matrix3 = matrix2;
                            x0 x0Var6 = x0Var4;
                            Rect rect3 = rect2;
                            b0 b0Var3 = b0Var2;
                            z4.i iVar2 = iVar;
                            if (i0Var2.f10490j0) {
                                q2 a10 = x0Var5.k().a();
                                long c10 = x0Var5.k().c();
                                if (i0Var2.T) {
                                    i11 = 0;
                                } else {
                                    i11 = i0Var2.Q;
                                }
                                h1 h1Var = new h1(x0Var6, null, new f(a10, c10, i11, matrix3, x0Var5.k().b()));
                                if (!rect3.isEmpty()) {
                                    Rect rect4 = new Rect(rect3);
                                    if (!rect4.intersect(0, 0, h1Var.U, h1Var.V)) {
                                        rect4.setEmpty();
                                    }
                                    synchronized (h1Var.S) {
                                    }
                                }
                                b0Var3.a(h1Var);
                                iVar2.a(null);
                                return;
                            }
                            iVar2.b(new c8.f("ImageAnalysis is detached", 9));
                        }
                    });
                    return "analyzeImage";
                }
            });
        }
        return new i0.k(1, new c8.f("No analyzer or executor currently set.", 9));
    }

    @Override // f0.f1
    public final void c(f0.g1 g1Var) {
        try {
            x0 a10 = a(g1Var);
            if (a10 != null) {
                f(a10);
            }
        } catch (IllegalStateException e) {
            f2.c.v("ImageAnalysisAnalyzer", "Failed to acquire image.", e);
        }
    }

    public abstract void d();

    public final void e(x0 x0Var) {
        if (this.S != 1 && this.S != 3) {
            if (this.S == 2 && this.f10483c0 == null) {
                this.f10483c0 = ByteBuffer.allocateDirect(x0Var.a() * x0Var.b() * 4);
                return;
            }
            return;
        }
        if (this.f10484d0 == null) {
            this.f10484d0 = ByteBuffer.allocateDirect(x0Var.a() * x0Var.b());
        }
        this.f10484d0.position(0);
        if (this.f10485e0 == null) {
            this.f10485e0 = ByteBuffer.allocateDirect((x0Var.a() * x0Var.b()) / 4);
        }
        this.f10485e0.position(0);
        if (this.f10486f0 == null) {
            this.f10486f0 = ByteBuffer.allocateDirect((x0Var.a() * x0Var.b()) / 4);
        }
        this.f10486f0.position(0);
        if (this.S == 3) {
            if (this.f10487g0 == null) {
                this.f10487g0 = ByteBuffer.allocateDirect(x0Var.a() * x0Var.b());
            }
            this.f10487g0.position(0);
            if (this.f10488h0 == null) {
                this.f10488h0 = ByteBuffer.allocateDirect((x0Var.a() * x0Var.b()) / 2);
            }
            this.f10488h0.position(0);
        }
    }

    public abstract void f(x0 x0Var);

    public final void g(int i10, int i11, int i12, int i13) {
        int i14 = this.Q;
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            RectF rectF = new RectF(0.0f, 0.0f, i10, i11);
            RectF rectF2 = g0.f.f3776a;
            Matrix.ScaleToFit scaleToFit = Matrix.ScaleToFit.FILL;
            matrix.setRectToRect(rectF, rectF2, scaleToFit);
            matrix.postRotate(i14);
            RectF rectF3 = new RectF(0.0f, 0.0f, i12, i13);
            Matrix matrix2 = new Matrix();
            matrix2.setRectToRect(rectF2, rectF3, scaleToFit);
            matrix.postConcat(matrix2);
        }
        RectF rectF4 = new RectF(this.Y);
        matrix.mapRect(rectF4);
        Rect rect = new Rect();
        rectF4.round(rect);
        this.Z = rect;
        this.f10482b0.setConcat(this.f10481a0, matrix);
    }

    public final void h(x0 x0Var, int i10) {
        boolean z3;
        int i11;
        f0.q0 q0Var = this.W;
        if (q0Var != null) {
            q0Var.l();
            int b10 = x0Var.b();
            int a10 = x0Var.a();
            int h6 = this.W.h();
            int x10 = this.W.x();
            if (i10 != 90 && i10 != 270) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                i11 = a10;
            } else {
                i11 = b10;
            }
            if (!z3) {
                b10 = a10;
            }
            this.W = new f0.q0(f2.b.c(i11, b10, h6, x10));
            if (this.S == 1) {
                ImageWriter imageWriter = this.X;
                if (imageWriter != null) {
                    imageWriter.close();
                }
                this.X = ImageWriter.newInstance(this.W.getSurface(), this.W.x());
            }
        }
    }

    public final void i(Matrix matrix) {
        synchronized (this.f10489i0) {
            this.f10481a0 = matrix;
            this.f10482b0 = new Matrix(this.f10481a0);
        }
    }

    public final void j(Rect rect) {
        synchronized (this.f10489i0) {
            this.Y = rect;
            this.Z = new Rect(this.Y);
        }
    }
}
