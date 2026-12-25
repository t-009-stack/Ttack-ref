package i0;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f implements z4.j {
    public final /* synthetic */ q6.a P;
    public final /* synthetic */ ScheduledExecutorService Q;
    public final /* synthetic */ long R;

    public /* synthetic */ f(q6.a aVar, ScheduledExecutorService scheduledExecutorService, long j7) {
        this.P = aVar;
        this.Q = scheduledExecutorService;
        this.R = j7;
    }

    @Override // z4.j
    public final Object b(final z4.i iVar) {
        final q6.a aVar = this.P;
        i.e(aVar, iVar);
        if (!aVar.isDone()) {
            final long j7 = this.R;
            aVar.a(new a3.a(15, this.Q.schedule(new Callable() { // from class: i0.g
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(z4.i.this.b(new TimeoutException("Future[" + aVar + "] is not done within " + j7 + " ms.")));
                }
            }, j7, TimeUnit.MILLISECONDS)), f2.g.w());
        }
        return "TimeoutFuture[" + aVar + "]";
    }
}
