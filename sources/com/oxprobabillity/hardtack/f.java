package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ jn Q;

    public /* synthetic */ f(jn jnVar, int i10) {
        this.P = 1;
        this.Q = jnVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        k2.r rVar = (k2.r) obj;
        Integer num = (Integer) obj2;
        switch (this.P) {
            case 0:
                int intValue = num.intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    LinkedHashMap linkedHashMap = rk.f2144b;
                    jn jnVar = this.Q;
                    Object obj3 = linkedHashMap.get(jnVar);
                    s8.j.c(obj3);
                    p.c((om) obj3, s2.i.c(-1947563059, new f(jnVar, 2, (byte) 0), rVar), rVar, 48);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                num.getClass();
                p.d(this.Q, rVar, k2.s.G(1));
                return c8.a0.f1343a;
            default:
                int intValue2 = num.intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar.T(intValue2 & 1, z10)) {
                    int ordinal = this.Q.ordinal();
                    if (ordinal != 0) {
                        if (ordinal != 1) {
                            if (ordinal != 3) {
                                rVar.c0(997644504);
                                nn.v(0, rVar);
                            } else {
                                rVar.c0(997643894);
                                c0.b(0, rVar);
                            }
                        } else {
                            rVar.c0(997643066);
                            e9.U(0, rVar);
                        }
                    } else {
                        rVar.c0(997642199);
                        e9.K(0, rVar);
                    }
                    rVar.q(false);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ f(jn jnVar, int i10, byte b10) {
        this.P = i10;
        this.Q = jnVar;
    }
}
