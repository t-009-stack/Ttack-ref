package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class y implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ d3.l Q;
    public final /* synthetic */ k2.z0 R;

    public /* synthetic */ y(d3.l lVar, k2.z0 z0Var, int i10) {
        this.P = i10;
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                rd rdVar = rd.f2111a;
                break;
            case Logger.VERBOSE /* 2 */:
                break;
            default:
                r rVar = r.f2083a;
                break;
        }
        this.Q = lVar;
        this.R = z0Var;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.z0 z0Var = this.R;
        d3.l lVar = this.Q;
        switch (i10) {
            case 0:
                r rVar = r.f2083a;
                if (r.d()) {
                    rc rcVar = l8.f1894c;
                    if (rcVar != null) {
                        rcVar.a();
                    }
                    d9.p1 p1Var = r.e;
                    if (p1Var != null) {
                        p1Var.e(null);
                    }
                } else {
                    String str = (String) z0Var.getValue();
                    z0Var.setValue(BuildConfig.FLAVOR);
                    d3.l.a(lVar);
                    r.b(str);
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                rd rdVar = rd.f2111a;
                if (!((Boolean) z0Var.getValue()).booleanValue() && rd.m().length() <= 0) {
                    if (rd.j()) {
                        rd.e();
                    } else if (rd.n() != null) {
                        rd.c();
                    } else if (((od) rd.f2120k.getValue()) != null) {
                        rd.x(null);
                    } else {
                        rd.f();
                    }
                } else {
                    d3.l.a(lVar);
                    rd.o(BuildConfig.FLAVOR);
                }
                return a0Var;
            default:
                d3.l.a(lVar);
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
        }
    }
}
