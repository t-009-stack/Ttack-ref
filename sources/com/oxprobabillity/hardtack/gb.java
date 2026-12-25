package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class gb {

    /* renamed from: a */
    public final String f1657a;

    /* renamed from: b */
    public final Locale f1658b;

    /* renamed from: c */
    public final r8.c f1659c;

    /* renamed from: d */
    public final boolean f1660d;
    public final c8.o e;

    /* renamed from: f */
    public final ib f1661f;

    /* renamed from: g */
    public final Map f1662g;

    /* renamed from: h */
    public final c8.o f1663h;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0049, code lost:
    
        if (r2.equals("ja") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        r2 = com.oxprobabillity.hardtack.ib.R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0052, code lost:
    
        if (r2.equals("hi") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (r2.equals("ar") == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0062, code lost:
    
        if (r2.equals("zh-Hant") == false) goto L60;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public gb(java.lang.String r2, java.util.Locale r3, r8.c r4) {
        /*
            r1 = this;
            r1.<init>()
            r1.f1657a = r2
            r1.f1658b = r3
            r1.f1659c = r4
            java.lang.String r3 = "ar"
            boolean r4 = r2.equals(r3)
            r1.f1660d = r4
            com.oxprobabillity.hardtack.fb r4 = new com.oxprobabillity.hardtack.fb
            r0 = 0
            r4.<init>(r1)
            c8.o r4 = z.c.I(r4)
            r1.e = r4
            int r4 = r2.hashCode()
            r0 = -372468770(0xffffffffe9cc93de, float:-3.0914894E25)
            if (r4 == r0) goto L5c
            r0 = 3121(0xc31, float:4.373E-42)
            if (r4 == r0) goto L55
            r3 = 3329(0xd01, float:4.665E-42)
            if (r4 == r3) goto L4c
            r3 = 3383(0xd37, float:4.74E-42)
            if (r4 == r3) goto L43
            r3 = 3651(0xe43, float:5.116E-42)
            if (r4 == r3) goto L37
            goto L64
        L37:
            java.lang.String r3 = "ru"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L40
            goto L64
        L40:
            com.oxprobabillity.hardtack.ib r2 = com.oxprobabillity.hardtack.ib.Q
            goto L69
        L43:
            java.lang.String r3 = "ja"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L67
            goto L64
        L4c:
            java.lang.String r3 = "hi"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L67
            goto L64
        L55:
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L67
            goto L64
        L5c:
            java.lang.String r3 = "zh-Hant"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L67
        L64:
            com.oxprobabillity.hardtack.ib r2 = com.oxprobabillity.hardtack.ib.P
            goto L69
        L67:
            com.oxprobabillity.hardtack.ib r2 = com.oxprobabillity.hardtack.ib.R
        L69:
            r1.f1661f = r2
            com.oxprobabillity.hardtack.hb r2 = com.oxprobabillity.hardtack.hb.P
            java.util.Map r2 = r1.a(r2)
            r1.f1662g = r2
            com.oxprobabillity.hardtack.fb r2 = new com.oxprobabillity.hardtack.fb
            r3 = 1
            r2.<init>(r1)
            c8.o r2 = z.c.I(r2)
            r1.f1663h = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.gb.<init>(java.lang.String, java.util.Locale, r8.c):void");
    }

    public static /* synthetic */ String c(gb gbVar, String str, List list, ArrayList arrayList, int i10) {
        String str2;
        if ((i10 & 2) != 0) {
            str2 = BuildConfig.FLAVOR;
        } else {
            str2 = "place";
        }
        return gbVar.b(str, str2, list, arrayList, hb.P);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v2, types: [c8.l] */
    public final Map a(hb hbVar) {
        d8.w wVar;
        c8.j jVar;
        String str = this.f1657a;
        boolean equals = str.equals("en");
        d8.w wVar2 = d8.w.P;
        if (equals) {
            return wVar2;
        }
        try {
            r9.q qVar = h7.f1719c;
            Object g5 = this.f1659c.g("Strings/" + str + "/" + hbVar + ".json");
            s8.j.c(g5);
            qVar.getClass();
            r9.l lVar = (r9.l) qVar.a((String) g5, r9.n.f8032a);
            s8.j.d("null cannot be cast to non-null type kotlinx.serialization.json.JsonObject", lVar);
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((r9.x) lVar).P.entrySet()) {
                String str2 = (String) entry.getKey();
                Object obj = (r9.l) entry.getValue();
                if (obj instanceof r9.b0) {
                    jVar = new c8.j(str2, new cb(((r9.b0) obj).a()));
                } else if (obj instanceof r9.x) {
                    Map map = (Map) obj;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(d8.c0.G(map.size()));
                    for (Object obj2 : map.entrySet()) {
                        Object key = ((Map.Entry) obj2).getKey();
                        Object value = ((Map.Entry) obj2).getValue();
                        s8.j.d("null cannot be cast to non-null type kotlinx.serialization.json.JsonPrimitive", value);
                        linkedHashMap.put(key, ((r9.b0) value).a());
                    }
                    jVar = new c8.j(str2, new bb(linkedHashMap));
                } else {
                    jVar = null;
                }
                if (jVar != null) {
                    arrayList.add(jVar);
                }
            }
            wVar = d8.c0.O(arrayList);
        } catch (Throwable th) {
            wVar = za.b.d(th);
        }
        if (!(wVar instanceof c8.l)) {
            wVar2 = wVar;
        }
        return wVar2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x01a1, code lost:
    
        if (java.lang.Math.abs(r9) <= 1.0d) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01b3, code lost:
    
        if (java.lang.Math.abs(r9) < 2.0d) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x01f0, code lost:
    
        if (r7 < 100) goto L265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01fa, code lost:
    
        if (r5.equals("zh-Hant") == false) goto L324;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x012a, code lost:
    
        if (java.lang.Math.abs(r9) >= 2.0d) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0210, code lost:
    
        if (r1 == null) goto L336;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01fe, code lost:
    
        if (r11 != 1) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0157, code lost:
    
        if (r7 >= 15) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0182, code lost:
    
        if (r7 >= 15) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x018b, code lost:
    
        if (r5.equals("ja") == false) goto L324;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0224 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x020a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String b(java.lang.String r34, java.lang.String r35, java.util.List r36, java.util.List r37, com.oxprobabillity.hardtack.hb r38) {
        /*
            Method dump skipped, instructions count: 571
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.gb.b(java.lang.String, java.lang.String, java.util.List, java.util.List, com.oxprobabillity.hardtack.hb):java.lang.String");
    }
}
