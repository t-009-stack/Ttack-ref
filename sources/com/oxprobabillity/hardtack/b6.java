package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class b6 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;
    public final /* synthetic */ k2.z0 R;
    public final /* synthetic */ k2.z0 S;

    public /* synthetic */ b6(k2.z0 z0Var, k2.z0 z0Var2, k2.z0 z0Var3, int i10) {
        this.P = i10;
        this.Q = z0Var;
        this.R = z0Var2;
        this.S = z0Var3;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        long j7 = 0;
        k2.z0 z0Var = this.S;
        k2.z0 z0Var2 = this.R;
        k2.z0 z0Var3 = this.Q;
        switch (i10) {
            case 0:
                float[] fArr = (float[]) obj;
                s8.j.f("v", fArr);
                double d10 = fArr[0];
                Double d11 = (Double) z0Var3.getValue();
                if (d11 != null) {
                    double doubleValue = d11.doubleValue();
                    d10 = ((d10 - doubleValue) * 0.2d) + doubleValue;
                }
                z0Var3.setValue(Double.valueOf(d10));
                if (((Double) z0Var2.getValue()) == null) {
                    z0Var2.setValue(Double.valueOf(d10));
                }
                long currentTimeMillis = System.currentTimeMillis();
                aj ajVar = (aj) d8.o.q0((List) z0Var.getValue());
                if (ajVar != null) {
                    j7 = ajVar.f1453a;
                }
                if (currentTimeMillis - j7 > 900000) {
                    z0Var.setValue(d8.o.D0(d8.o.w0((List) z0Var.getValue(), new aj(d10, currentTimeMillis)), 200));
                    c8.o oVar = ym.f2412a;
                    ym.c("pressure.json", h7.f1719c.b(new q9.d(aj.Companion.serializer(), 0), (List) z0Var.getValue()));
                }
                return a0Var;
            default:
                v3.u uVar = (v3.u) obj;
                v3.u u10 = uVar.u();
                if (u10 != null) {
                    j7 = f2.b.h(u10.M());
                }
                z0Var3.setValue(new u4.j(j7));
                z0Var2.setValue(v3.x.e(uVar));
                z0Var.setValue(new e3.b(((e3.c) z0Var2.getValue()).c()));
                return a0Var;
        }
    }
}
