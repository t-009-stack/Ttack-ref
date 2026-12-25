package u0;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.PixelCopy;
import android.view.SurfaceView;
import android.view.View;
import android.widget.FrameLayout;
import com.oxprobabillity.hardtack.l0;
import f0.x0;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import z.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends k {
    public SurfaceView e;

    /* renamed from: f, reason: collision with root package name */
    public final q f8659f;

    public r(FrameLayout frameLayout, d dVar) {
        super(frameLayout, dVar);
        this.f8659f = new q(this);
    }

    @Override // u0.k
    public final View a() {
        return this.e;
    }

    @Override // u0.k
    public final Bitmap b() {
        SurfaceView surfaceView = this.e;
        if (surfaceView != null && surfaceView.getHolder().getSurface() != null && this.e.getHolder().getSurface().isValid()) {
            final Semaphore semaphore = new Semaphore(0);
            Bitmap createBitmap = Bitmap.createBitmap(this.e.getWidth(), this.e.getHeight(), Bitmap.Config.ARGB_8888);
            HandlerThread handlerThread = new HandlerThread("pixelCopyRequest Thread");
            handlerThread.start();
            PixelCopy.request(this.e, createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: u0.p
                @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                public final void onPixelCopyFinished(int i10) {
                    if (i10 == 0) {
                        f2.c.q("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() succeeded");
                    } else {
                        f2.c.u("SurfaceViewImpl", "PreviewView.SurfaceViewImplementation.getBitmap() failed with error " + i10);
                    }
                    semaphore.release();
                }
            }, new Handler(handlerThread.getLooper()));
            try {
                if (!semaphore.tryAcquire(1, 100L, TimeUnit.MILLISECONDS)) {
                    f2.c.u("SurfaceViewImpl", "Timed out while trying to acquire screenshot.");
                }
                return createBitmap;
            } catch (InterruptedException e) {
                f2.c.v("SurfaceViewImpl", "Interrupted while trying to acquire screenshot.", e);
                return createBitmap;
            } finally {
                handlerThread.quitSafely();
            }
        }
        return null;
    }

    @Override // u0.k
    public final void e(n1 n1Var, x0 x0Var) {
        SurfaceView surfaceView = this.e;
        boolean equals = Objects.equals(this.f8649a, n1Var.f10502b);
        if (surfaceView == null || !equals) {
            Size size = n1Var.f10502b;
            this.f8649a = size;
            size.getClass();
            FrameLayout frameLayout = this.f8650b;
            SurfaceView surfaceView2 = new SurfaceView(frameLayout.getContext());
            this.e = surfaceView2;
            surfaceView2.setLayoutParams(new FrameLayout.LayoutParams(this.f8649a.getWidth(), this.f8649a.getHeight()));
            frameLayout.removeAllViews();
            frameLayout.addView(this.e);
            this.e.getHolder().addCallback(this.f8659f);
        }
        Executor mainExecutor = this.e.getContext().getMainExecutor();
        t0.c cVar = new t0.c(1, x0Var);
        z4.m mVar = n1Var.f10509j.f10612c;
        if (mVar != null) {
            mVar.a(cVar, mainExecutor);
        }
        this.e.post(new l0(this, n1Var, x0Var, 10));
    }

    @Override // u0.k
    public final q6.a g() {
        return i0.k.R;
    }

    @Override // u0.k
    public final void c() {
    }

    @Override // u0.k
    public final void d() {
    }
}
