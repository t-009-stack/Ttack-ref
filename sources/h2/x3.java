package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class x3 implements r8.a {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ s5 Q;
    public final /* synthetic */ r8.a R;
    public final /* synthetic */ d9.x S;

    public /* synthetic */ x3(s5 s5Var, d9.x xVar, r8.a aVar) {
        this.Q = s5Var;
        this.S = xVar;
        this.R = aVar;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                s5 s5Var = this.Q;
                if (((Boolean) s5Var.f4360d.f4608d.g(t5.P)).booleanValue()) {
                    d9.z.r(this.S, null, null, new d4(s5Var, null, 3), 3).m(new z3(s5Var, this.R, 0));
                }
                return c8.a0.f1343a;
            default:
                s5 s5Var2 = this.Q;
                int ordinal = ((t5) s5Var2.f4360d.f4610g.getValue()).ordinal();
                if (ordinal != 1) {
                    d9.x xVar = this.S;
                    if (ordinal != 2) {
                        d9.z.r(xVar, null, null, new d4(s5Var2, null, 5), 3);
                    } else {
                        d9.z.r(xVar, null, null, new d4(s5Var2, null, 4), 3);
                    }
                } else {
                    this.R.a();
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ x3(s5 s5Var, r8.a aVar, d9.x xVar) {
        this.Q = s5Var;
        this.R = aVar;
        this.S = xVar;
    }
}
