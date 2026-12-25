package d6;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f implements Choreographer.FrameCallback {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ Object Q;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j7) {
        int i10 = this.P;
        Object obj = this.Q;
        switch (i10) {
            case 0:
                Handler.createAsync(Looper.getMainLooper()).postDelayed(new g((Context) obj, 0), new Random().nextInt(Math.max(1000, 1)) + 5000);
                return;
            default:
                ((Runnable) obj).run();
                return;
        }
    }
}
