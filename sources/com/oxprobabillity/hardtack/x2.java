package com.oxprobabillity.hardtack;

import android.app.NotificationManager;
import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class x2 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    public /* synthetic */ x2(String str) {
        this.P = 0;
        h2 h2Var = h2.f1698a;
        this.Q = str;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        String str = this.Q;
        switch (i10) {
            case 0:
                h2 h2Var = h2.f1698a;
                s8.j.f("$this$DisposableEffect", (k2.i0) obj);
                h2.f1708l.setValue(str);
                if (str != null) {
                    k2.j1 j1Var = h2.f1701d;
                    j1Var.setValue(d8.c0.L((Map) j1Var.getValue(), new c8.j(str, Long.valueOf(System.currentTimeMillis()))));
                    h2.s();
                    ((NotificationManager) h2.f1715s.getValue()).cancel("chat", str.hashCode());
                }
                return new c.b(str);
            case BuildConfig.VERSION_CODE /* 1 */:
                f4.a0 a0Var2 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var2);
                f4.x.c(a0Var2, str);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                f4.a0 a0Var3 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var3);
                f4.x.c(a0Var3, str);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                o7 o7Var = (o7) obj;
                s8.j.f("it", o7Var);
                return o7.a(o7Var, n7.T, 0L, null, null, this.Q, 0, 957);
            case Logger.INFO /* 4 */:
                f4.a0 a0Var4 = (f4.a0) obj;
                s8.j.f("$this$semantics", a0Var4);
                f4.x.c(a0Var4, str);
                return a0Var;
            case 5:
                f4.a0 a0Var5 = (f4.a0) obj;
                s8.j.f("$this$clearAndSetSemantics", a0Var5);
                f4.x.c(a0Var5, str);
                return a0Var;
            case 6:
                f4.a0 a0Var6 = (f4.a0) obj;
                f4.x.c(a0Var6, str);
                f4.x.f(a0Var6, 5);
                return a0Var;
            case 7:
                f4.x.c((f4.a0) obj, str);
                return a0Var;
            case 8:
                f4.a0 a0Var7 = (f4.a0) obj;
                f4.x.d(a0Var7, 0);
                f4.x.c(a0Var7, str);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                f4.a0 a0Var8 = (f4.a0) obj;
                i4.g gVar = new i4.g(str);
                y8.d[] dVarArr = f4.x.f3704a;
                a0Var8.a(f4.v.B, z.c.J(gVar));
                f4.x.f(a0Var8, 0);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                f4.a0 a0Var9 = (f4.a0) obj;
                i4.g gVar2 = new i4.g(str);
                y8.d[] dVarArr2 = f4.x.f3704a;
                a0Var9.a(f4.v.B, z.c.J(gVar2));
                f4.x.f(a0Var9, 0);
                return a0Var;
            case 11:
                f4.x.e((f4.a0) obj, str);
                return a0Var;
            case 12:
                f4.a0 a0Var10 = (f4.a0) obj;
                f4.x.d(a0Var10, 0);
                f4.x.c(a0Var10, str);
                return a0Var;
            case 13:
                f4.x.e((f4.a0) obj, str);
                return a0Var;
            case 14:
                f4.a0 a0Var11 = (f4.a0) obj;
                f4.x.c(a0Var11, str);
                f4.x.f(a0Var11, 5);
                return a0Var;
            case j1.d.f4950h /* 15 */:
                f4.a0 a0Var12 = (f4.a0) obj;
                f4.x.e(a0Var12, str);
                f4.x.k(a0Var12, 0.0f);
                return a0Var;
            case 16:
                f4.a0 a0Var13 = (f4.a0) obj;
                f4.x.f(a0Var13, 3);
                f4.x.c(a0Var13, str);
                return a0Var;
            case 17:
                f4.a0 a0Var14 = (f4.a0) obj;
                f4.x.j(a0Var14);
                f4.x.c(a0Var14, str);
                return a0Var;
            case 18:
                f4.x.c((f4.a0) obj, str);
                return a0Var;
            case 19:
                f4.x.c((f4.a0) obj, str);
                return a0Var;
            case 20:
                f4.a0 a0Var15 = (f4.a0) obj;
                f4.x.d(a0Var15, 1);
                f4.x.e(a0Var15, str);
                return a0Var;
            default:
                y8.d[] dVarArr3 = f4.x.f3704a;
                ((f4.a0) obj).a(f4.v.L, str);
                return a0Var;
        }
    }

    public /* synthetic */ x2(String str, int i10) {
        this.P = i10;
        this.Q = str;
    }
}
