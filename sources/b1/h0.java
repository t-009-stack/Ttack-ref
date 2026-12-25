package b1;

import k2.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 implements u2 {
    public Float P;
    public Float Q;
    public final k2.j1 R;
    public h1 S;
    public boolean T;
    public boolean U;
    public long V;
    public final /* synthetic */ j0 W;

    public h0(j0 j0Var, Float f10, Float f11, g0 g0Var) {
        z1 z1Var = e.f585j;
        this.W = j0Var;
        this.P = f10;
        this.Q = f11;
        this.R = k2.s.x(f10);
        this.S = new h1(g0Var, z1Var, this.P, this.Q, null);
    }

    @Override // k2.u2
    public final Object getValue() {
        return this.R.getValue();
    }
}
