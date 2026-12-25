package com.oxprobabillity.hardtack;

import android.content.Intent;
import android.os.Build;
import com.github.luben.zstd.BuildConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i3 implements r8.a {
    public final /* synthetic */ int P;

    public /* synthetic */ i3(int i10) {
        this.P = i10;
    }

    @Override // r8.a
    public final Object a() {
        Object obj;
        List J;
        int i10 = this.P;
        int i11 = 1;
        y7.u uVar = null;
        boolean z3 = false;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                h2 h2Var = h2.f1698a;
                if (Build.VERSION.SDK_INT >= 31) {
                    J = z.c.K("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE");
                } else {
                    J = z.c.J("android.permission.ACCESS_FINE_LOCATION");
                }
                e9.y1(J, new b9.f(19));
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                p.h(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"));
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                return k2.s.x(BuildConfig.FLAVOR);
            case Logger.DEBUG /* 3 */:
                k2.v2 v2Var = w5.f2323a;
                return a0Var;
            case Logger.INFO /* 4 */:
                return new ag(new s4(i11), null);
            case 5:
                h0 h0Var = h0.f1687a;
                k2.j1 j1Var = h0.e;
                j1Var.setValue(d8.v.P);
                c8.o oVar = ym.f2412a;
                ym.c("board.json", h7.f1719c.b(new q9.d(q0.Companion.serializer(), 0), (List) j1Var.getValue()));
                if (h0.a()) {
                    h0.d();
                }
                return a0Var;
            case 6:
                h0 h0Var2 = h0.f1687a;
                h0.e();
                return a0Var;
            case 7:
                h0 h0Var3 = h0.f1687a;
                h0.d();
                return a0Var;
            case 8:
                uk.f2252a.getClass();
                uk.H.E(uk.f2253b[31], Boolean.TRUE);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                p.j("https://x.com/0xProbabillity");
                uk.f2252a.getClass();
                uk.H.E(uk.f2253b[31], Boolean.TRUE);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                wc wcVar = wc.f2330a;
                wc.a();
                rd rdVar = rd.f2111a;
                y7.u i12 = wc.i();
                if (i12 == null) {
                    id idVar = rd.f2112b;
                    if (idVar != null) {
                        uVar = idVar.d();
                    }
                } else {
                    uVar = i12;
                }
                rd.b(uVar);
                return a0Var;
            case 11:
                uk.f2252a.getClass();
                uk.f2262l.E(uk.f2253b[9], Boolean.valueOf(!uk.l()));
                if (!uk.l()) {
                    nm nmVar = nm.f1961a;
                    nm.f();
                }
                return a0Var;
            case 12:
                k2.j1 j1Var2 = uf.f2235a;
                d9.p1 p1Var = uf.f2236b;
                if (p1Var != null) {
                    p1Var.e(null);
                }
                uk.f2252a.getClass();
                uk.p(BuildConfig.FLAVOR);
                uf.h(null);
                return a0Var;
            case 13:
                p.j("https://oxdev.net/hardtack/privacy");
                return a0Var;
            case 14:
                LinkedHashMap linkedHashMap = rk.f2144b;
                jn jnVar = jn.R;
                Object obj2 = linkedHashMap.get(jnVar);
                s8.j.c(obj2);
                ((om) obj2).c();
                rk.d(jnVar);
                uk.f2252a.getClass();
                cc.a aVar = uk.f2255d;
                y8.d[] dVarArr = uk.f2253b;
                aVar.E(dVarArr[1], Boolean.TRUE);
                uk.f2254c.E(dVarArr[0], Boolean.FALSE);
                return a0Var;
            case j1.d.f4950h /* 15 */:
                w2.p pVar = j7.f1810a;
                j7.a(x5.I);
                return a0Var;
            case 16:
                k2.j1 j1Var3 = rk.f2143a;
                rk.e(new ge(bg.U));
                return a0Var;
            case 17:
                HardtackApp hardtackApp = h7.f1717a;
                return d8.x.P;
            case 18:
                return q9.q0.d("com.oxprobabillity.hardtack.DownloadItem.State", n7.values());
            case 19:
                return new q9.d(q9.f0.f7724a, 1);
            case 20:
                return new q9.h0(q9.f0.f7724a, q9.l0.f7754a);
            case 21:
                b8 b8Var = b8.f1465a;
                d9.p1 p1Var2 = b8.f1472i;
                if (p1Var2 != null) {
                    p1Var2.e(null);
                }
                b8.f1472i = d9.z.r(h7.f1718b, null, null, new g0(2, z3 ? 1 : 0, 5), 3);
                return a0Var;
            case 22:
                try {
                    r9.q qVar = h7.f1719c;
                    String a10 = ym.a("Data/emergency.json");
                    qVar.getClass();
                    obj = (Map) qVar.a(a10, new q9.h0(q9.c1.f7711a, f8.Companion.serializer()));
                } catch (Throwable th) {
                    obj = za.b.d(th);
                }
                boolean z10 = obj instanceof c8.l;
                Object obj3 = obj;
                if (z10) {
                    obj3 = d8.w.P;
                }
                return (Map) obj3;
            case 23:
                return new q9.d(oh.f2009a, 0);
            case 24:
                return new q9.d(t8.f2214a, 0);
            case 25:
                return new q9.d(w8.f2324a, 0);
            case 26:
                return new q9.d(q9.c1.f7711a, 0);
            case 27:
                return new q9.d(h9.f1723a, 0);
            case 28:
                return new q9.d(q9.c1.f7711a, 0);
            default:
                return new q9.d(o9.f1988a, 0);
        }
    }
}
