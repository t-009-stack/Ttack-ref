package com.oxprobabillity.hardtack;

import android.net.nsd.NsdServiceInfo;
import com.github.luben.zstd.BuildConfig;
import java.util.Locale;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class kn implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ kn(h2.z0 z0Var, i2.w wVar, i2.d0 d0Var, Locale locale, k2.z0 z0Var2) {
        this.P = 1;
        this.R = z0Var;
        this.S = wVar;
        this.T = d0Var;
        this.U = locale;
        this.Q = z0Var2;
    }

    @Override // r8.a
    public final Object a() {
        String str;
        switch (this.P) {
            case 0:
                String str2 = (String) this.R;
                String str3 = (String) this.S;
                k2.z0 z0Var = (k2.z0) this.Q;
                k2.z0 z0Var2 = (k2.z0) this.T;
                k2.z0 z0Var3 = (k2.z0) this.U;
                d9.b1 b1Var = (d9.b1) z0Var.getValue();
                if (b1Var != null) {
                    b1Var.e(null);
                }
                z0Var.setValue(null);
                uk.f2252a.getClass();
                cc.a aVar = uk.f2273w;
                y8.d[] dVarArr = uk.f2253b;
                aVar.E(dVarArr[20], str2);
                uk.f2274x.E(dVarArr[21], str3);
                if (((String) z0Var2.getValue()).length() > 0) {
                    String str4 = (String) z0Var3.getValue();
                    z0Var3.setValue((String) z0Var2.getValue());
                    z0Var2.setValue(str4);
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                h2.z0 z0Var4 = (h2.z0) this.R;
                i2.w wVar = (i2.w) this.S;
                i2.d0 d0Var = (i2.d0) this.T;
                Locale locale = (Locale) this.U;
                k2.z0 z0Var5 = (k2.z0) this.Q;
                if (((n4.v) z0Var5.getValue()).f6871a.Q.length() > 0) {
                    str = z0Var4.a(wVar.c(((n4.v) z0Var5.getValue()).f6871a.Q, d0Var.f4572c, locale), locale);
                } else {
                    str = BuildConfig.FLAVOR;
                }
                return k2.s.x(str);
            case Logger.VERBOSE /* 2 */:
                return new h2.r2((Long) this.R, (Long) this.S, (x8.d) this.Q, 0, (h2.j5) this.T, (Locale) this.U);
            default:
                z7.b0 b0Var = (z7.b0) this.S;
                z7.z zVar = (z7.z) this.Q;
                NsdServiceInfo nsdServiceInfo = (NsdServiceInfo) this.T;
                String str5 = (String) this.R;
                z7.u uVar = (z7.u) this.U;
                if (b0Var.f10627g == zVar && !s8.j.b(nsdServiceInfo.getServiceName(), str5)) {
                    z7.z zVar2 = b0Var.f10627g;
                    if (zVar2 != null) {
                        try {
                            b0Var.f10624c.unregisterService(zVar2);
                        } catch (Exception unused) {
                        }
                    }
                    b0Var.f10627g = null;
                    uVar.a();
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ kn(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i10) {
        this.P = i10;
        this.R = obj;
        this.S = obj2;
        this.Q = obj3;
        this.T = obj4;
        this.U = obj5;
    }

    public /* synthetic */ kn(z7.b0 b0Var, z7.z zVar, NsdServiceInfo nsdServiceInfo, String str, z7.u uVar) {
        this.P = 3;
        this.S = b0Var;
        this.Q = zVar;
        this.T = nsdServiceInfo;
        this.R = str;
        this.U = uVar;
    }
}
