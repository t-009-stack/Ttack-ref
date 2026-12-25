package com.oxprobabillity.hardtack;

import android.app.NotificationManager;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class u implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ k2.z0 Q;

    public /* synthetic */ u(int i10, k2.z0 z0Var, boolean z3) {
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
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                z0Var.setValue(null);
                return a0Var;
            case Logger.INFO /* 4 */:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 5:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 6:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 7:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 8:
                h2 h2Var = h2.f1698a;
                uk.f2252a.getClass();
                uk.D.E(uk.f2253b[27], Boolean.FALSE);
                a8.j0 j0Var = h2.f1709m;
                if (j0Var != null) {
                    j0Var.f217f.c(new a8.s(j0Var, 1));
                }
                h2.u(false);
                dp dpVar = dp.f1581a;
                dp.a().delete();
                try {
                    ((KeyStore) dp.f1582b.getValue()).deleteEntry("hardtack-chat");
                } catch (Throwable th) {
                    za.b.d(th);
                }
                new File(ym.b(), "mesh.bin").delete();
                d8.w wVar = d8.w.P;
                h2.t(wVar);
                h2.f1700c.setValue(wVar);
                h2.f1701d.setValue(wVar);
                uk.f2252a.getClass();
                uk.n(BuildConfig.FLAVOR);
                h2.f1705i.setValue(BuildConfig.FLAVOR);
                h2.f1706j.setValue(null);
                h2.f1707k.setValue(null);
                h2.d(new b1.v1(17));
                ((NotificationManager) h2.f1715s.getValue()).cancelAll();
                NearbyService nearbyService = NearbyService.P;
                e9.H1();
                z0Var.setValue(BuildConfig.FLAVOR);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                z0Var.setValue(Boolean.FALSE);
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
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 14:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case j1.d.f4950h /* 15 */:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 16:
                ka.a(0);
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 17:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 18:
                h0 h0Var = h0.f1687a;
                String obj = a9.n.y0((String) z0Var.getValue()).toString();
                s8.j.f("t", obj);
                v0 v0Var = h0.f1694i;
                if (v0Var != null) {
                    v0Var.f(new q0(System.currentTimeMillis(), e9.F1("Host", new Object[0], "the person who shares", null, 24), obj));
                }
                z0Var.setValue(BuildConfig.FLAVOR);
                return a0Var;
            case 19:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 20:
                z0Var.setValue(Boolean.TRUE);
                return a0Var;
            case 21:
                z0Var.setValue(Boolean.FALSE);
                return a0Var;
            case 22:
                z8 z8Var = (z8) z0Var.getValue();
                String str = z8Var.f2433f;
                ArrayList a10 = z.c.a(e9.F1("FAMILY PLAN", new Object[0], null, null, 28), e9.F1("Meet near home: {0}", new Object[]{z8Var.f2429a}, null, null, 28), e9.F1("Meet out of the area: {0}", new Object[]{z8Var.f2430b}, null, null, 28), e9.F1("Contact out of town: {0} {1}", new Object[]{z8Var.f2431c, z8Var.f2432d}, null, null, 28));
                String str2 = z8Var.e;
                if (str2.length() > 0) {
                    a10.add(e9.F1("Radio: {0}", new Object[]{str2}, null, null, 28));
                }
                List<v8> list = z8Var.f2434g;
                ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
                for (v8 v8Var : list) {
                    arrayList.add(v8Var.f2300b + ": " + v8Var.f2301c);
                }
                d8.t.W(arrayList, a10);
                if (str.length() > 0) {
                    a10.add(str);
                }
                p.l(d8.o.n0(a10, "\n", null, null, null, 62));
                return a0Var;
            case 23:
                z8 z8Var2 = (z8) z0Var.getValue();
                List list2 = ((z8) z0Var.getValue()).f2434g;
                UUID randomUUID = UUID.randomUUID();
                s8.j.e("randomUUID(...)", randomUUID);
                x5.M(z0Var, z8.a(z8Var2, null, null, null, null, null, null, d8.o.w0(list2, new v8(randomUUID, BuildConfig.FLAVOR, BuildConfig.FLAVOR)), null, 191));
                return a0Var;
            case 24:
                z0Var.setValue(Boolean.valueOf(!((Boolean) z0Var.getValue()).booleanValue()));
                return a0Var;
            case 25:
                z0Var.setValue(Boolean.valueOf(!x5.N(z0Var)));
                return a0Var;
            case 26:
                z0Var.setValue(null);
                return a0Var;
            case 27:
                z0Var.setValue(null);
                return a0Var;
            case 28:
                z0Var.setValue(null);
                return a0Var;
            default:
                z0Var.setValue("language");
                return a0Var;
        }
    }

    public /* synthetic */ u(k2.z0 z0Var, int i10) {
        this.P = i10;
        switch (i10) {
            case 18:
                h0 h0Var = h0.f1687a;
                break;
            default:
                h2 h2Var = h2.f1698a;
                break;
        }
        this.Q = z0Var;
    }
}
