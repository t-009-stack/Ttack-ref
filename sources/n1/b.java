package n1;

import android.os.Trace;
import android.view.Choreographer;
import android.view.View;
import com.oxprobabillity.hardtack.q3;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements c1, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {
    public static long W;
    public final View P;
    public boolean R;
    public boolean U;
    public long V;
    public final PriorityQueue Q = new PriorityQueue(11, new q3(5));
    public final Choreographer S = Choreographer.getInstance();
    public final a T = new Object();

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        if (r0 >= 30.0f) goto L11;
     */
    /* JADX WARN: Type inference failed for: r0v2, types: [n1.a, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public b(android.view.View r5) {
        /*
            r4 = this;
            r4.<init>()
            r4.P = r5
            java.util.PriorityQueue r0 = new java.util.PriorityQueue
            com.oxprobabillity.hardtack.q3 r1 = new com.oxprobabillity.hardtack.q3
            r2 = 5
            r1.<init>(r2)
            r2 = 11
            r0.<init>(r2, r1)
            r4.Q = r0
            android.view.Choreographer r0 = android.view.Choreographer.getInstance()
            r4.S = r0
            n1.a r0 = new n1.a
            r0.<init>()
            r4.T = r0
            long r0 = n1.b.W
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L4a
            android.view.Display r0 = r5.getDisplay()
            boolean r1 = r5.isInEditMode()
            if (r1 != 0) goto L40
            if (r0 == 0) goto L40
            float r0 = r0.getRefreshRate()
            r1 = 1106247680(0x41f00000, float:30.0)
            int r1 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r1 < 0) goto L40
            goto L42
        L40:
            r0 = 1114636288(0x42700000, float:60.0)
        L42:
            r1 = 1000000000(0x3b9aca00, float:0.0047237873)
            float r1 = (float) r1
            float r1 = r1 / r0
            long r0 = (long) r1
            n1.b.W = r0
        L4a:
            r5.addOnAttachStateChangeListener(r4)
            boolean r5 = r5.isAttachedToWindow()
            if (r5 == 0) goto L56
            r5 = 1
            r4.U = r5
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.b.<init>(android.view.View):void");
    }

    @Override // n1.c1
    public void a(b1 b1Var) {
        this.Q.add(new f1(1, b1Var));
        if (!this.R) {
            this.R = true;
            this.P.post(this);
        }
    }

    public final boolean b() {
        a aVar = this.T;
        long a10 = aVar.a();
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", a10);
        boolean z3 = true;
        if (a10 > 0) {
            PriorityQueue priorityQueue = this.Q;
            Object peek = priorityQueue.peek();
            s8.j.c(peek);
            if (!((f1) peek).f6740b.c(aVar)) {
                priorityQueue.poll();
                z3 = false;
            }
            aVar.f6708a = false;
        }
        return z3;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j7) {
        if (this.U) {
            this.V = j7;
            this.P.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.U = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.U = false;
        this.P.removeCallbacks(this);
        this.S.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        PriorityQueue priorityQueue = this.Q;
        if (!priorityQueue.isEmpty() && this.R && this.U) {
            View view = this.P;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                if (System.nanoTime() > (2 * W) + nanos) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a aVar = this.T;
                aVar.f6708a = z3;
                aVar.f6709b = Math.max(this.V, nanos) + W;
                boolean z10 = false;
                while (!priorityQueue.isEmpty() && !z10) {
                    if (aVar.f6708a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            z10 = b();
                        } finally {
                            Trace.endSection();
                        }
                    } else {
                        z10 = b();
                    }
                }
                if (z10) {
                    this.S.postFrameCallback(this);
                } else {
                    this.R = false;
                }
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.R = false;
    }
}
