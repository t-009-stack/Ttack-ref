package a0;

import a8.d1;
import a8.f1;
import a8.l;
import android.content.SharedPreferences;
import android.location.LocationManager;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import b.b0;
import b.z;
import b1.e;
import b2.s;
import c.k;
import c2.t;
import c8.a0;
import c8.o;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.b8;
import com.oxprobabillity.hardtack.e9;
import com.oxprobabillity.hardtack.eo;
import com.oxprobabillity.hardtack.f2;
import com.oxprobabillity.hardtack.fe;
import com.oxprobabillity.hardtack.g1;
import com.oxprobabillity.hardtack.h7;
import com.oxprobabillity.hardtack.he;
import com.oxprobabillity.hardtack.ka;
import com.oxprobabillity.hardtack.l8;
import com.oxprobabillity.hardtack.nd;
import com.oxprobabillity.hardtack.o7;
import com.oxprobabillity.hardtack.od;
import com.oxprobabillity.hardtack.of;
import com.oxprobabillity.hardtack.ok;
import com.oxprobabillity.hardtack.om;
import com.oxprobabillity.hardtack.p;
import com.oxprobabillity.hardtack.p8;
import com.oxprobabillity.hardtack.pk;
import com.oxprobabillity.hardtack.q;
import com.oxprobabillity.hardtack.q9;
import com.oxprobabillity.hardtack.qn;
import com.oxprobabillity.hardtack.rd;
import com.oxprobabillity.hardtack.rk;
import com.oxprobabillity.hardtack.sd;
import com.oxprobabillity.hardtack.wc;
import com.oxprobabillity.hardtack.xi;
import com.oxprobabillity.hardtack.ym;
import d9.x;
import j1.d;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import k2.j1;
import org.maplibre.android.log.Logger;
import ra.h;
import s8.j;
import y7.f;
import y7.g;
import y7.u;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ a(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // r8.a
    public final Object a() {
        String str;
        Object a10;
        int i10 = this.P;
        int i11 = 1;
        a0 a0Var = a0.f1343a;
        Object obj = this.Q;
        switch (i10) {
            case 0:
                int ordinal = ((b) obj).a().ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal != 2) {
                            i11 = 3;
                            if (ordinal != 3) {
                                throw new RuntimeException();
                            }
                        } else {
                            i11 = 2;
                        }
                    }
                } else {
                    i11 = 0;
                }
                return Integer.valueOf(i11);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new h(((l) obj).f231a);
            case Logger.VERBOSE /* 2 */:
                d1 d1Var = (d1) obj;
                if (d1Var.f175g == null) {
                    d1Var.c();
                }
                return a0Var;
            case Logger.DEBUG /* 3 */:
                f1 f1Var = (f1) obj;
                r8.a aVar = f1Var.f198d;
                f1Var.f198d = null;
                if (aVar != null) {
                    aVar.a();
                }
                return a0Var;
            case Logger.INFO /* 4 */:
                return new z((b0) obj);
            case 5:
                return Float.valueOf(e.m(((x) obj).i()));
            case 6:
                Object systemService = ((View) ((s) obj).Q).getContext().getSystemService("input_method");
                j.d("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager", systemService);
                return (InputMethodManager) systemService;
            case 7:
                return new BaseInputConnection(((b2.z) obj).f777a, false);
            case 8:
                t tVar = (t) obj;
                tVar.f1289t0 = null;
                x3.l.m(tVar);
                x3.l.l(tVar);
                x3.l.k(tVar);
                return Boolean.TRUE;
            case d.f4947d /* 9 */:
                c2.x xVar = (c2.x) obj;
                xVar.f1310n0 = null;
                x3.l.m(xVar);
                x3.l.l(xVar);
                x3.l.k(xVar);
                return Boolean.TRUE;
            case d.f4948f /* 10 */:
                ((om) obj).a();
                return a0Var;
            case 11:
                p8 p8Var = (p8) obj;
                List list = pk.f2045a;
                String str2 = p8Var.f2037a;
                String str3 = p8Var.f2039c;
                String str4 = p8Var.f2038b;
                j1 j1Var = l8.f1892a;
                String e = l8.e();
                if (e == null || (str = l8.h(e)) == null) {
                    str = BuildConfig.FLAVOR;
                }
                pk.f2047c.setValue(new ok(64, str2, "answer", str3, str4, str));
                return a0Var;
            case 12:
                o oVar = ym.f2412a;
                ym.c("chat.json", h7.f1719c.b(f2.Companion.serializer(), (f2) obj));
                return a0Var;
            case 13:
                j1 j1Var2 = l8.f1892a;
                l8.g(((com.oxprobabillity.hardtack.a) obj).a().f1994a);
                ka.a(2);
                return a0Var;
            case 14:
                qn.b((q) obj);
                ka.a(2);
                return a0Var;
            case d.f4950h /* 15 */:
                k2.f1 f1Var2 = (k2.f1) obj;
                eo eoVar = eo.f1601a;
                if (!eo.d() && eo.b() == null) {
                    eo.f(f1Var2.h(), true);
                } else {
                    eo.g();
                }
                ka.a(0);
                return a0Var;
            case 16:
                p.j(((q9) obj).f2062b);
                return a0Var;
            case 17:
                return Integer.valueOf(((ArrayList) obj).size());
            case 18:
                f fVar = (f) obj;
                j1 j1Var3 = rk.f2143a;
                u uVar = fVar.e;
                String str5 = fVar.f10002b;
                if (str5 == null) {
                    str5 = e9.F1("Place", new Object[0], null, null, 28);
                }
                rk.e(new he(str5, uVar));
                return a0Var;
            case 19:
                b8 b8Var = b8.f1465a;
                String str6 = ((of) obj).f1994a;
                j.f("id", str6);
                o7 o10 = b8.o(str6);
                if (o10 != null) {
                    b8.y(str6);
                    b8.i(o10);
                    List k10 = b8.k();
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : k10) {
                        if (!j.b(((o7) obj2).f1979a.f1994a, str6)) {
                            arrayList.add(obj2);
                        }
                    }
                    b8.w(arrayList);
                    b8.v();
                    b8.r();
                }
                return a0Var;
            case 20:
                String[] strArr = {"*/*"};
                f.f fVar2 = ((k) obj).f1173y.f1161a;
                if (fVar2 != null) {
                    fVar2.D(strArr);
                    return a0Var;
                }
                throw new IllegalStateException("Launcher has not been initialized");
            case 21:
                g1.e((com.oxprobabillity.hardtack.f1) obj);
                return a0Var;
            case 22:
                ((Runnable) obj).run();
                return a0Var;
            case 23:
                rd rdVar = rd.f2111a;
                rd.d((od) obj);
                return a0Var;
            case 24:
                rd rdVar2 = rd.f2111a;
                rd.b((u) obj);
                return a0Var;
            case 25:
                r8.e eVar = (r8.e) obj;
                rd rdVar3 = rd.f2111a;
                wc wcVar = wc.f2330a;
                if (!wc.d()) {
                    wc.a();
                } else if (!((LocationManager) wc.f2336h.getValue()).isLocationEnabled()) {
                    eVar.e(e9.F1("Location is off", new Object[0], null, null, 28), e9.F1("Turn on Location in the quick settings of your phone. GPS works with no signal and no internet.", new Object[0], null, null, 28));
                } else if (wc.h() == null) {
                    eVar.e(e9.F1("No position yet", new Object[0], null, null, 28), e9.F1("GPS needs a view of the sky. The first time it can take a few minutes with no internet.", new Object[0], null, null, 28));
                } else {
                    j1 j1Var4 = rd.f2113c;
                    nd ndVar = (nd) j1Var4.getValue();
                    nd ndVar2 = nd.Q;
                    if (ndVar == ndVar2) {
                        ndVar2 = nd.R;
                    }
                    j1Var4.setValue(ndVar2);
                }
                return a0Var;
            case 26:
                sd sdVar = (sd) obj;
                fe feVar = fe.f1630a;
                g gVar = sdVar.f2174a;
                boolean z3 = sdVar.f2175b;
                j.f("r", gVar);
                fe.z(gVar, null, z3);
                return a0Var;
            case 27:
                cc.a aVar2 = (cc.a) obj;
                SharedPreferences b10 = xi.b();
                String str7 = (String) aVar2.f1400a;
                r8.a aVar3 = (r8.a) aVar2.f1401b;
                if (b10.contains(str7)) {
                    a10 = ((r8.f) aVar2.f1402c).c(xi.b(), str7, aVar3.a());
                } else {
                    a10 = aVar3.a();
                }
                return k2.s.x(a10);
            default:
                p.k((File) obj, "application/pdf");
                return a0Var;
        }
    }

    public /* synthetic */ a(od odVar) {
        this.P = 23;
        rd rdVar = rd.f2111a;
        this.Q = odVar;
    }

    public /* synthetic */ a(r8.e eVar) {
        this.P = 25;
        rd rdVar = rd.f2111a;
        this.Q = eVar;
    }

    public /* synthetic */ a(u uVar) {
        this.P = 24;
        rd rdVar = rd.f2111a;
        this.Q = uVar;
    }
}
