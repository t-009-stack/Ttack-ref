package d9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o0 extends q0 {
    public final k R;
    public final /* synthetic */ s0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(s0 s0Var, long j7, k kVar) {
        super(j7);
        this.S = s0Var;
        this.R = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.R.E(this.S);
    }

    @Override // d9.q0
    public final String toString() {
        return super.toString() + this.R;
    }
}
