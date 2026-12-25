package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ke implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ y7.g Q;

    public /* synthetic */ ke(y7.g gVar, int i10) {
        this.P = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
            case Logger.DEBUG /* 3 */:
            case Logger.INFO /* 4 */:
            default:
                fe feVar = fe.f1630a;
                break;
            case Logger.VERBOSE /* 2 */:
                break;
        }
        this.Q = gVar;
    }

    @Override // r8.a
    public final Object a() {
        UUID uuid;
        y7.g gVar;
        UUID uuid2;
        sd k10;
        y7.g gVar2;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        y7.g gVar3 = this.Q;
        switch (i10) {
            case 0:
                fe feVar = fe.f1630a;
                if (fe.f1633d) {
                    k2.j1 j1Var = rk.f2143a;
                    rk.c(e9.F1("Your maps are being moved. Try again when that is done.", new Object[0], null, null, 28));
                } else {
                    sd k11 = fe.k();
                    if (k11 != null && (gVar = k11.f2174a) != null) {
                        uuid = gVar.f10010a;
                    } else {
                        uuid = null;
                    }
                    if (s8.j.b(uuid, gVar3.f10010a)) {
                        fe.q();
                    }
                    d9.z.r(h7.f1718b, null, null, new vd(fe.j(), gVar3, null, 0), 3);
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                fe feVar2 = fe.f1630a;
                fe.z(gVar3, null, false);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                k2.j1 j1Var2 = rk.f2143a;
                rk.e(new he(gVar3.f10011b, gVar3.f10012c.b()));
                return a0Var;
            case Logger.DEBUG /* 3 */:
                fe feVar3 = fe.f1630a;
                if (fe.f1633d) {
                    k2.j1 j1Var3 = rk.f2143a;
                    rk.c(e9.F1("Your maps are being moved. Try again when that is done.", new Object[0], null, null, 28));
                } else {
                    sd k12 = fe.k();
                    if (k12 != null && (gVar2 = k12.f2174a) != null) {
                        uuid2 = gVar2.f10010a;
                    } else {
                        uuid2 = null;
                    }
                    if (s8.j.b(uuid2, gVar3.f10010a) && (k10 = fe.k()) != null && k10.f2175b) {
                        fe.q();
                    }
                    d9.z.r(h7.f1718b, null, null, new vd(fe.j(), gVar3, null, 1), 3);
                }
                return a0Var;
            default:
                fe feVar4 = fe.f1630a;
                fe.z(gVar3, null, false);
                return a0Var;
        }
    }
}
