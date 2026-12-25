package n0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ k Q;

    public /* synthetic */ e(k kVar, int i10) {
        this.P = i10;
        this.Q = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                f2.g.N().execute(new e(this.Q, 1));
                return;
            default:
                k kVar = this.Q;
                if (!kVar.f6705n) {
                    kVar.d();
                    return;
                }
                return;
        }
    }
}
