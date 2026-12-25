package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class w2 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ k2.z0 R;

    public /* synthetic */ w2(String str, k2.z0 z0Var) {
        this.P = 0;
        h2 h2Var = h2.f1698a;
        this.Q = str;
        this.R = z0Var;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.z0 z0Var = this.R;
        String str = this.Q;
        switch (i10) {
            case 0:
                h2 h2Var = h2.f1698a;
                x5.i(str, z0Var, null);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                try {
                    k2.j1 j1Var = uf.f2235a;
                    uf.i(str);
                    ka.a(0);
                } catch (bj e) {
                    z0Var.setValue(e.getMessage());
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                z0Var.setValue(ni.a((ni) z0Var.getValue(), null, str, null, 59));
                return a0Var;
            case Logger.DEBUG /* 3 */:
                ka.a(2);
                z0Var.setValue(str);
                return a0Var;
            case Logger.INFO /* 4 */:
                nm nmVar = nm.f1961a;
                nm.f();
                nm.e((String) z0Var.getValue(), str);
                return a0Var;
            default:
                ka.a(2);
                z0Var.setValue(str);
                return a0Var;
        }
    }

    public /* synthetic */ w2(String str, k2.z0 z0Var, int i10) {
        this.P = i10;
        this.Q = str;
        this.R = z0Var;
    }
}
