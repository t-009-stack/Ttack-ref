package com.oxprobabillity.hardtack;

import android.net.ConnectivityManager;
import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class pe implements r8.a {
    public final /* synthetic */ int P;

    public /* synthetic */ pe(int i10) {
        this.P = i10;
    }

    @Override // r8.a
    public final Object a() {
        Object obj;
        int i10 = this.P;
        int i11 = 2;
        y7.u uVar = null;
        boolean z3 = false;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                rd rdVar = rd.f2111a;
                rd.x(null);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                rd rdVar2 = rd.f2111a;
                rd.v(false);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                rd rdVar3 = rd.f2111a;
                rd.v(false);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                rd rdVar4 = rd.f2111a;
                fe feVar = fe.f1630a;
                if (fe.i().isEmpty()) {
                    uk.f2252a.getClass();
                    uk.f2268r.E(uk.f2253b[15], Boolean.TRUE);
                    rd.v(true);
                } else {
                    uk.f2252a.getClass();
                    uk.f2268r.E(uk.f2253b[15], Boolean.valueOf(!uk.h()));
                    ka.a(2);
                }
                return a0Var;
            case Logger.INFO /* 4 */:
                rd rdVar5 = rd.f2111a;
                rd.v(true);
                return a0Var;
            case 5:
                rd rdVar6 = rd.f2111a;
                rd.v(false);
                wc wcVar = wc.f2330a;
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
            case 6:
                rd rdVar7 = rd.f2111a;
                rd.x(null);
                return a0Var;
            case 7:
                return q9.q0.d("com.oxprobabillity.hardtack.ModuleKind", lf.values());
            case 8:
                wc wcVar2 = wc.f2330a;
                wc.a();
                return a0Var;
            case j1.d.f4947d /* 9 */:
                u9.p pVar = new u9.p();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                s8.j.f("unit", timeUnit);
                pVar.f8925r = v9.b.b(20L);
                s8.j.f("unit", timeUnit);
                pVar.f8926s = v9.b.b(40L);
                pVar.f8913f = true;
                pVar.f8911c.add(new Object());
                return new u9.q(pVar);
            case j1.d.f4948f /* 10 */:
                Object systemService = h7.g().getSystemService("connectivity");
                s8.j.d("null cannot be cast to non-null type android.net.ConnectivityManager", systemService);
                return (ConnectivityManager) systemService;
            case 11:
                go.a();
                return a0Var;
            case 12:
                go.a();
                return a0Var;
            case 13:
                if (go.c()) {
                    go.b();
                } else {
                    go.f1682a.setValue(fo.T);
                }
                return a0Var;
            case 14:
                ka.a(2);
                go.e();
                return a0Var;
            case j1.d.f4950h /* 15 */:
                qn.f2079b.setValue(Boolean.FALSE);
                return a0Var;
            case 16:
                qn.f2079b.setValue(Boolean.TRUE);
                return a0Var;
            case 17:
                ka.a(2);
                go.e();
                return a0Var;
            case 18:
                if (go.c()) {
                    go.b();
                } else {
                    go.f1682a.setValue(fo.T);
                }
                return a0Var;
            case 19:
                if (go.d() == fo.P) {
                    go.b();
                } else {
                    go.a();
                }
                return a0Var;
            case 20:
                go.b();
                return a0Var;
            case 21:
                return new q9.d(di.f1565a, 0);
            case 22:
                return new q9.d(ai.f1452a, 0);
            case 23:
                try {
                    r9.q qVar = h7.f1719c;
                    String a10 = ym.a("Data/phrases.json");
                    qVar.getClass();
                    obj = (ji) qVar.a(a10, ji.Companion.serializer());
                } catch (Throwable th) {
                    obj = za.b.d(th);
                }
                ji jiVar = new ji();
                boolean z10 = obj instanceof c8.l;
                Object obj2 = obj;
                if (z10) {
                    obj2 = jiVar;
                }
                return (ji) obj2;
            case 24:
                return new q9.d(gi.f1674a, 0);
            case 25:
                q9.c1 c1Var = q9.c1.f7711a;
                return new q9.h0(c1Var, c1Var);
            case 26:
                q9.c1 c1Var2 = q9.c1.f7711a;
                return new q9.h0(c1Var2, c1Var2);
            case 27:
                k2.j1 j1Var = ui.f2238a;
                nb nbVar = nb.f1948a;
                List<ab> e = nb.e();
                nb.o(d8.o.u0(nb.d(), d8.o.K0(e)));
                nb.n();
                for (ab abVar : e) {
                    k2.j1 j1Var2 = g1.f1654a;
                    g1.a(abVar.f1444a.f1994a);
                }
                b8 b8Var = b8.f1465a;
                List k10 = b8.k();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : k10) {
                    if (((o7) obj3).d()) {
                        arrayList.add(obj3);
                    }
                }
                b8.w(arrayList);
                b8.v();
                b8.r();
                uk.f2252a.getClass();
                uk.p(BuildConfig.FLAVOR);
                if (!ui.o(uk.a())) {
                    uk.f2264n.E(uk.f2253b[11], "phone");
                }
                fe feVar2 = fe.f1630a;
                if (fe.f()) {
                    uk.o(uk.a());
                    fe.w();
                }
                return a0Var;
            case 28:
                fe feVar3 = fe.f1630a;
                if (fe.f()) {
                    k2.j1 j1Var3 = ui.f2238a;
                    uk.f2252a.getClass();
                    if (ui.o(uk.f())) {
                        d9.z.r(h7.f1718b, null, null, new g0(i11, z3 ? 1 : 0, 8), 3);
                    }
                }
                return a0Var;
            default:
                return h7.g().getSharedPreferences("hardtack", 0);
        }
    }
}
