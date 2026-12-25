package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.Calendar;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class nj implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;

    public /* synthetic */ nj(k2.z0 z0Var, int i10) {
        this.P = i10;
        this.Q = z0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        Long l10;
        i4.g gVar;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        k2.z0 z0Var = this.Q;
        switch (i10) {
            case 0:
                String str = (String) obj;
                s8.j.f("it", str);
                z0Var.setValue(str);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                String str2 = (String) obj;
                s8.j.f("it", str2);
                z0Var.setValue(str2);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                String str3 = (String) obj;
                s8.j.f("it", str3);
                z0Var.setValue(hn.a((hn) z0Var.getValue(), str3, null, 0.0d, 0.0d, null, 61));
                return a0Var;
            case Logger.DEBUG /* 3 */:
                Long l11 = (Long) obj;
                l11.getClass();
                z0Var.setValue(hn.a((hn) z0Var.getValue(), null, null, 0.0d, 0.0d, l11, 31));
                return a0Var;
            case Logger.INFO /* 4 */:
                z0Var.setValue(hn.a((hn) z0Var.getValue(), null, (gn) gn.U.get(((Integer) obj).intValue()), 0.0d, 0.0d, null, 59));
                return a0Var;
            case 5:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                hn hnVar = (hn) z0Var.getValue();
                if (booleanValue) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.add(1, 1);
                    l10 = Long.valueOf(calendar.getTimeInMillis());
                } else {
                    l10 = null;
                }
                z0Var.setValue(hn.a(hnVar, null, null, 0.0d, 0.0d, l10, 31));
                return a0Var;
            case 6:
                String str4 = (String) obj;
                s8.j.f("it", str4);
                z0Var.setValue(str4);
                return a0Var;
            case 7:
                z0Var.setValue((d2.x) obj);
                return a0Var;
            case 8:
                Float f10 = (Float) obj;
                f10.getClass();
                return Float.valueOf(((Number) ((r8.c) z0Var.getValue()).g(f10)).floatValue());
            case j1.d.f4947d /* 9 */:
                f4.a0 a0Var2 = (f4.a0) obj;
                if (!a9.n.h0((CharSequence) z0Var.getValue())) {
                    String str5 = (String) z0Var.getValue();
                    y8.d[] dVarArr = f4.x.f3704a;
                    a0Var2.a(f4.v.L, str5);
                }
                return a0Var;
            case j1.d.f4948f /* 10 */:
                z0Var.setValue((v3.u) obj);
                return a0Var;
            case 11:
                c2.s sVar = (c2.s) obj;
                if (sVar.f1271c) {
                    gVar = sVar.f1270b;
                } else {
                    gVar = sVar.f1269a;
                }
                z0Var.setValue(gVar);
                return a0Var;
            case 12:
                List list = (List) obj;
                if (z0Var != null) {
                    z0Var.setValue(list);
                }
                return a0Var;
            case 13:
                ((r8.c) z0Var.getValue()).g((e3.b) obj);
                return a0Var;
            case 14:
                z0Var.setValue((v3.u) obj);
                return a0Var;
            case j1.d.f4950h /* 15 */:
                z0Var.setValue((v3.u) obj);
                return a0Var;
            default:
                z0Var.setValue((v3.u) obj);
                return a0Var;
        }
    }
}
