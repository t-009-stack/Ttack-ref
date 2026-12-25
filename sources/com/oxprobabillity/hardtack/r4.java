package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class r4 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.a Q;

    public /* synthetic */ r4(int i10, r8.a aVar) {
        this.P = i10;
        this.Q = aVar;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        r8.a aVar = this.Q;
        switch (i10) {
            case 0:
                ka.a(2);
                aVar.a();
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                ka.a(2);
                aVar.a();
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                ka.a(2);
                aVar.a();
                return a0Var;
            case Logger.DEBUG /* 3 */:
                if (aVar != null) {
                    aVar.a();
                } else {
                    k2.j1 j1Var = rk.f2143a;
                    rk.e(ie.f1784a);
                }
                return a0Var;
            case Logger.INFO /* 4 */:
                rd rdVar = rd.f2111a;
                rd.o(BuildConfig.FLAVOR);
                aVar.a();
                return a0Var;
            case 5:
                aVar.a();
                return a0Var;
            case 6:
                ka.a(2);
                aVar.a();
                return a0Var;
            case 7:
                aVar.a();
                break;
            case 8:
                aVar.a();
                break;
            default:
                return new o1.b(0.0f, 0, aVar);
        }
        return Boolean.TRUE;
    }

    public /* synthetic */ r4(r8.a aVar) {
        this.P = 4;
        rd rdVar = rd.f2111a;
        this.Q = aVar;
    }
}
