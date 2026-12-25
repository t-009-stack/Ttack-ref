package y3;

import android.os.Handler;
import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 extends d9.t {

    /* renamed from: b0, reason: collision with root package name */
    public static final c8.o f9771b0 = z.c.I(g0.W);

    /* renamed from: c0, reason: collision with root package name */
    public static final h0.b f9772c0 = new h0.b(2);
    public final Choreographer R;
    public final Handler S;
    public boolean X;
    public boolean Y;

    /* renamed from: a0, reason: collision with root package name */
    public final k2.e f9773a0;
    public final Object T = new Object();
    public final d8.k U = new d8.k();
    public ArrayList V = new ArrayList();
    public ArrayList W = new ArrayList();
    public final o0 Z = new o0(this);

    public p0(Choreographer choreographer, Handler handler) {
        this.R = choreographer;
        this.S = handler;
        this.f9773a0 = new k2.e(choreographer, this);
    }

    public static final void M(p0 p0Var) {
        Object removeFirst;
        Runnable runnable;
        boolean z3;
        Object removeFirst2;
        do {
            synchronized (p0Var.T) {
                d8.k kVar = p0Var.U;
                if (kVar.isEmpty()) {
                    removeFirst = null;
                } else {
                    removeFirst = kVar.removeFirst();
                }
                runnable = (Runnable) removeFirst;
            }
            while (runnable != null) {
                runnable.run();
                synchronized (p0Var.T) {
                    d8.k kVar2 = p0Var.U;
                    if (kVar2.isEmpty()) {
                        removeFirst2 = null;
                    } else {
                        removeFirst2 = kVar2.removeFirst();
                    }
                    runnable = (Runnable) removeFirst2;
                }
            }
            synchronized (p0Var.T) {
                if (p0Var.U.isEmpty()) {
                    z3 = false;
                    p0Var.X = false;
                } else {
                    z3 = true;
                }
            }
        } while (z3);
    }

    @Override // d9.t
    public final void I(h8.h hVar, Runnable runnable) {
        synchronized (this.T) {
            this.U.addLast(runnable);
            if (!this.X) {
                this.X = true;
                this.S.post(this.Z);
                if (!this.Y) {
                    this.Y = true;
                    this.R.postFrameCallback(this.Z);
                }
            }
        }
    }
}
