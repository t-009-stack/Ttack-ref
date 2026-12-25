package com.oxprobabillity.hardtack;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class zc {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ id f2439a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gd f2440b;

    public /* synthetic */ zc(id idVar, gd gdVar) {
        this.f2439a = idVar;
        this.f2440b = gdVar;
    }

    public final void a(org.maplibre.android.maps.j0 j0Var) {
        long j7;
        long j9;
        float f10;
        id idVar = this.f2439a;
        HashMap hashMap = idVar.f1781i;
        s8.j.f("s", j0Var);
        if (s8.j.b(idVar.e, this.f2440b)) {
            idVar.f1777d = j0Var;
            for (bf bfVar : df.f1562a) {
                String str = bfVar.f1486a;
                boolean z3 = bfVar.e;
                String concat = "poi-".concat(str);
                List list = df.f1562a;
                String str2 = bfVar.f1487b;
                mh b10 = pn.b();
                if (z3) {
                    j7 = b10.f1928g;
                } else {
                    j7 = b10.f1925c;
                }
                mh b11 = pn.b();
                if (z3) {
                    j9 = b11.f1929h;
                } else {
                    j9 = b11.e;
                }
                if (z3) {
                    f10 = 24.0f;
                } else {
                    f10 = 20.0f;
                }
                j0Var.a(concat, df.e(str2, j7, j9, f10));
            }
            List list2 = df.f1562a;
            j0Var.a("selected", df.e("mappin", pn.b().f1931j, pn.b().f1932k, 34.0f));
            List list3 = md.f1917a;
            fe feVar = fe.f1630a;
            List m10 = fe.m();
            ArrayList arrayList = new ArrayList(d8.p.T(m10, 10));
            Iterator it = m10.iterator();
            while (it.hasNext()) {
                arrayList.add(((ni) it.next()).f1957c);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                if (!md.f1917a.contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList v0 = d8.o.v0(list3, d8.o.e0(arrayList2));
            int size2 = v0.size();
            while (i10 < size2) {
                Object obj2 = v0.get(i10);
                i10++;
                String str3 = (String) obj2;
                String m11 = a1.a.m("pin-", str3);
                List list4 = df.f1562a;
                Bitmap e = df.e(str3, pn.b().e, pn.b().f1923a, 28.0f);
                hashMap.put(m11, e);
                j0Var.a(m11, e);
            }
            k8.b bVar = bg.X;
            bVar.getClass();
            c8.r rVar = new c8.r(4, bVar);
            while (rVar.hasNext()) {
                bg bgVar = (bg) rVar.next();
                String m12 = a1.a.m("result-", bgVar.name());
                List list5 = df.f1562a;
                Bitmap e10 = df.e(bgVar.Q, pn.b().f1928g, pn.b().f1929h, 30.0f);
                hashMap.put(m12, e10);
                j0Var.a(m12, e10);
            }
            idVar.i();
        }
    }
}
