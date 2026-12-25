package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class m6 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ b1.d Q;

    public /* synthetic */ m6(b1.d dVar, int i10) {
        this.P = i10;
        this.Q = dVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        float f10;
        f3.l0 l0Var = (f3.l0) obj;
        switch (this.P) {
            case 0:
                s8.j.f("$this$graphicsLayer", l0Var);
                b1.d dVar = this.Q;
                l0Var.g(((Number) dVar.d()).floatValue());
                l0Var.h(((Number) dVar.d()).floatValue());
                break;
            default:
                float floatValue = ((Number) this.Q.d()).floatValue();
                float d10 = h2.i4.d(l0Var, floatValue);
                float e = h2.i4.e(l0Var, floatValue);
                if (e == 0.0f) {
                    f10 = 1.0f;
                } else {
                    f10 = d10 / e;
                }
                l0Var.h(f10);
                l0Var.n(h2.i4.f4188c);
                break;
        }
        return c8.a0.f1343a;
    }
}
