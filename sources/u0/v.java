package u0;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import b.y;
import f0.x0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import z.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends k {
    public TextureView e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f8660f;

    /* renamed from: g, reason: collision with root package name */
    public z4.l f8661g;

    /* renamed from: h, reason: collision with root package name */
    public n1 f8662h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f8663i;

    /* renamed from: j, reason: collision with root package name */
    public SurfaceTexture f8664j;

    /* renamed from: k, reason: collision with root package name */
    public AtomicReference f8665k;

    /* renamed from: l, reason: collision with root package name */
    public x0 f8666l;

    @Override // u0.k
    public final View a() {
        return this.e;
    }

    @Override // u0.k
    public final Bitmap b() {
        TextureView textureView = this.e;
        if (textureView != null && textureView.isAvailable()) {
            return this.e.getBitmap();
        }
        return null;
    }

    @Override // u0.k
    public final void c() {
        if (this.f8663i && this.f8664j != null) {
            SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
            SurfaceTexture surfaceTexture2 = this.f8664j;
            if (surfaceTexture != surfaceTexture2) {
                this.e.setSurfaceTexture(surfaceTexture2);
                this.f8664j = null;
                this.f8663i = false;
            }
        }
    }

    @Override // u0.k
    public final void d() {
        this.f8663i = true;
    }

    @Override // u0.k
    public final void e(n1 n1Var, x0 x0Var) {
        x0 x0Var2;
        Size size = n1Var.f10502b;
        this.f8649a = size;
        size.getClass();
        FrameLayout frameLayout = this.f8650b;
        TextureView textureView = new TextureView(frameLayout.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(this.f8649a.getWidth(), this.f8649a.getHeight()));
        this.e.setSurfaceTextureListener(new u(this));
        frameLayout.removeAllViews();
        frameLayout.addView(this.e);
        n1 n1Var2 = this.f8662h;
        if (n1Var2 != null && n1Var2.c() && (x0Var2 = this.f8666l) != null) {
            x0Var2.c();
            this.f8666l = null;
        }
        this.f8662h = n1Var;
        this.f8666l = x0Var;
        Executor mainExecutor = this.e.getContext().getMainExecutor();
        s sVar = new s(0, this, n1Var);
        z4.m mVar = n1Var.f10509j.f10612c;
        if (mVar != null) {
            mVar.a(sVar, mainExecutor);
        }
        h();
    }

    @Override // u0.k
    public final q6.a g() {
        return f2.a.o(new y(13, this));
    }

    public final void h() {
        SurfaceTexture surfaceTexture;
        Size size = this.f8649a;
        if (size != null && (surfaceTexture = this.f8660f) != null && this.f8662h != null) {
            surfaceTexture.setDefaultBufferSize(size.getWidth(), this.f8649a.getHeight());
            final Surface surface = new Surface(this.f8660f);
            final n1 n1Var = this.f8662h;
            final z4.l o10 = f2.a.o(new e0.h(8, this, surface));
            this.f8661g = o10;
            o10.Q.a(new Runnable() { // from class: u0.t
                @Override // java.lang.Runnable
                public final void run() {
                    f2.c.q("TextureViewImpl", "Safe to release surface.");
                    v vVar = v.this;
                    x0 x0Var = vVar.f8666l;
                    if (x0Var != null) {
                        x0Var.c();
                        vVar.f8666l = null;
                    }
                    surface.release();
                    if (vVar.f8661g == o10) {
                        vVar.f8661g = null;
                    }
                    if (vVar.f8662h == n1Var) {
                        vVar.f8662h = null;
                    }
                }
            }, this.e.getContext().getMainExecutor());
            this.f8652d = true;
            f();
        }
    }
}
