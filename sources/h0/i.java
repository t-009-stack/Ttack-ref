package h0;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i implements Executor {
    public static volatile i Q;
    public final ExecutorService P = Executors.newFixedThreadPool(2, new h(0));

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.P.execute(runnable);
    }
}
