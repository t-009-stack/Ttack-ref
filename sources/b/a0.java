package b;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 implements androidx.lifecycle.r, AutoCloseable {
    public final /* synthetic */ v P;
    public final /* synthetic */ androidx.lifecycle.v Q;

    public a0(v vVar, b0 b0Var, androidx.lifecycle.v vVar2) {
        this.P = vVar;
        this.Q = vVar2;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.Q.f(this);
    }

    @Override // androidx.lifecycle.r
    public final void g(androidx.lifecycle.t tVar, androidx.lifecycle.n nVar) {
        androidx.lifecycle.n nVar2 = androidx.lifecycle.n.ON_START;
        v vVar = this.P;
        if (nVar == nVar2) {
            vVar.g(true);
        } else if (nVar == androidx.lifecycle.n.ON_STOP) {
            vVar.g(false);
        }
        if (nVar == androidx.lifecycle.n.ON_DESTROY) {
            vVar.e();
            this.Q.f(this);
        }
    }
}
