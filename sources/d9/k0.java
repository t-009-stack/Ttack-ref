package d9;

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 implements l0 {
    public final ScheduledFuture P;

    public k0(ScheduledFuture scheduledFuture) {
        this.P = scheduledFuture;
    }

    @Override // d9.l0
    public final void a() {
        this.P.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.P + ']';
    }
}
