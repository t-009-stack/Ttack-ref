package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ze implements r8.g {
    public final /* synthetic */ int P;
    public final /* synthetic */ List Q;
    public final /* synthetic */ y7.u R;
    public final /* synthetic */ r8.a S;

    public ze(List list, y7.u uVar, r8.a aVar, int i10) {
        this.P = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                rd rdVar = rd.f2111a;
                this.Q = list;
                this.R = uVar;
                this.S = aVar;
                return;
            default:
                rd rdVar2 = rd.f2111a;
                this.Q = list;
                this.R = uVar;
                this.S = aVar;
                return;
        }
    }

    @Override // r8.g
    public final Object j(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        boolean z3;
        int i11;
        int i12;
        int i13;
        boolean z10;
        String str;
        int i14;
        int i15;
        switch (this.P) {
            case 0:
                Object obj5 = (l1.d) obj;
                int intValue = ((Number) obj2).intValue();
                k2.r rVar = (k2.r) obj3;
                int intValue2 = ((Number) obj4).intValue();
                Object obj6 = rd.f2111a;
                if ((intValue2 & 6) == 0) {
                    if (rVar.g(obj5)) {
                        i12 = 4;
                    } else {
                        i12 = 2;
                    }
                    i10 = i12 | intValue2;
                } else {
                    i10 = intValue2;
                }
                if ((intValue2 & 48) == 0) {
                    if (rVar.e(intValue)) {
                        i11 = 32;
                    } else {
                        i11 = 16;
                    }
                    i10 |= i11;
                }
                if ((i10 & 147) != 146) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(i10 & 1, z3)) {
                    ni niVar = (ni) this.Q.get(intValue);
                    rVar.c0(591579328);
                    String str2 = niVar.f1957c;
                    String str3 = niVar.f1956b;
                    String F1 = e9.F1("Your pin", new Object[0], null, null, 28);
                    y7.u uVar = niVar.f1958d;
                    float f10 = 14;
                    r8.a aVar = this.S;
                    boolean g5 = rVar.g(aVar) | rVar.i(obj6) | rVar.i(niVar);
                    Object Q = rVar.Q();
                    if (g5 || Q == k2.m.f5607a) {
                        Q = new ba.k(aVar, niVar);
                        rVar.m0(Q);
                    }
                    e9.w0(str2, str3, F1, this.R, uVar, f10, (r8.a) Q, rVar, 196608, 0);
                    rVar.q(false);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                Object obj7 = (l1.d) obj;
                int intValue3 = ((Number) obj2).intValue();
                k2.r rVar2 = (k2.r) obj3;
                int intValue4 = ((Number) obj4).intValue();
                Object obj8 = rd.f2111a;
                if ((intValue4 & 6) == 0) {
                    if (rVar2.g(obj7)) {
                        i15 = 4;
                    } else {
                        i15 = 2;
                    }
                    i13 = i15 | intValue4;
                } else {
                    i13 = intValue4;
                }
                if ((intValue4 & 48) == 0) {
                    if (rVar2.e(intValue3)) {
                        i14 = 32;
                    } else {
                        i14 = 16;
                    }
                    i13 |= i14;
                }
                if ((i13 & 147) != 146) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(i13 & 1, z10)) {
                    y7.f fVar = (y7.f) this.Q.get(intValue3);
                    rVar2.c0(-1425307601);
                    if (fVar.f10004d == null) {
                        str = "mappin";
                    } else {
                        str = "building.2.fill";
                    }
                    String str4 = str;
                    String str5 = fVar.f10002b;
                    if (str5 == null) {
                        str5 = fVar.b();
                    }
                    String str6 = str5;
                    String i16 = e9.i1(fVar);
                    y7.u uVar2 = fVar.e;
                    float f11 = 14;
                    r8.a aVar2 = this.S;
                    boolean g10 = rVar2.g(aVar2) | rVar2.i(obj8) | rVar2.i(fVar);
                    Object Q2 = rVar2.Q();
                    if (g10 || Q2 == k2.m.f5607a) {
                        Q2 = new ba.k(aVar2, fVar);
                        rVar2.m0(Q2);
                    }
                    e9.w0(str4, str6, i16, this.R, uVar2, f11, (r8.a) Q2, rVar2, 196608, 0);
                    rVar2.q(false);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
        }
    }
}
