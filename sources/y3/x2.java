package y3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x2 implements k2.v, androidx.lifecycle.r {
    public final t P;
    public final k2.z Q;
    public boolean R;
    public androidx.lifecycle.v S;
    public r8.e T = c1.f9681a;

    public x2(t tVar, k2.z zVar) {
        this.P = tVar;
        this.Q = zVar;
    }

    public final void a() {
        if (!this.R) {
            this.R = true;
            this.P.getView().setTag(2131296496, null);
            androidx.lifecycle.v vVar = this.S;
            if (vVar != null) {
                vVar.f(this);
            }
        }
        this.Q.m();
    }

    public final void b(r8.e eVar) {
        this.P.setOnViewTreeOwnersAvailable(new a1.f(12, this, eVar));
    }

    @Override // androidx.lifecycle.r
    public final void g(androidx.lifecycle.t tVar, androidx.lifecycle.n nVar) {
        if (nVar == androidx.lifecycle.n.ON_DESTROY) {
            a();
        } else if (nVar == androidx.lifecycle.n.ON_CREATE && !this.R) {
            b(this.T);
        }
    }
}
