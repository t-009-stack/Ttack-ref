package com.oxprobabillity.hardtack;

import java.text.NumberFormat;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class na implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ double Q;

    public /* synthetic */ na(double d10, int i10) {
        this.P = i10;
        this.Q = d10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.P;
        double d10 = this.Q;
        switch (i10) {
            case 0:
                f4.a0 a0Var = (f4.a0) obj;
                s8.j.f("$this$clearAndSetSemantics", a0Var);
                f4.x.c(a0Var, e9.F1("Progress", new Object[0], null, null, 28));
                List list = jb.f1817a;
                String format = NumberFormat.getPercentInstance(jb.f().f1658b).format(d10);
                s8.j.e("format(...)", format);
                f4.x.i(a0Var, format);
                return c8.a0.f1343a;
            default:
                return Double.valueOf(((Double) obj).doubleValue() + d10);
        }
    }
}
