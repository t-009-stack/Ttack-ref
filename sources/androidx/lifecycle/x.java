package androidx.lifecycle;

import android.os.Handler;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.github.luben.zstd.BuildConfig;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.logging.Level;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ x(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004a, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004b, code lost:
    
        r4.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0051, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        f2.c.v("SequentialExecutor", "Exception while executing runnable " + r4, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0041, code lost:
    
        if (r1 == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.Q     // Catch: java.lang.Throwable -> L4f
            h0.k r2 = (h0.k) r2     // Catch: java.lang.Throwable -> L4f
            java.util.ArrayDeque r2 = r2.P     // Catch: java.lang.Throwable -> L4f
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L4f
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.Q     // Catch: java.lang.Throwable -> L20
            h0.k r0 = (h0.k) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.S     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
        L18:
            java.lang.Thread r10 = java.lang.Thread.currentThread()
            r10.interrupt()
            goto L44
        L20:
            r10 = move-exception
            goto L69
        L22:
            long r6 = r0.T     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.T = r6     // Catch: java.lang.Throwable -> L20
            r0.S = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.Q     // Catch: java.lang.Throwable -> L20
            h0.k r4 = (h0.k) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.P     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L45
            java.lang.Object r10 = r10.Q     // Catch: java.lang.Throwable -> L20
            h0.k r10 = (h0.k) r10     // Catch: java.lang.Throwable -> L20
            r10.S = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L44
            goto L18
        L44:
            return
        L45:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L4f
            r1 = r1 | r2
            r4.run()     // Catch: java.lang.Throwable -> L4f java.lang.RuntimeException -> L51
            goto L2
        L4f:
            r10 = move-exception
            goto L6b
        L51:
            r2 = move-exception
            java.lang.String r3 = "SequentialExecutor"
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L4f
            r5.<init>()     // Catch: java.lang.Throwable -> L4f
            java.lang.String r6 = "Exception while executing runnable "
            r5.append(r6)     // Catch: java.lang.Throwable -> L4f
            r5.append(r4)     // Catch: java.lang.Throwable -> L4f
            java.lang.String r4 = r5.toString()     // Catch: java.lang.Throwable -> L4f
            f2.c.v(r3, r4, r2)     // Catch: java.lang.Throwable -> L4f
            goto L2
        L69:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r10     // Catch: java.lang.Throwable -> L4f
        L6b:
            if (r1 == 0) goto L74
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
        L74:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.x.a():void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        m.i iVar;
        x9.a c10;
        long j7;
        boolean z3 = false;
        switch (this.P) {
            case 0:
                synchronized (((z) this.Q).f509a) {
                    obj = ((z) this.Q).f513f;
                    ((z) this.Q).f513f = z.f508k;
                }
                ((z) this.Q).h(obj);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                a8.u0 u0Var = (a8.u0) this.Q;
                if (((h0.d) u0Var.S).P.getAndSet(null) != null) {
                    ((Handler) u0Var.R).removeCallbacks((h0.d) u0Var.S);
                    return;
                }
                return;
            case Logger.VERBOSE /* 2 */:
                ((Runnable) this.Q).run();
                return;
            case Logger.DEBUG /* 3 */:
                try {
                    a();
                    return;
                } catch (Error e) {
                    synchronized (((h0.k) this.Q).P) {
                        ((h0.k) this.Q).S = 1;
                        throw e;
                    }
                }
            case Logger.INFO /* 4 */:
                ((q6.a) this.Q).cancel(true);
                return;
            case 5:
                i0.m mVar = (i0.m) this.Q;
                mVar.Q = null;
                mVar.P = null;
                return;
            case 6:
                m.a0 a0Var = (m.a0) this.Q;
                a0Var.f6311e0 = null;
                a0Var.drawableStateChanged();
                return;
            case 7:
                ActionMenuView actionMenuView = ((Toolbar) this.Q).P;
                if (actionMenuView != null && (iVar = actionMenuView.f341k0) != null) {
                    iVar.j();
                    return;
                }
                return;
            case 8:
                q5.d dVar = (q5.d) this.Q;
                m.a0 a0Var2 = dVar.R;
                q5.a aVar = dVar.P;
                if (dVar.f7694d0) {
                    if (dVar.f7692b0) {
                        dVar.f7692b0 = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.e = currentAnimationTimeMillis;
                        aVar.f7687g = -1L;
                        aVar.f7686f = currentAnimationTimeMillis;
                        aVar.f7688h = 0.5f;
                    }
                    if ((aVar.f7687g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.f7687g + aVar.f7689i) || !dVar.e()) {
                        dVar.f7694d0 = false;
                        return;
                    }
                    if (dVar.f7693c0) {
                        dVar.f7693c0 = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        a0Var2.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (aVar.f7686f != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a10 = aVar.a(currentAnimationTimeMillis2);
                        long j9 = currentAnimationTimeMillis2 - aVar.f7686f;
                        aVar.f7686f = currentAnimationTimeMillis2;
                        dVar.f7696f0.scrollListBy((int) (((float) j9) * ((a10 * 4.0f) + ((-4.0f) * a10 * a10)) * aVar.f7685d));
                        WeakHashMap weakHashMap = l5.w.f6235a;
                        a0Var2.postOnAnimation(this);
                        return;
                    }
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                return;
            case j1.d.f4947d /* 9 */:
                break;
            default:
                y3.t tVar = (y3.t) this.Q;
                tVar.removeCallbacks(this);
                MotionEvent motionEvent = tVar.f9807j1;
                if (motionEvent != null) {
                    if (motionEvent.getToolType(0) == 3) {
                        z3 = true;
                    }
                    int actionMasked = motionEvent.getActionMasked();
                    if (z3) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i10 = 7;
                    if (actionMasked != 7 && actionMasked != 9) {
                        i10 = 2;
                    }
                    y3.t tVar2 = (y3.t) this.Q;
                    tVar2.F(motionEvent, i10, tVar2.f9809k1, false);
                    return;
                }
                return;
        }
        while (true) {
            x9.c cVar = (x9.c) this.Q;
            synchronized (cVar) {
                c10 = cVar.c();
            }
            if (c10 == null) {
                return;
            }
            x9.b bVar = c10.f9522c;
            s8.j.c(bVar);
            x9.c cVar2 = (x9.c) this.Q;
            boolean isLoggable = x9.c.f9530i.isLoggable(Level.FINE);
            if (isLoggable) {
                j7 = System.nanoTime();
                f2.f.e(c10, bVar, "starting");
            } else {
                j7 = -1;
            }
            try {
                x9.c.a(cVar2, c10);
                if (isLoggable) {
                    f2.f.e(c10, bVar, "finished run in ".concat(f2.f.l(System.nanoTime() - j7)));
                }
            } catch (Throwable th) {
                try {
                    ((ThreadPoolExecutor) cVar2.f9531a.Q).execute(this);
                    throw th;
                } catch (Throwable th2) {
                    if (isLoggable) {
                        f2.f.e(c10, bVar, "failed a run in ".concat(f2.f.l(System.nanoTime() - j7)));
                    }
                    throw th2;
                }
            }
        }
    }
}
