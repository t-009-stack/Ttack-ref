package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v1 extends i9.q implements Runnable {
    public final long T;

    public v1(long j7, j8.c cVar) {
        super(cVar, cVar.h());
        this.T = j7;
    }

    @Override // d9.i1
    public final String Y() {
        return super.Y() + "(timeMillis=" + this.T + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        z.j(this.R);
        B(new u1("Timed out waiting for " + this.T + " ms", this));
    }
}
