package com.oxprobabillity.hardtack;

import android.app.LocaleManager;
import android.os.Build;
import android.os.LocaleList;
import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class v implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    public /* synthetic */ v(int i10, String str, boolean z3) {
        this.P = i10;
        this.Q = str;
    }

    @Override // r8.a
    public final Object a() {
        Iterable iterable;
        List J;
        List J2;
        LocaleList forLanguageTags;
        int i10 = this.P;
        int i11 = 1;
        c8.a0 a0Var = c8.a0.f1343a;
        String str = this.Q;
        switch (i10) {
            case 0:
                k2.j1 j1Var = l8.f1892a;
                l8.g(str);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                r rVar = r.f2083a;
                r.b(str);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                uk.f2252a.getClass();
                uk.f2259i.E(uk.f2253b[6], str);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                j7.a(new s2.d(new i2(str, i11), true, 355042852));
                return a0Var;
            case Logger.INFO /* 4 */:
                h2 h2Var = h2.f1698a;
                h2.x(str, false);
                return a0Var;
            case 5:
                h2 h2Var2 = h2.f1698a;
                h2.x(str, true);
                ka.a(1);
                return a0Var;
            case 6:
                h2 h2Var3 = h2.f1698a;
                h2.c(str, false);
                return a0Var;
            case 7:
                h2 h2Var4 = h2.f1698a;
                s8.j.f("n", str);
                String c10 = a8.e.c(str);
                if (c10.length() != 0) {
                    uk.f2252a.getClass();
                    uk.n(c10);
                    uk.D.E(uk.f2253b[27], Boolean.TRUE);
                    h2.q();
                    int i12 = Build.VERSION.SDK_INT;
                    if (i12 >= 33) {
                        iterable = z.c.J("android.permission.POST_NOTIFICATIONS");
                    } else {
                        iterable = d8.v.P;
                    }
                    if (i12 >= 31) {
                        J = z.c.K("android.permission.BLUETOOTH_SCAN", "android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_ADVERTISE");
                    } else {
                        J = z.c.J("android.permission.ACCESS_FINE_LOCATION");
                    }
                    e9.y1(d8.o.v0(J, iterable), new b9.f(20));
                }
                return a0Var;
            case 8:
                p.l(str);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                p.l(str);
                return a0Var;
            case j1.d.f4948f /* 10 */:
                k2.j1 j1Var2 = ui.f2238a;
                ui.c(str);
                ka.a(2);
                return a0Var;
            case 11:
                p.j(str);
                return a0Var;
            case 12:
                rk.f2146d.setValue(str);
                rk.d(jn.U);
                return a0Var;
            case 13:
                return k2.s.x(str);
            case 14:
                fe feVar = fe.f1630a;
                k2.j1 j1Var3 = ui.f2238a;
                return fe.a(ui.a(str));
            case j1.d.f4950h /* 15 */:
                ka.a(2);
                List list = jb.f1817a;
                LocaleManager d10 = jb.d();
                if (d10 != null && Build.VERSION.SDK_INT >= 33 && s8.j.b(str, "xa")) {
                    d10.setApplicationLocales(LocaleList.getEmptyLocaleList());
                }
                String str2 = BuildConfig.FLAVOR;
                if (d10 != null && Build.VERSION.SDK_INT >= 33 && !s8.j.b(str, "xa")) {
                    uk.f2252a.getClass();
                    uk.e.E(uk.f2253b[2], BuildConfig.FLAVOR);
                    if (str == null) {
                        forLanguageTags = LocaleList.getEmptyLocaleList();
                    } else {
                        forLanguageTags = LocaleList.forLanguageTags(str);
                    }
                    d10.setApplicationLocales(forLanguageTags);
                } else {
                    uk ukVar = uk.f2252a;
                    if (str != null) {
                        str2 = str;
                    }
                    ukVar.getClass();
                    uk.e.E(uk.f2253b[2], str2);
                }
                if (str == null) {
                    J2 = null;
                } else {
                    J2 = z.c.J(str);
                }
                jb.n(J2, 2);
                return a0Var;
            case 16:
                p.g(str);
                return a0Var;
            case 17:
                p.g(str);
                return a0Var;
            default:
                p.g(str);
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ v(String str, int i10) {
        this.P = i10;
        switch (i10) {
            case 6:
                h2 h2Var = h2.f1698a;
                break;
            default:
                r rVar = r.f2083a;
                break;
        }
        this.Q = str;
    }
}
