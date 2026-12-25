package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.w0;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final y0 f2389a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final a9.l f2390b = new a9.l("^(.+?)_([a-z]{2,3}(?:-[a-z]+)?)_(.+)$");

    public static final int a(y0 y0Var, String str) {
        String str2;
        a9.j a10 = f2390b.a(str);
        if (a10 != null) {
            str2 = (String) ((a9.h) a10.a()).get(2);
        } else {
            str2 = null;
        }
        if (str2 == null) {
            str2 = BuildConfig.FLAVOR;
        }
        if (!a9.n.W(str2, '-')) {
            return 0;
        }
        if (!a9.u.J(str2, "-hant") && !a9.u.J(str2, "-tw")) {
            return 2;
        }
        return 1;
    }

    public static String c() {
        uk.f2252a.getClass();
        if (xi.b().contains("readingLanguage") && !s8.j.b(uk.g(), "eng")) {
            return uk.g();
        }
        List list = jb.f1817a;
        return jb.a();
    }

    public static String d(of ofVar) {
        s8.j.f("source", ofVar);
        return e(f(ofVar));
    }

    public static String e(List list) {
        if (list.isEmpty() || list.equals(z.c.J("mul"))) {
            return null;
        }
        if (list.size() > 3) {
            return e9.F1("{0} languages", new Object[]{Integer.valueOf(list.size())}, null, null, 28);
        }
        return d8.o.n0(list, ", ", null, null, new b9.f(17), 30);
    }

    public static List f(of ofVar) {
        String str;
        String str2;
        s8.j.f("source", ofVar);
        if (ofVar.f1995b == lf.R) {
            List q02 = a9.n.q0(ofVar.f1994a, new char[]{':'}, 6);
            if (q02.size() == 3 && s8.j.b(q02.get(0), "zim")) {
                p1 p1Var = p1.f2026a;
                s1 s1Var = (s1) d8.o.j0(p1.a((String) q02.get(1)));
                if (s1Var != null) {
                    ArrayList d10 = s1Var.d();
                    if (d10.isEmpty()) {
                        d10 = null;
                    }
                    if (d10 != null) {
                        return d10;
                    }
                }
            }
            if (q02.size() == 3) {
                str = (String) q02.get(1);
            } else {
                str = ofVar.f2001i;
            }
            a9.j a10 = f2390b.a(str);
            if (a10 != null && (str2 = (String) ((a9.h) a10.a()).get(2)) != null) {
                String v0 = a9.n.v0(str2, '-');
                if (v0.equals("mul")) {
                    return z.c.J("mul");
                }
                return z.c.J(kb.a(v0));
            }
        }
        return d8.v.P;
    }

    public static List g(Collection collection) {
        s8.j.f("codes", collection);
        List list = jb.f1817a;
        Collator collator = Collator.getInstance(jb.f().f1658b);
        Collection<String> collection2 = collection;
        ArrayList arrayList = new ArrayList(d8.p.T(collection2, 10));
        for (String str : collection2) {
            p1 p1Var = p1.f2026a;
            arrayList.add(new c8.j(str, p1.f(str)));
        }
        final w0 w0Var = new w0(0);
        s8.j.c(collator);
        final x0 x0Var = new x0(collator, 0);
        return d8.o.A0(arrayList, new Comparator() { // from class: f8.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int compare = w0.this.compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                return x0Var.compare(obj, obj2);
            }
        });
    }

    public static ArrayList i(String str) {
        c8.j jVar;
        s8.j.f("language", str);
        nb nbVar = nb.f1948a;
        ArrayList v0 = d8.o.v0(nb.f(), nb.e());
        ArrayList arrayList = new ArrayList();
        int size = v0.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = v0.get(i11);
            i11++;
            ab abVar = (ab) obj;
            s1 h6 = f2389a.h(abVar, str);
            if (h6 != null) {
                jVar = new c8.j(abVar, h6);
            } else {
                jVar = null;
            }
            if (jVar != null) {
                arrayList.add(jVar);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i10 < size2) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (hashSet.add(((s1) ((c8.j) obj2).Q).f2160b)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final Map b(String str) {
        List<String> list;
        s8.j.f("name", str);
        a9.j a10 = f2390b.a(str);
        if (a10 != null) {
            a9.h hVar = (a9.h) a10.a();
            String str2 = (String) hVar.get(1);
            String str3 = (String) hVar.get(3);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            p1 p1Var = p1.f2026a;
            List list2 = (List) p1.d().e.get(new c8.j(str2, str3));
            List<String> list3 = d8.v.P;
            if (list2 == null) {
                list2 = list3;
            }
            Iterator it = d8.o.A0(list2, new b8.a(2, this)).iterator();
            while (true) {
                list = null;
                if (!it.hasNext()) {
                    break;
                }
                String str4 = (String) it.next();
                p1 p1Var2 = p1.f2026a;
                s1 s1Var = (s1) d8.o.j0(p1.a(str4));
                if (s1Var != null) {
                    list = s1Var.d();
                }
                if (list == null) {
                    list = list3;
                }
                for (String str5 : list) {
                    if (!s8.j.b(str5, "mul") && linkedHashMap.get(str5) == null) {
                        linkedHashMap.put(str5, str4);
                    }
                }
            }
            if (s8.j.b(str3, "top1m")) {
                for (Map.Entry entry : b(str2 + "_en_top").entrySet()) {
                    String str6 = (String) entry.getKey();
                    String str7 = (String) entry.getValue();
                    if (linkedHashMap.get(str6) == null) {
                        linkedHashMap.put(str6, str7);
                    }
                }
            }
            p1 p1Var3 = p1.f2026a;
            s1 s1Var2 = (s1) d8.o.j0(p1.a(str));
            if (s1Var2 != null) {
                list = s1Var2.d();
            }
            if (list != null) {
                list3 = list;
            }
            for (String str8 : list3) {
                if (linkedHashMap.containsKey(str8)) {
                    linkedHashMap.put(str8, str);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str9 = (String) entry2.getKey();
                List list4 = jb.f1817a;
                if (((Set) jb.f1818b.getValue()).contains(str9)) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            return linkedHashMap2;
        }
        return d8.w.P;
    }

    public final s1 h(ab abVar, String str) {
        Object obj;
        s8.j.f("m", abVar);
        s8.j.f("language", str);
        of ofVar = abVar.f1444a;
        List q02 = a9.n.q0(ofVar.f1994a, new char[]{':'}, 6);
        Object obj2 = null;
        if (ofVar.f1995b == lf.R && q02.size() == 3 && !f(ofVar).contains(str)) {
            p1 p1Var = p1.f2026a;
            String str2 = (String) b((String) q02.get(1)).get(str);
            if (str2 != null) {
                List a10 = p1.a(str2);
                Iterator it = a10.iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj = it.next();
                        if (s8.j.b(((s1) obj).f2161c, q02.get(2))) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                s1 s1Var = (s1) obj;
                if (s1Var == null) {
                    ListIterator listIterator = a10.listIterator(a10.size());
                    while (true) {
                        if (!listIterator.hasPrevious()) {
                            break;
                        }
                        Object previous = listIterator.previous();
                        if (((s1) previous).f2168k <= (abVar.f1445b * 3) / 2) {
                            obj2 = previous;
                            break;
                        }
                    }
                    s1 s1Var2 = (s1) obj2;
                    if (s1Var2 == null) {
                        return (s1) d8.o.j0(a10);
                    }
                    return s1Var2;
                }
                return s1Var;
            }
        }
        return null;
    }
}
