package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ f Q;

    public /* synthetic */ a(f fVar, int i10) {
        this.P = i10;
        this.Q = fVar;
    }

    @Override // r8.a
    public final Object a() {
        x3.j jVar;
        switch (this.P) {
            case 0:
                k2.c0 c0Var = y0.f2636a;
                f fVar = this.Q;
                b1 b1Var = (b1) x3.l.h(fVar, c0Var);
                if (b1Var == null) {
                    i1.b.a("clickable only supports IndicationNodeFactory instances provided to LocalIndication, but Indication was provided instead. Either migrate the Indication implementation to implement IndicationNodeFactory, or use the other clickable overload that takes an Indication parameter, and explicitly pass LocalIndication.current there. The Indication instance provided here was: " + b1Var);
                }
                b1 b1Var2 = fVar.f2490n0;
                fVar.f2490n0 = b1Var;
                if (b1Var2 != null && !s8.j.b(b1Var, b1Var2) && ((jVar = fVar.f2492p0) != null || !fVar.f2498w0)) {
                    if (jVar != null) {
                        fVar.P0(jVar);
                    }
                    fVar.f2492p0 = null;
                    fVar.Y0();
                }
                return c8.a0.f1343a;
            default:
                this.Q.f2488l0.a();
                return Boolean.TRUE;
        }
    }
}
