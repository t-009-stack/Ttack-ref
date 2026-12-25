package n0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i implements Runnable {
    public final /* synthetic */ k P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;

    public /* synthetic */ i(k kVar, int i10, int i11) {
        this.P = kVar;
        this.Q = i10;
        this.R = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        k kVar = this.P;
        int i10 = kVar.f6700i;
        int i11 = this.Q;
        boolean z10 = true;
        if (i10 != i11) {
            kVar.f6700i = i11;
            z3 = true;
        } else {
            z3 = false;
        }
        int i12 = kVar.f6699h;
        int i13 = this.R;
        if (i12 != i13) {
            kVar.f6699h = i13;
        } else {
            z10 = z3;
        }
        if (z10) {
            kVar.e();
        }
    }
}
