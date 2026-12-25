package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j6 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ s8.r Q;

    public /* synthetic */ j6(s8.r rVar, int i10) {
        this.P = i10;
        this.Q = rVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        r3.u uVar = (r3.u) obj;
        float floatValue = ((Float) obj2).floatValue();
        switch (i10) {
            case 0:
                s8.j.f("<unused var>", uVar);
                this.Q.P += floatValue;
                break;
            default:
                uVar.a();
                this.Q.P = floatValue;
                break;
        }
        return c8.a0.f1343a;
    }
}
