package y3;

import android.os.Trace;
import android.view.MotionEvent;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ t Q;

    public /* synthetic */ j(t tVar, int i10) {
        this.P = i10;
        this.Q = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                t tVar = this.Q;
                Trace.beginSection("AndroidOwner:outOfFrameExecutor");
                while (!tVar.W.isEmpty()) {
                    try {
                        ((r8.a) tVar.W.removeLast()).a();
                    } finally {
                        Trace.endSection();
                    }
                }
                return;
            default:
                t tVar2 = this.Q;
                tVar2.f9823r1 = false;
                MotionEvent motionEvent = tVar2.f9807j1;
                s8.j.c(motionEvent);
                if (motionEvent.getActionMasked() == 10) {
                    tVar2.E(motionEvent);
                    return;
                }
                throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.");
        }
    }
}
