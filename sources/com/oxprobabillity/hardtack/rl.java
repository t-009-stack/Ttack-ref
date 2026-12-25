package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class rl implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ hl Q;

    public /* synthetic */ rl(hl hlVar, int i10) {
        this.P = i10;
        this.Q = hlVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        String F1;
        switch (this.P) {
            case 0:
                f4.a0 a0Var = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var);
                f4.x.c(a0Var, e9.F1("Map of the sky", new Object[0], null, null, 28));
                pl plVar = (pl) this.Q.e.getValue();
                if (plVar == null || (F1 = plVar.getName()) == null) {
                    F1 = e9.F1("Empty sky", new Object[0], null, null, 28);
                }
                f4.x.i(a0Var, F1);
                break;
            default:
                float floatValue = ((Float) obj).floatValue();
                hl hlVar = this.Q;
                hlVar.f1750k.i(floatValue);
                hlVar.k();
                break;
        }
        return c8.a0.f1343a;
    }
}
