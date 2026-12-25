package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class d4 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.c Q;

    public /* synthetic */ d4(r8.c cVar) {
        this.P = 1;
        rd rdVar = rd.f2111a;
        this.Q = cVar;
    }

    @Override // r8.a
    public final Object a() {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        r8.c cVar = this.Q;
        switch (i10) {
            case 0:
                cVar.g(BuildConfig.FLAVOR);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                rd rdVar = rd.f2111a;
                y7.o1 o1Var = (y7.o1) rd.E.getValue();
                String str = null;
                if (o1Var != null) {
                    try {
                        fe feVar = fe.f1630a;
                        String obj = a9.n.y0((String) rd.H.getValue()).toString();
                        if (obj.length() == 0) {
                            obj = e9.F1("My area", new Object[0], null, null, 28);
                        }
                        fe.A(obj, o1Var, (y7.o1) rd.G.getValue());
                        rd.e();
                    } catch (bj e) {
                        str = h7.i(e);
                    }
                }
                if (str != null) {
                    cVar.g(str);
                } else {
                    ka.a(0);
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                cVar.g(new h2.x2(1));
                return a0Var;
            default:
                cVar.g(new h2.x2(0));
                return a0Var;
        }
    }

    public /* synthetic */ d4(r8.c cVar, int i10) {
        this.P = i10;
        this.Q = cVar;
    }
}
