package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a1 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.a Q;

    public /* synthetic */ a1(int i10, int i11, r8.a aVar) {
        this.P = i11;
        this.Q = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12;
        switch (this.P) {
            case 0:
                ((Integer) obj2).getClass();
                x5.o(this.Q, (k2.r) obj, k2.s.G(1));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    h2.g5.g(this.Q, null, false, null, null, null, x5.f2355c, rVar, 805306368, 510);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    w5.w(e9.F1("Help now", new Object[0], null, null, 28), false, 18, s2.i.c(1770743648, new da(0, this.Q), rVar2), null, null, null, s2.i.c(-1255784116, new t((ag) rVar2.k(w5.f2323a), 9, 0 == true ? 1 : 0), rVar2), rVar2, 12586368, 114);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                ((Integer) obj2).getClass();
                e9.r(this.Q, (k2.r) obj, k2.s.G(1));
                break;
            case Logger.INFO /* 4 */:
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar3.T(intValue3 & 1, z11)) {
                    h2.g5.g(this.Q, null, false, null, null, null, x5.V, rVar3, 805306368, 510);
                } else {
                    rVar3.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar4 = (k2.r) obj;
                int intValue4 = ((Integer) obj2).intValue();
                if ((intValue4 & 3) != 2) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (rVar4.T(intValue4 & 1, z12)) {
                    h2.g5.g(this.Q, null, false, null, null, null, x5.X, rVar4, 805306368, 510);
                } else {
                    rVar4.W();
                }
                return c8.a0.f1343a;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ a1(int i10, r8.a aVar) {
        this.P = i10;
        this.Q = aVar;
    }
}
