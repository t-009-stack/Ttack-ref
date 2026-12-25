package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class oo implements r8.c {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public /* synthetic */ oo(f3.q0 q0Var, long j7, long j9, h3.f fVar) {
        this.S = q0Var;
        this.Q = j7;
        this.R = j9;
        this.T = fVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10;
        int i11;
        boolean z3;
        long j7;
        int i12;
        f3.j a10;
        int i13 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj2 = this.T;
        Object obj3 = this.S;
        switch (i13) {
            case 0:
                List list = (List) obj2;
                h3.e eVar = (h3.e) obj;
                s8.j.f("$this$Canvas", eVar);
                List M0 = d8.o.M0((List) obj3);
                int i14 = 0;
                while (true) {
                    int i15 = 4;
                    if (i14 < 4) {
                        int i16 = i14 + 1;
                        int i17 = i16;
                        while (i17 < i15) {
                            if (e3.b.d(e3.b.e(((e3.b) list.get(i14)).f3041a, ((e3.b) list.get(i17)).f3041a)) < 0.4f) {
                                if (!M0.contains(new c8.j(Integer.valueOf(i14), Integer.valueOf(i17))) && !M0.contains(new c8.j(Integer.valueOf(i17), Integer.valueOf(i14)))) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                if (z3) {
                                    j7 = this.Q;
                                } else {
                                    j7 = this.R;
                                }
                                long l10 = nn.l(eVar, ((e3.b) list.get(i14)).f3041a);
                                long j9 = j7;
                                long l11 = nn.l(eVar, ((e3.b) list.get(i17)).f3041a);
                                if (z3) {
                                    i12 = 3;
                                } else {
                                    i12 = 2;
                                }
                                float z10 = eVar.z(i12);
                                if (z3) {
                                    a10 = null;
                                } else {
                                    a10 = f3.i0.a(new float[]{eVar.z(i15), eVar.z(6)});
                                }
                                i11 = i17;
                                i10 = i15;
                                h3.e.X(eVar, j9, l10, l11, z10, a10, 448);
                            } else {
                                i10 = i15;
                                i11 = i17;
                            }
                            i17 = i11 + 1;
                            i15 = i10;
                        }
                        i14 = i16;
                    } else {
                        return a0Var;
                    }
                }
                break;
            default:
                x3.h0 h0Var = (x3.h0) obj;
                h0Var.a();
                h3.e.i0(h0Var, (f3.p) obj3, this.Q, this.R, 0.0f, (h3.f) obj2, 104);
                return a0Var;
        }
    }

    public /* synthetic */ oo(List list, List list2, long j7, long j9) {
        this.S = list;
        this.T = list2;
        this.Q = j7;
        this.R = j9;
    }
}
