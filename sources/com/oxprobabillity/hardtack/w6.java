package com.oxprobabillity.hardtack;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class w6 implements r8.a {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ w6(boolean z3, k2.z0 z0Var, k2.f1 f1Var, k2.z0 z0Var2, k2.z0 z0Var3) {
        this.Q = z3;
        this.R = z0Var;
        this.U = f1Var;
        this.S = z0Var2;
        this.T = z0Var3;
    }

    @Override // r8.a
    public final Object a() {
        Double valueOf;
        int i10 = this.P;
        Object obj = this.U;
        Object obj2 = this.T;
        Object obj3 = this.S;
        Object obj4 = this.R;
        switch (i10) {
            case 0:
                k2.z0 z0Var = (k2.z0) obj4;
                k2.f1 f1Var = (k2.f1) obj;
                k2.z0 z0Var2 = (k2.z0) obj3;
                k2.z0 z0Var3 = (k2.z0) obj2;
                if (this.Q) {
                    eo eoVar = eo.f1601a;
                    eo.g();
                } else {
                    eo eoVar2 = eo.f1601a;
                    Object obj5 = pf.f2041a;
                    String str = (String) z0Var.getValue();
                    double h6 = 1.2d / f1Var.h();
                    s8.j.f("s", str);
                    ArrayList arrayList = new ArrayList();
                    String a10 = pf.a(str);
                    int length = a10.length();
                    for (int i11 = 0; i11 < length; i11++) {
                        char charAt = a10.charAt(i11);
                        if (charAt != ' ') {
                            switch (charAt) {
                                case '-':
                                    valueOf = Double.valueOf(3 * h6);
                                    break;
                                case '.':
                                    valueOf = Double.valueOf(h6);
                                    break;
                                case '/':
                                    if (!arrayList.isEmpty()) {
                                        arrayList.set(z.c.v(arrayList), Double.valueOf(7 * h6));
                                        break;
                                    } else {
                                        continue;
                                    }
                            }
                            arrayList.add(valueOf);
                            arrayList.add(Double.valueOf(h6));
                        } else if (!arrayList.isEmpty()) {
                            arrayList.set(z.c.v(arrayList), Double.valueOf(Math.max(((Number) d8.o.o0(arrayList)).doubleValue(), 3 * h6)));
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        arrayList.set(z.c.v(arrayList), Double.valueOf(h6 * 7));
                    }
                    eo.e("morse", arrayList, ((Boolean) z0Var2.getValue()).booleanValue(), ((Boolean) z0Var3.getValue()).booleanValue());
                }
                return c8.a0.f1343a;
            default:
                return new h2.s5(this.Q, (r8.a) obj4, (r8.a) obj3, (h2.t5) obj2, (r8.c) obj);
        }
    }

    public /* synthetic */ w6(boolean z3, r8.a aVar, r8.a aVar2, h2.t5 t5Var, r8.c cVar) {
        this.Q = z3;
        this.R = aVar;
        this.S = aVar2;
        this.T = t5Var;
        this.U = cVar;
    }
}
