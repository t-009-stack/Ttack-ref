package y3;

import android.view.Choreographer;
import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 implements Choreographer.FrameCallback, Runnable {
    public final /* synthetic */ p0 P;

    public o0(p0 p0Var) {
        this.P = p0Var;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j7) {
        this.P.S.removeCallbacks(this);
        p0.M(this.P);
        p0 p0Var = this.P;
        synchronized (p0Var.T) {
            if (!p0Var.Y) {
                return;
            }
            p0Var.Y = false;
            ArrayList arrayList = p0Var.V;
            p0Var.V = p0Var.W;
            p0Var.W = arrayList;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((Choreographer.FrameCallback) arrayList.get(i10)).doFrame(j7);
            }
            arrayList.clear();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        p0.M(this.P);
        p0 p0Var = this.P;
        synchronized (p0Var.T) {
            if (p0Var.V.isEmpty()) {
                p0Var.R.removeFrameCallback(this);
                p0Var.Y = false;
            }
        }
    }
}
