package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class pb implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ t1 Q;

    public /* synthetic */ pb(t1 t1Var, int i10) {
        this.P = i10;
        this.Q = t1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        String str = (String) obj;
        switch (this.P) {
            case 0:
                s8.j.f("it", str);
                if (str.length() == 0) {
                    str = null;
                }
                this.Q.f2207b.setValue(str);
                break;
            default:
                s8.j.f("it", str);
                this.Q.f2206a.setValue(str);
                break;
        }
        return c8.a0.f1343a;
    }
}
