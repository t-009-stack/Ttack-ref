package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t3 {

    /* renamed from: d, reason: collision with root package name */
    public static final lp f2209d = new Object();
    public static final HashMap e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final q3 f2210f = new q3(0);

    /* renamed from: a, reason: collision with root package name */
    public final b2.s f2211a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f2212b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f2213c;

    public t3(b2.s sVar) {
        this.f2211a = sVar;
        ArrayList arrayList = (ArrayList) sVar.Q;
        int G = d8.c0.G(d8.p.T(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(G < 16 ? 16 : G);
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            Object obj = arrayList.get(i11);
            i11++;
            linkedHashMap.put(((np) obj).f1970a, obj);
        }
        this.f2213c = linkedHashMap;
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = (ArrayList) this.f2211a.Q;
        int size2 = arrayList2.size();
        while (i10 < size2) {
            Object obj2 = arrayList2.get(i10);
            i10++;
            np npVar = (np) obj2;
            String w02 = a9.n.w0(npVar.f1970a, '/', BuildConfig.FLAVOR);
            HashMap hashMap = this.f2212b;
            Object obj3 = hashMap.get(w02);
            if (obj3 == null) {
                obj3 = new s3();
                hashMap.put(w02, obj3);
            }
            ((s3) obj3).f2172b.add(npVar);
            while (w02.length() > 0 && hashSet.add(w02)) {
                String w03 = a9.n.w0(w02, '/', BuildConfig.FLAVOR);
                HashMap hashMap2 = this.f2212b;
                Object obj4 = hashMap2.get(w03);
                if (obj4 == null) {
                    obj4 = new s3();
                    hashMap2.put(w03, obj4);
                }
                ((s3) obj4).f2171a.add(w02);
                w02 = w03;
            }
        }
        for (Object obj5 : this.f2212b.values()) {
            s8.j.e("next(...)", obj5);
            s3 s3Var = (s3) obj5;
            d8.s.V(s3Var.f2171a, f2210f);
            d8.s.V(s3Var.f2172b, new b8.c0(1, new b8.b0(12)));
        }
    }
}
