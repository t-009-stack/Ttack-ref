package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 extends Exception {
    public final Throwable P;

    public g0(Throwable th, t tVar, h8.h hVar) {
        super("Coroutine dispatcher " + tVar + " threw an exception, context = " + hVar, th);
        this.P = th;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.P;
    }
}
