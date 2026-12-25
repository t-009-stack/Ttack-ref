package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class xm {

    /* renamed from: i, reason: collision with root package name */
    public static final c8.o f2380i = z.c.I(new rj(19));

    /* renamed from: j, reason: collision with root package name */
    public static final cp f2381j = e9.h1(14.177d, 60.717d);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f2382a;

    /* renamed from: b, reason: collision with root package name */
    public final double[] f2383b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f2384c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f2385d;
    public final LinkedHashMap e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedHashMap f2386f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f2387g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f2388h;

    public xm(String str) {
        s8.j.f("text", str);
        r9.q qVar = h7.f1719c;
        qVar.getClass();
        rm rmVar = (rm) qVar.a(str, rm.Companion.serializer());
        List list = rmVar.f2147a;
        int size = list.size() / 5;
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            int i11 = i10 * 5;
            arrayList.add(e9.h1(((Number) list.get(i11)).doubleValue(), ((Number) list.get(i11 + 1)).doubleValue()));
        }
        this.f2382a = arrayList;
        double[] dArr = new double[size];
        for (int i12 = 0; i12 < size; i12++) {
            dArr[i12] = ((Number) list.get((i12 * 5) + 2)).doubleValue();
        }
        this.f2383b = dArr;
        int[] iArr = new int[size];
        for (int i13 = 0; i13 < size; i13++) {
            iArr[i13] = (int) ((Number) list.get((i13 * 5) + 4)).doubleValue();
        }
        this.f2385d = iArr;
        int[] iArr2 = new int[size];
        int i14 = 0;
        while (true) {
            int i15 = 3;
            if (i14 >= size) {
                break;
            }
            double doubleValue = ((Number) list.get((i14 * 5) + 3)).doubleValue();
            if (doubleValue < 0.05d) {
                i15 = 0;
            } else if (doubleValue < 0.55d) {
                i15 = 1;
            } else if (doubleValue < 1.2d) {
                i15 = 2;
            }
            iArr2[i14] = i15;
            i14++;
        }
        this.f2384c = iArr2;
        Set<Map.Entry> entrySet = rmVar.f2148b.entrySet();
        int i16 = 10;
        int G = d8.c0.G(d8.p.T(entrySet, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(G < 16 ? 16 : G);
        for (Map.Entry entry : entrySet) {
            linkedHashMap.put(Integer.valueOf(Integer.parseInt((String) entry.getKey())), entry.getValue());
        }
        this.e = linkedHashMap;
        Set<Map.Entry> entrySet2 = linkedHashMap.entrySet();
        int G2 = d8.c0.G(d8.p.T(entrySet2, 10));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(G2 >= 16 ? G2 : 16);
        for (Map.Entry entry2 : entrySet2) {
            linkedHashMap2.put(entry2.getValue(), entry2.getKey());
        }
        this.f2386f = linkedHashMap2;
        List<um> list2 = rmVar.f2149c;
        ArrayList arrayList2 = new ArrayList(d8.p.T(list2, 10));
        for (um umVar : list2) {
            String str2 = umVar.f2278a;
            List list3 = umVar.f2281d;
            String str3 = umVar.f2279b;
            int i17 = umVar.f2280c;
            cp h12 = e9.h1(((Number) list3.get(0)).doubleValue(), ((Number) list3.get(1)).doubleValue());
            List list4 = umVar.e;
            ArrayList arrayList3 = new ArrayList(d8.p.T(list4, i16));
            Iterator it = list4.iterator();
            while (it.hasNext()) {
                arrayList3.add(d8.o.c0((List) it.next(), 2, new cm(2)));
            }
            arrayList2.add(new vm(str2, str3, i17, h12, arrayList3));
            i16 = 10;
        }
        this.f2387g = arrayList2;
        this.f2388h = d8.o.c0(rmVar.f2150d, 3, new cm(3));
    }

    public final cp a(String str) {
        s8.j.f("n", str);
        return (cp) this.f2382a.get(((Number) d8.c0.E(str, this.f2386f)).intValue());
    }
}
