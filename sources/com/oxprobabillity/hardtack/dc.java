package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class dc implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;
    public final /* synthetic */ k2.z0 R;

    public /* synthetic */ dc(k2.z0 z0Var, k2.z0 z0Var2, int i10) {
        this.P = i10;
        this.Q = z0Var;
        this.R = z0Var2;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                List list = (List) obj;
                s8.j.f("uris", list);
                if (!list.isEmpty()) {
                    Boolean bool = Boolean.TRUE;
                    k2.z0 z0Var = this.Q;
                    z0Var.setValue(bool);
                    d9.z.r(h7.f1718b, null, null, new b1.f(list, this.R, z0Var, (h8.c) null, 4), 3);
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                String str = (String) obj;
                s8.j.f("it", str);
                this.Q.setValue(str);
                k2.z0 z0Var2 = this.R;
                hn hnVar = (hn) z0Var2.getValue();
                Double G = a9.t.G(a9.u.O(str, ',', '.'));
                double d10 = 0.0d;
                if (G != null) {
                    double doubleValue = G.doubleValue();
                    if (Math.abs(doubleValue) > Double.MAX_VALUE || doubleValue < 0.0d) {
                        G = null;
                    }
                    if (G != null) {
                        d10 = G.doubleValue();
                    }
                }
                z0Var2.setValue(hn.a(hnVar, null, null, 0.0d, d10, null, 47));
                return c8.a0.f1343a;
            default:
                String str2 = (String) obj;
                s8.j.f("it", str2);
                this.Q.setValue(BuildConfig.FLAVOR);
                if (s8.j.b((String) this.R.getValue(), "from")) {
                    uk.f2252a.getClass();
                    uk.f2273w.E(uk.f2253b[20], str2);
                } else {
                    uk.f2252a.getClass();
                    uk.f2274x.E(uk.f2253b[21], str2);
                }
                return c8.a0.f1343a;
        }
    }
}
