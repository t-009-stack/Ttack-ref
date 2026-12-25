package com.oxprobabillity.hardtack;

import android.hardware.SensorManager;
import android.location.LocationManager;
import android.os.Build;
import android.os.Vibrator;
import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class g9 implements r8.a {
    public final /* synthetic */ int P;

    public /* synthetic */ g9(int i10) {
        this.P = i10;
    }

    @Override // r8.a
    public final Object a() {
        Vibrator defaultVibrator;
        Object obj;
        Object obj2;
        int i10 = this.P;
        Object obj3 = d8.v.P;
        y7.u uVar = null;
        boolean z3 = false;
        int i11 = 0;
        boolean z10 = false;
        r4 = 0;
        int i12 = 0;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                return new q9.d(l9.f1895a, 0);
            case BuildConfig.VERSION_CODE /* 1 */:
                return new q9.d(q9.c1.f7711a, 0);
            case Logger.VERBOSE /* 2 */:
                return new q9.d(new q9.d(q9.c1.f7711a, 0), 0);
            case Logger.DEBUG /* 3 */:
                return new q9.d(f9.f1625a, 0);
            case Logger.INFO /* 4 */:
                nm nmVar = nm.f1961a;
                nm.f();
                return a0Var;
            case 5:
                if (Build.VERSION.SDK_INT >= 31) {
                    Object systemService = h7.g().getSystemService("vibrator_manager");
                    s8.j.d("null cannot be cast to non-null type android.os.VibratorManager", systemService);
                    defaultVibrator = a3.c.g(systemService).getDefaultVibrator();
                    return defaultVibrator;
                }
                Object systemService2 = h7.g().getSystemService("vibrator");
                s8.j.d("null cannot be cast to non-null type android.os.Vibrator", systemService2);
                return (Vibrator) systemService2;
            case 6:
                k2.j1 j1Var = rk.f2143a;
                rk.d(jn.S);
                return a0Var;
            case 7:
                k2.j1 j1Var2 = rk.f2143a;
                rk.e(ie.f1784a);
                return a0Var;
            case 8:
                w2.p pVar = j7.f1810a;
                j7.a(x5.f2359h);
                return a0Var;
            case j1.d.f4947d /* 9 */:
                k2.j1 j1Var3 = rk.f2143a;
                rk.e(new ge(bg.U));
                return a0Var;
            case j1.d.f4948f /* 10 */:
                k2.j1 j1Var4 = rk.f2143a;
                rk.e(new ge(bg.T));
                return a0Var;
            case 11:
                k2.j1 j1Var5 = g1.f1654a;
                g1.f1655b.setValue(obj3);
                c8.o oVar = ym.f2412a;
                ym.c("recent.json", h7.f1719c.b(new q9.d(f1.Companion.serializer(), 0), g1.b()));
                return a0Var;
            case 12:
                return new tk();
            case 13:
                List<eb> list = jb.f1817a;
                ArrayList arrayList = new ArrayList(d8.p.T(list, 10));
                for (eb ebVar : list) {
                    c8.o oVar2 = kb.f1870a;
                    arrayList.add(kb.a(a9.n.v0(ebVar.f1584a, '-')));
                }
                return d8.o.K0(arrayList);
            case 14:
                String[] iSOLanguages = Locale.getISOLanguages();
                s8.j.e("getISOLanguages(...)", iSOLanguages);
                int G = d8.c0.G(iSOLanguages.length);
                if (G < 16) {
                    G = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(G);
                int length = iSOLanguages.length;
                while (i11 < length) {
                    String str = iSOLanguages[i11];
                    try {
                        obj = Locale.forLanguageTag(str).getISO3Language();
                    } catch (Throwable th) {
                        obj = za.b.d(th);
                    }
                    if (obj instanceof c8.l) {
                        obj = str;
                    }
                    linkedHashMap.put((String) obj, str);
                    i11++;
                }
                return linkedHashMap;
            case j1.d.f4950h /* 15 */:
                nb nbVar = nb.f1948a;
                List d10 = nb.d();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : d10) {
                    k2.j1 j1Var6 = ui.f2238a;
                    if (ui.o(((ab) obj4).e)) {
                        arrayList2.add(obj4);
                    }
                }
                return arrayList2;
            case 16:
                nb nbVar2 = nb.f1948a;
                List d11 = nb.d();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj5 : d11) {
                    k2.j1 j1Var7 = ui.f2238a;
                    if (!ui.o(((ab) obj5).e)) {
                        arrayList3.add(obj5);
                    }
                }
                return arrayList3;
            case 17:
                return new dk();
            case 18:
                return new t1();
            case 19:
                return Boolean.valueOf(LlamaNative.a());
            case 20:
                int availableProcessors = Runtime.getRuntime().availableProcessors();
                x8.d T = f2.e.T(0, availableProcessors);
                ArrayList arrayList4 = new ArrayList();
                Iterator it = T.iterator();
                while (true) {
                    x8.c cVar = (x8.c) it;
                    if (cVar.R) {
                        try {
                            obj2 = Long.valueOf(Long.parseLong(a9.n.y0(o8.j.X(new File("/sys/devices/system/cpu/cpu" + cVar.nextInt() + "/cpufreq/cpuinfo_max_freq"))).toString()));
                        } catch (Throwable th2) {
                            obj2 = za.b.d(th2);
                        }
                        boolean z11 = obj2 instanceof c8.l;
                        Object obj6 = obj2;
                        if (z11) {
                            obj6 = null;
                        }
                        Long l10 = (Long) obj6;
                        if (l10 != null) {
                            arrayList4.add(l10);
                        }
                    } else {
                        if (arrayList4.size() != availableProcessors || ((Number) d8.o.s0(arrayList4)).longValue() >= ((Number) d8.o.r0(arrayList4)).longValue()) {
                            i12 = availableProcessors - 2;
                        } else if (!arrayList4.isEmpty()) {
                            int size = arrayList4.size();
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj7 = arrayList4.get(i13);
                                i13++;
                                if (((Number) obj7).longValue() > ((Number) d8.o.s0(arrayList4)).longValue() && (i12 = i12 + 1) < 0) {
                                    z.c.O();
                                    throw null;
                                }
                            }
                        }
                        return Integer.valueOf(f2.e.l(i12, 2, 6));
                    }
                }
                break;
            case 21:
                Object systemService3 = h7.g().getSystemService("location");
                s8.j.d("null cannot be cast to non-null type android.location.LocationManager", systemService3);
                return (LocationManager) systemService3;
            case 22:
                Object systemService4 = h7.g().getSystemService("sensor");
                s8.j.d("null cannot be cast to non-null type android.hardware.SensorManager", systemService4);
                return (SensorManager) systemService4;
            case 23:
                p.j("https://x.com/0xProbabillity");
                return a0Var;
            case 24:
                List list2 = md.f1917a;
                fe feVar = fe.f1630a;
                Integer valueOf = Integer.valueOf(fe.f1641m.h());
                if (fe.o() != null) {
                    z10 = true;
                }
                Boolean valueOf2 = Boolean.valueOf(z10);
                List l11 = fe.l();
                List n9 = fe.n();
                List m10 = fe.m();
                uk.f2252a.getClass();
                Boolean valueOf3 = Boolean.valueOf(uk.h());
                mh b10 = pn.b();
                rd rdVar = rd.f2111a;
                if (rd.i() != null) {
                    obj3 = (List) rd.f2118i.getValue();
                }
                Object obj8 = obj3;
                od odVar = (od) rd.f2120k.getValue();
                if (odVar != null) {
                    uVar = odVar.f1989a;
                }
                y7.c2 n10 = rd.n();
                nd ndVar = (nd) rd.f2113c.getValue();
                Boolean valueOf4 = Boolean.valueOf(rd.k());
                y7.c3 l12 = rd.l();
                wc wcVar = wc.f2330a;
                return z.c.K(valueOf, valueOf2, l11, n9, m10, valueOf3, b10, obj8, uVar, n10, ndVar, valueOf4, l12, Boolean.valueOf(wc.d()), wc.h(), wc.f());
            case 25:
                return new y7.a3(null, 7);
            case 26:
                return new y7.a3(new File(h7.g().getCacheDir(), "PhotoTileIndex"), 2);
            case 27:
                fe feVar2 = fe.f1630a;
                return a0Var;
            case 28:
                nb nbVar3 = nb.f1948a;
                nb.q();
                return a0Var;
            default:
                fe feVar3 = fe.f1630a;
                fe.q();
                d9.z.r(h7.f1718b, null, null, new ae(fe.j(), z3 ? 1 : 0, i11), 3);
                return a0Var;
        }
    }
}
