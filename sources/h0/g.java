package h0;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g implements Executor {
    public static volatile g R;
    public final /* synthetic */ int P;
    public final Object Q;

    public g() {
        this.P = 0;
        this.Q = Executors.newSingleThreadExecutor(new f(0));
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.P) {
            case 0:
                ((ExecutorService) this.Q).execute(runnable);
                return;
            default:
                Handler handler = (Handler) this.Q;
                runnable.getClass();
                if (handler.post(runnable)) {
                    return;
                }
                throw new RejectedExecutionException(handler + " is shutting down");
        }
    }

    public g(Handler handler) {
        this.P = 1;
        this.Q = handler;
    }
}
