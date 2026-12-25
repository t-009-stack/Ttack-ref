package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class lg implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;

    public /* synthetic */ lg(k2.z0 z0Var, int i10) {
        this.P = i10;
        this.Q = z0Var;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.z0 z0Var = this.Q;
        switch (i10) {
            case 0:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case Logger.INFO /* 4 */:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 5:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 6:
                z0Var.setValue(null);
                return a0Var;
            case 7:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 8:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 11:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 12:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 13:
                z0Var.setValue(Boolean.valueOf(!((Boolean) z0Var.getValue()).booleanValue()));
                return a0Var;
            case 14:
                p.l(a9.n.x0(200000, (String) z0Var.getValue()));
                return a0Var;
            case j1.d.f4950h /* 15 */:
                p.f(a9.n.x0(400000, (String) z0Var.getValue()));
                return a0Var;
            case 16:
                z0Var.setValue(Boolean.valueOf(!((Boolean) z0Var.getValue()).booleanValue()));
                return a0Var;
            case 17:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 18:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 19:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 20:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 21:
                z0Var.setValue(hn.a((hn) z0Var.getValue(), null, null, Math.max(0.0d, ((hn) z0Var.getValue()).f1768d - 1), 0.0d, null, 55));
                return a0Var;
            case 22:
                z0Var.setValue(hn.a((hn) z0Var.getValue(), null, null, Math.min(999.0d, ((hn) z0Var.getValue()).f1768d + 1), 0.0d, null, 55));
                return a0Var;
            case 23:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 24:
                z0Var.setValue(null);
                return a0Var;
            case 25:
                UUID randomUUID = UUID.randomUUID();
                s8.j.e("randomUUID(...)", randomUUID);
                z0Var.setValue(new hn(randomUUID, BuildConfig.FLAVOR, gn.S, 1.0d, 0.0d, null));
                return a0Var;
            case 26:
                z0Var.setValue("from");
                return a0Var;
            case 27:
                z0Var.setValue("to");
                return a0Var;
            case 28:
                d9.b1 b1Var = (d9.b1) z0Var.getValue();
                if (b1Var != null) {
                    b1Var.e(null);
                }
                nm nmVar = nm.f1961a;
                nm.f();
                return a0Var;
            default:
                z0Var.setValue(BuildConfig.FLAVOR);
                return a0Var;
        }
    }
}
