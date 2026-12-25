package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class z9 {

    /* renamed from: a, reason: collision with root package name */
    public static final ArrayList f2436a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile cc.a f2437b;

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f2438c;

    static {
        List<String> K = z.c.K("first-aid", "water", "food", "shelter-fire", "navigation-signals", "disasters", "power-comms", "people");
        ArrayList arrayList = new ArrayList(d8.p.T(K, 10));
        for (String str : K) {
            r9.q qVar = h7.f1719c;
            c8.o oVar = ym.f2412a;
            String a10 = ym.a("Guides/" + str + ".json");
            qVar.getClass();
            arrayList.add((y9) qVar.a(a10, y9.Companion.serializer()));
        }
        f2436a = arrayList;
        List list = jb.f1817a;
        f2437b = new cc.a(arrayList, !jb.f().f1657a.equals("en"));
        ArrayList arrayList2 = new ArrayList(d8.p.T(arrayList, 10));
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            arrayList2.add(((y9) obj).f2398a);
        }
        f2438c = arrayList2;
    }

    public static r9 a(String str) {
        s8.j.f("id", str);
        return (r9) ((LinkedHashMap) f2437b.f1402c).get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v3, types: [c8.j] */
    public static List b(int i10, String str) {
        double d10;
        double d11;
        double d12;
        s8.j.f("text", str);
        ArrayList f10 = hp.f(str);
        ArrayList arrayList = new ArrayList();
        int size = f10.size();
        int i11 = 0;
        while (i11 < size) {
            Object obj = f10.get(i11);
            i11++;
            if (!hp.d((String) obj)) {
                arrayList.add(obj);
            }
        }
        String t3 = e2.a.t(" ", d8.o.n0(f10, " ", null, null, null, 62), " ");
        if (arrayList.isEmpty()) {
            return d8.v.P;
        }
        List<v9> list = (List) ((c8.o) f2437b.e).getValue();
        ArrayList arrayList2 = new ArrayList();
        for (v9 v9Var : list) {
            int size2 = arrayList.size();
            int i12 = 0;
            double d13 = 0.0d;
            int i13 = 0;
            while (i13 < size2) {
                Object obj2 = arrayList.get(i13);
                i13++;
                String str2 = (String) obj2;
                double d14 = d13;
                double c10 = (c(str2, v9Var.f2305d) * 0.6d) + Math.max(c(str2, v9Var.f2304c) * 4, 3 * c(str2, v9Var.e)) + (c(str2, v9Var.f2303b) * 5);
                if (c10 > 0.0d) {
                    i12++;
                }
                d13 = d14 + c10;
            }
            double d15 = d13;
            Double d16 = null;
            if (i12 != 0) {
                Iterator it = v9Var.f2306f.iterator();
                if (it.hasNext()) {
                    c8.j jVar = (c8.j) it.next();
                    String str3 = (String) jVar.P;
                    List<String> list2 = (List) jVar.Q;
                    if (a9.n.V(t3, str3, false)) {
                        d10 = 9.0d;
                    } else {
                        if (list2.size() > 1) {
                            if (!list2.isEmpty()) {
                                for (String str4 : list2) {
                                    if (!arrayList.isEmpty()) {
                                        int size3 = arrayList.size();
                                        int i14 = 0;
                                        while (i14 < size3) {
                                            Object obj3 = arrayList.get(i14);
                                            i14++;
                                            String str5 = (String) obj3;
                                            if (s8.j.b(str5, str4) || hp.e(str5, str4)) {
                                            }
                                        }
                                    }
                                }
                            }
                            d10 = 6.0d;
                        }
                        d10 = 0.0d;
                        break;
                    }
                    while (it.hasNext()) {
                        c8.j jVar2 = (c8.j) it.next();
                        String str6 = (String) jVar2.P;
                        List<String> list3 = (List) jVar2.Q;
                        if (a9.n.V(t3, str6, false)) {
                            d11 = 9.0d;
                        } else {
                            if (list3.size() > 1) {
                                if (!list3.isEmpty()) {
                                    for (String str7 : list3) {
                                        if (!arrayList.isEmpty()) {
                                            int size4 = arrayList.size();
                                            int i15 = 0;
                                            while (i15 < size4) {
                                                Object obj4 = arrayList.get(i15);
                                                i15++;
                                                String str8 = (String) obj4;
                                                if (s8.j.b(str8, str7) || hp.e(str8, str7)) {
                                                }
                                            }
                                        }
                                    }
                                }
                                d11 = 6.0d;
                            }
                            d11 = 0.0d;
                            break;
                        }
                        d10 = Math.max(d10, d11);
                    }
                    d16 = Double.valueOf(d10);
                }
                if (d16 != null) {
                    d12 = d16.doubleValue();
                } else {
                    d12 = 0.0d;
                }
                d16 = new c8.j(v9Var.f2302a, Double.valueOf(((d15 * i12) / arrayList.size()) + d12));
            }
            if (d16 != null) {
                arrayList2.add(d16);
            }
        }
        return d8.o.C0(d8.o.A0(arrayList2, new w0(7)), i10);
    }

    public static final double c(String str, Set set) {
        if (set.contains(str)) {
            return 1.0d;
        }
        if (str.length() >= 3) {
            Set<String> set2 = set;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                for (String str2 : set2) {
                    if (!a9.u.R(str2, str, false)) {
                        if ((str.length() > 4 && str2.length() > 3 && a9.u.R(str, str2, false)) || hp.e(str, str2)) {
                            return 0.7d;
                        }
                    } else {
                        return 0.7d;
                    }
                }
                return 0.0d;
            }
            return 0.0d;
        }
        return 0.0d;
    }
}
