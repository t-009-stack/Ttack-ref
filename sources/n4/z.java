package n4;

import android.view.Choreographer;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class z implements Executor {
    public final /* synthetic */ Choreographer P;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.P.postFrameCallback(new d6.f(runnable));
    }
}
