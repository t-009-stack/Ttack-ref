package androidx.lifecycle;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k0 implements r, AutoCloseable {
    public final String P;
    public final j0 Q;
    public boolean R;

    public k0(String str, j0 j0Var) {
        this.P = str;
        this.Q = j0Var;
    }

    public final void c(v vVar, b2.s sVar) {
        s8.j.f("registry", sVar);
        s8.j.f("lifecycle", vVar);
        if (!this.R) {
            this.R = true;
            vVar.a(this);
            sVar.D(this.P, (b.f) this.Q.f476a.e);
            return;
        }
        throw new IllegalStateException("Already attached to lifecycleOwner");
    }

    @Override // androidx.lifecycle.r
    public final void g(t tVar, n nVar) {
        if (nVar == n.ON_DESTROY) {
            this.R = false;
            tVar.g().f(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
