package o0;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.oxprobabillity.hardtack.l0;
import e0.h;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import n0.l;
import n0.m;
import p0.i;
import z.n1;
import z.v;
import z.w;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e implements m, SurfaceTexture.OnFrameAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public final c f6935a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f6936b;

    /* renamed from: c, reason: collision with root package name */
    public final h0.e f6937c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f6938d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6939f;

    /* renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f6940g;

    /* renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f6941h;

    /* renamed from: i, reason: collision with root package name */
    public SurfaceTexture f6942i;

    /* renamed from: j, reason: collision with root package name */
    public SurfaceTexture f6943j;

    public e(w wVar, v vVar, v vVar2) {
        Map map = Collections.EMPTY_MAP;
        this.e = 0;
        this.f6939f = false;
        this.f6940g = new AtomicBoolean(false);
        this.f6941h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.f6936b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.f6938d = handler;
        this.f6937c = new h0.e(handler);
        this.f6935a = new c(vVar, vVar2);
        try {
            try {
                f2.a.o(new h(this, wVar)).get();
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
        if (this.f6940g.getAndSet(true)) {
            return;
        }
        e(new a3.a(21, this), new s.f(0));
    }

    @Override // n0.m
    public final void b(n1 n1Var) {
        if (this.f6940g.get()) {
            n1Var.c();
        } else {
            e(new a3.d(17, this, n1Var), new n0.b(n1Var, 0));
        }
    }

    @Override // n0.m
    public final void c(l lVar) {
        if (this.f6940g.get()) {
            lVar.close();
            return;
        }
        a3.d dVar = new a3.d(18, this, lVar);
        Objects.requireNonNull(lVar);
        e(dVar, new a3.a(17, lVar));
    }

    public final void d() {
        if (this.f6939f && this.e == 0) {
            LinkedHashMap linkedHashMap = this.f6941h;
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((l) it.next()).close();
            }
            linkedHashMap.clear();
            c cVar = this.f6935a;
            if (((AtomicBoolean) cVar.R).getAndSet(false)) {
                i.c((Thread) cVar.T);
                cVar.o();
            }
            cVar.f6928c0 = -1;
            cVar.f6929d0 = -1;
            this.f6936b.quit();
        }
    }

    public final void e(Runnable runnable, Runnable runnable2) {
        try {
            this.f6937c.execute(new l0(this, runnable2, runnable, 8));
        } catch (RejectedExecutionException e) {
            f2.c.U("DualSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (!this.f6940g.get() && (surfaceTexture2 = this.f6942i) != null && this.f6943j != null) {
            surfaceTexture2.updateTexImage();
            this.f6943j.updateTexImage();
            for (Map.Entry entry : this.f6941h.entrySet()) {
                Surface surface = (Surface) entry.getValue();
                l lVar = (l) entry.getKey();
                if (lVar.R == 34) {
                    try {
                        this.f6935a.u(surfaceTexture.getTimestamp(), surface, lVar, this.f6942i, this.f6943j);
                    } catch (RuntimeException e) {
                        f2.c.v("DualSurfaceProcessor", "Failed to render with OpenGL.", e);
                    }
                }
            }
        }
    }
}
