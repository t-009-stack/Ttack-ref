package z;

import android.os.Handler;
import f0.t1;
import f0.w1;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u implements j0.l {
    public static final f0.g Q = new f0.g("camerax.core.appConfig.cameraFactoryProvider", q.a.class, null);
    public static final f0.g R = new f0.g("camerax.core.appConfig.deviceSurfaceManagerProvider", q.b.class, null);
    public static final f0.g S = new f0.g("camerax.core.appConfig.useCaseConfigFactoryProvider", q.c.class, null);
    public static final f0.g T = new f0.g("camerax.core.appConfig.cameraExecutor", Executor.class, null);
    public static final f0.g U = new f0.g("camerax.core.appConfig.schedulerHandler", Handler.class, null);
    public static final f0.g V;
    public static final f0.g W;
    public static final f0.g X;
    public static final f0.g Y;
    public static final f0.g Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final f0.g f10562a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final f0.g f10563b0;
    public final t1 P;

    static {
        Class cls = Integer.TYPE;
        V = new f0.g("camerax.core.appConfig.minimumLoggingLevel", cls, null);
        W = new f0.g("camerax.core.appConfig.availableCamerasLimiter", p.class, null);
        X = new f0.g("camerax.core.appConfig.cameraOpenRetryMaxTimeoutInMillisWhileResuming", Long.TYPE, null);
        Y = new f0.g("camerax.core.appConfig.cameraProviderInitRetryPolicy", g1.class, null);
        Z = new f0.g("camerax.core.appConfig.quirksSettings", w1.class, null);
        f10562a0 = new f0.g("camerax.core.appConfig.configImplType", cls, null);
        f10563b0 = new f0.g("camerax.core.appConfig.repeatingStreamForced", Boolean.TYPE, null);
    }

    public u(t1 t1Var) {
        this.P = t1Var;
    }

    public final p g() {
        return (p) this.P.i(W, null);
    }

    public final q.a m() {
        return (q.a) this.P.i(Q, null);
    }

    public final long p() {
        return ((Long) this.P.i(X, -1L)).longValue();
    }

    public final q.b q() {
        return (q.b) this.P.i(R, null);
    }

    @Override // f0.z1
    public final f0.t0 r() {
        return this.P;
    }

    public final q.c t() {
        return (q.c) this.P.i(S, null);
    }
}
