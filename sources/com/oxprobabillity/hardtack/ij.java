package com.oxprobabillity.hardtack;

import android.print.PrintAttributes;
import android.print.PrintManager;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ij implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ gj Q;

    public /* synthetic */ ij(gj gjVar, int i10) {
        this.P = i10;
        this.Q = gjVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0002. Please report as an issue. */
    @Override // r8.a
    public final Object a() {
        String str;
        switch (this.P) {
            case 0:
                this.Q.R.goBack();
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                this.Q.R.findNext(false);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                this.Q.R.findNext(true);
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                d9.z.r(h7.f1718b, null, null, new xa(this.Q, null, 4), 3);
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                this.Q.m(-0.1d);
                return c8.a0.f1343a;
            case 5:
                this.Q.m(0.1d);
                return c8.a0.f1343a;
            case 6:
                gj gjVar = this.Q;
                k2.j1 j1Var = gjVar.S;
                MainActivity mainActivity = MainActivity.f1420k0;
                if (mainActivity != null) {
                    Object systemService = mainActivity.getSystemService("print");
                    s8.j.d("null cannot be cast to non-null type android.print.PrintManager", systemService);
                    ((PrintManager) systemService).print((String) j1Var.getValue(), gjVar.R.createPrintDocumentAdapter((String) j1Var.getValue()), new PrintAttributes.Builder().build());
                }
                return c8.a0.f1343a;
            case 7:
                this.Q.R.goBack();
                return c8.a0.f1343a;
            case 8:
                this.Q.R.goForward();
                return c8.a0.f1343a;
            case j1.d.f4947d /* 9 */:
                gj gjVar2 = this.Q;
                b8.y0 j7 = gjVar2.j();
                if (j7 == null || (str = j7.l()) == null) {
                    str = BuildConfig.FLAVOR;
                }
                gjVar2.l(str);
                return c8.a0.f1343a;
            default:
                this.Q.X.setValue(null);
                return c8.a0.f1343a;
        }
    }
}
