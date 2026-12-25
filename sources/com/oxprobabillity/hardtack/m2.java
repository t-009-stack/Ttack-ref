package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class m2 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    public /* synthetic */ m2(String str, int i10) {
        this.P = i10;
        this.Q = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        int i10 = this.P;
        boolean z10 = false;
        String str = this.Q;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                ((Integer) obj2).getClass();
                x5.r(str, (k2.r) obj, k2.s.G(1));
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Integer) obj2).getClass();
                x5.h(str, (k2.r) obj, k2.s.G(1));
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z10 = true;
                }
                if (rVar.T(intValue & 1, z10)) {
                    w5.Q(this.Q, q8.j(26, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar, 0, 252);
                } else {
                    rVar.W();
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    m4.z zVar = q8.f2058a;
                    w5.i(this.Q, null, q8.c(), 0, null, rVar2, 0, 26);
                } else {
                    rVar2.W();
                }
                return a0Var;
            case Logger.INFO /* 4 */:
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z10 = true;
                }
                if (rVar3.T(intValue3 & 1, z10)) {
                    w5.Q(this.Q, q8.j(26, q8.f2059b), 0L, null, 0, null, false, 0.0f, rVar3, 0, 252);
                } else {
                    rVar3.W();
                }
                return a0Var;
            case 5:
                k2.r rVar4 = (k2.r) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if ((intValue4 & 3) != 2) {
                    z10 = true;
                }
                if (rVar4.T(intValue4 & 1, z10)) {
                    m4.z zVar2 = q8.f2058a;
                    w5.i(this.Q, null, q8.c(), 0, null, rVar4, 0, 26);
                } else {
                    rVar4.W();
                }
                return a0Var;
            case 6:
                k2.r rVar5 = (k2.r) obj;
                int intValue5 = ((Integer) obj2).intValue();
                if ((intValue5 & 3) != 2) {
                    z10 = true;
                }
                if (rVar5.T(intValue5 & 1, z10)) {
                    m4.z zVar3 = q8.f2058a;
                    w5.Q(this.Q, i4.p0.a(q8.b(20, true), 0L, 0L, m4.z.W, null, 0L, null, 0, 0, 0L, null, 16777211), 0L, null, 0, null, false, 0.0f, rVar5, 0, 252);
                } else {
                    rVar5.W();
                }
                return a0Var;
            case 7:
                k2.r rVar6 = (k2.r) obj;
                int intValue6 = ((Integer) obj2).intValue();
                if ((intValue6 & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar6.T(intValue6 & 1, z3)) {
                    w5.Q(this.Q, w5.U(q8.b(16, false)), 0L, null, 0, null, false, 0.0f, rVar6, 0, 252);
                } else {
                    rVar6.W();
                }
                return a0Var;
            case 8:
                ((Integer) obj2).getClass();
                e9.v(str, (k2.r) obj, k2.s.G(1));
                return a0Var;
            case j1.d.f4947d /* 9 */:
                ((Integer) obj2).getClass();
                e9.h(str, (k2.r) obj, k2.s.G(1));
                return a0Var;
            case j1.d.f4948f /* 10 */:
                ((Integer) obj2).getClass();
                e9.m0(str, (k2.r) obj, k2.s.G(1));
                return a0Var;
            default:
                ((Integer) obj2).getClass();
                lk.f(str, (k2.r) obj, k2.s.G(1));
                return a0Var;
        }
    }

    public /* synthetic */ m2(String str, int i10, int i11) {
        this.P = i11;
        this.Q = str;
    }
}
