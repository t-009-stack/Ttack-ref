package f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c1 implements u2, e1, j0.h {
    public static final g Q;
    public static final g R;
    public static final g S;
    public static final g T;
    public static final g U;
    public static final g V;
    public static final g W;
    public static final g X;
    public static final g Y;
    public final t1 P;

    static {
        Class cls = Integer.TYPE;
        Q = new g("camerax.core.imageCapture.captureMode", cls, null);
        R = new g("camerax.core.imageCapture.flashMode", cls, null);
        S = new g("camerax.core.imageCapture.bufferFormat", Integer.class, null);
        T = new g("camerax.core.imageCapture.outputFormat", Integer.class, null);
        U = new g("camerax.core.imageCapture.imageReaderProxyProvider", z.y0.class, null);
        V = new g("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE, null);
        W = new g("camerax.core.imageCapture.flashType", cls, null);
        X = new g("camerax.core.imageCapture.screenFlash", z.p0.class, null);
        Y = new g("camerax.core.useCase.isPostviewEnabled", Boolean.class, null);
    }

    public c1(t1 t1Var) {
        this.P = t1Var;
    }

    @Override // f0.z1
    public final t0 r() {
        return this.P;
    }

    @Override // f0.d1
    public final int u() {
        return ((Integer) b(d1.f3140g)).intValue();
    }
}
