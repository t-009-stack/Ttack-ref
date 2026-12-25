package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final List f1804a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f1805b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f1806c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f1807d;
    public final LinkedHashMap e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f1808f;

    /* renamed from: g, reason: collision with root package name */
    public final int f1809g;

    public j1(List list, List list2) {
        c8.j jVar;
        s8.j.f("list", list);
        s8.j.f("ours", list2);
        this.f1804a = list2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            s1 s1Var = (s1) obj;
            List list3 = this.f1804a;
            if (list3 == null || !list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    if (s8.j.b(((s1) it.next()).c(), s1Var.c())) {
                        break;
                    }
                }
            }
            arrayList.add(obj);
        }
        ArrayList v0 = d8.o.v0(list2, arrayList);
        this.f1805b = v0;
        ArrayList arrayList2 = new ArrayList();
        int size = v0.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj2 = v0.get(i11);
            i11++;
            ArrayList d10 = ((s1) obj2).d();
            if (!d10.isEmpty()) {
                int size2 = d10.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj3 = d10.get(i12);
                    i12++;
                    String str = (String) obj3;
                    List list4 = jb.f1817a;
                    if (((Set) jb.f1818b.getValue()).contains(str) || s8.j.b(str, "mul")) {
                        arrayList2.add(obj2);
                        break;
                    }
                }
            }
        }
        this.f1806c = arrayList2;
        ArrayList arrayList3 = this.f1805b;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size3 = arrayList3.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj4 = arrayList3.get(i13);
            i13++;
            String str2 = ((s1) obj4).f2160b;
            Object obj5 = linkedHashMap.get(str2);
            if (obj5 == null) {
                obj5 = new ArrayList();
                linkedHashMap.put(str2, obj5);
            }
            ((List) obj5).add(obj4);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(d8.c0.G(linkedHashMap.size()));
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            int i14 = 1;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            linkedHashMap2.put(entry.getKey(), d8.o.A0((List) entry.getValue(), new w0(i14)));
        }
        this.f1807d = linkedHashMap2;
        Pattern compile = Pattern.compile("^(.+?)_([a-z]{2,3}(?:-[a-z]+)?)_(.+)$");
        s8.j.e("compile(...)", compile);
        Set<String> keySet = linkedHashMap2.keySet();
        ArrayList arrayList4 = new ArrayList();
        for (String str3 : keySet) {
            s8.j.f("input", str3);
            Matcher matcher = compile.matcher(str3);
            s8.j.e("matcher(...)", matcher);
            a9.j b10 = za.b.b(matcher, 0, str3);
            if (b10 != null) {
                a9.h hVar = (a9.h) b10.a();
                jVar = new c8.j(new c8.j(hVar.get(1), hVar.get(3)), str3);
            } else {
                jVar = null;
            }
            if (jVar != null) {
                arrayList4.add(jVar);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        int size4 = arrayList4.size();
        int i15 = 0;
        while (i15 < size4) {
            Object obj6 = arrayList4.get(i15);
            i15++;
            c8.j jVar2 = (c8.j) obj6;
            c8.j jVar3 = (c8.j) jVar2.P;
            Object obj7 = linkedHashMap3.get(jVar3);
            if (obj7 == null) {
                obj7 = new ArrayList();
                linkedHashMap3.put(jVar3, obj7);
            }
            ((List) obj7).add((String) jVar2.Q);
        }
        this.e = linkedHashMap3;
        ArrayList arrayList5 = this.f1806c;
        HashSet hashSet = new HashSet();
        ArrayList arrayList6 = new ArrayList();
        int size5 = arrayList5.size();
        int i16 = 0;
        while (i16 < size5) {
            Object obj8 = arrayList5.get(i16);
            i16++;
            if (hashSet.add(((s1) obj8).f2160b)) {
                arrayList6.add(obj8);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        int size6 = arrayList6.size();
        int i17 = 0;
        while (i17 < size6) {
            Object obj9 = arrayList6.get(i17);
            i17++;
            d8.t.W(((s1) obj9).d(), arrayList7);
        }
        ArrayList arrayList8 = new ArrayList();
        int size7 = arrayList7.size();
        int i18 = 0;
        while (i18 < size7) {
            Object obj10 = arrayList7.get(i18);
            i18++;
            List list5 = jb.f1817a;
            if (((Set) jb.f1818b.getValue()).contains((String) obj10)) {
                arrayList8.add(obj10);
            }
        }
        this.f1808f = za.b.e(new i1(arrayList8));
        ArrayList arrayList9 = this.f1806c;
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList10 = new ArrayList();
        int size8 = arrayList9.size();
        while (i10 < size8) {
            Object obj11 = arrayList9.get(i10);
            i10++;
            if (hashSet2.add(((s1) obj11).f2160b)) {
                arrayList10.add(obj11);
            }
        }
        this.f1809g = arrayList10.size();
    }

    public j1(List list) {
        this(list, (List) p1.f2027b.getValue());
    }
}
