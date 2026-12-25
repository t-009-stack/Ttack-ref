package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class t6 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;

    public /* synthetic */ t6(k2.z0 z0Var, int i10) {
        this.P = i10;
        this.Q = z0Var;
    }

    @Override // r8.a
    public final Object a() {
        String m10;
        switch (this.P) {
            case 0:
                this.Q.setValue("country");
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                this.Q.setValue("units");
                break;
            case Logger.VERBOSE /* 2 */:
                this.Q.setValue(null);
                break;
            case Logger.DEBUG /* 3 */:
                this.Q.setValue(BuildConfig.FLAVOR);
                break;
            case Logger.INFO /* 4 */:
                this.Q.setValue("day");
                break;
            case 5:
                this.Q.setValue("time");
                break;
            case 6:
                this.Q.setValue(BuildConfig.FLAVOR);
                break;
            case 7:
                this.Q.setValue(BuildConfig.FLAVOR);
                break;
            case 8:
                k2.z0 z0Var = this.Q;
                if (a9.u.R((String) z0Var.getValue(), "-", false)) {
                    m10 = a9.n.X(1, (String) z0Var.getValue());
                } else {
                    m10 = a1.a.m("-", (String) z0Var.getValue());
                }
                z0Var.setValue(m10);
                break;
            case j1.d.f4947d /* 9 */:
                this.Q.setValue(Boolean.FALSE);
                break;
            case j1.d.f4948f /* 10 */:
                this.Q.setValue(null);
                break;
            case 11:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 12:
                this.Q.setValue(null);
                break;
            case 13:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 14:
                this.Q.setValue(Boolean.TRUE);
                break;
            case j1.d.f4950h /* 15 */:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 16:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 17:
                this.Q.setValue(null);
                break;
            case 18:
                this.Q.setValue(null);
                break;
            case 19:
                this.Q.setValue(null);
                break;
            case 20:
                this.Q.setValue(Boolean.valueOf(!((Boolean) r3.getValue()).booleanValue()));
                break;
            case 21:
                this.Q.setValue(null);
                break;
            case 22:
                this.Q.setValue(null);
                break;
            case 23:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 24:
                this.Q.setValue(Boolean.FALSE);
                break;
            case 25:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 26:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 27:
                this.Q.setValue(Boolean.TRUE);
                break;
            case 28:
                this.Q.setValue(Boolean.valueOf(!((Boolean) r3.getValue()).booleanValue()));
                break;
            default:
                this.Q.setValue(Boolean.FALSE);
                break;
        }
        return c8.a0.f1343a;
    }
}
