package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class sl implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ hl Q;

    public /* synthetic */ sl(hl hlVar, int i10) {
        this.P = i10;
        this.Q = hlVar;
    }

    @Override // r8.a
    public final Object a() {
        il e;
        int i10 = this.P;
        boolean z3 = false;
        c8.a0 a0Var = c8.a0.f1343a;
        hl hlVar = this.Q;
        switch (i10) {
            case 0:
                if (hlVar.f()) {
                    hlVar.h();
                } else {
                    d9.p1 p1Var = hlVar.f1760u;
                    if (p1Var != null) {
                        p1Var.e(null);
                    }
                    hlVar.f1759t = true;
                    hlVar.f1744d.setValue(Boolean.TRUE);
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                cp cpVar = hlVar.c().f1498c;
                s8.j.f("v", cpVar);
                if (Math.asin(f2.e.j(cpVar.f1548c, -1.0d, 1.0d)) / 0.017453292519943295d < -25.0d) {
                    z3 = true;
                }
                return Boolean.valueOf(z3);
            case Logger.VERBOSE /* 2 */:
                hlVar.l(false);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                hlVar.m(null);
                return a0Var;
            case Logger.INFO /* 4 */:
                hlVar.f1748i.i(0.0d);
                return a0Var;
            case 5:
                k2.e1 e1Var = hlVar.f1748i;
                pl plVar = (pl) hlVar.f1749j.getValue();
                if (plVar != null && (e = hlVar.e()) != null) {
                    wc wcVar = wc.f2330a;
                    double a12 = ((e9.a1(plVar.b(e)) + e1Var.h()) - e9.a1(hlVar.c().f1498c)) % 360.0d;
                    if (a12 != 0.0d && Math.signum(a12) != Math.signum(360.0d)) {
                        a12 += 360.0d;
                    }
                    e1Var.i(wc.n(0.0d, a12));
                    ka.a(1);
                }
                return a0Var;
            default:
                hlVar.f1750k.i(0.0f);
                hlVar.k();
                return a0Var;
        }
    }
}
