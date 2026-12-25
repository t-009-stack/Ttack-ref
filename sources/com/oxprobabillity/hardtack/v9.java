package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v9 {

    /* renamed from: a, reason: collision with root package name */
    public final r9 f2302a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f2303b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f2304c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f2305d;
    public final Set e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f2306f;

    public v9(r9 r9Var, r9 r9Var2) {
        Set set;
        ArrayList arrayList;
        c8.j jVar;
        s8.j.f("guide", r9Var);
        this.f2302a = r9Var;
        Set set2 = hp.f1770a;
        this.f2303b = d8.o.K0(hp.f(r9Var.f2097b));
        List list = r9Var.f2101g;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d8.t.W(hp.f((String) it.next()), arrayList2);
        }
        this.f2304c = d8.o.K0(arrayList2);
        Set set3 = hp.f1770a;
        r9 r9Var3 = this.f2302a;
        this.f2305d = d8.o.K0(hp.f(r9Var3.f2098c + " " + r9Var3.b()));
        if (r9Var2 != null) {
            ArrayList v0 = d8.o.v0(z.c.J(r9Var2.f2097b), r9Var2.f2101g);
            ArrayList arrayList3 = new ArrayList();
            int size = v0.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = v0.get(i10);
                i10++;
                d8.t.W(hp.f((String) obj), arrayList3);
            }
            set = d8.o.K0(arrayList3);
        } else {
            set = null;
        }
        this.e = set == null ? d8.x.P : set;
        List list2 = this.f2302a.f2101g;
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            ArrayList f10 = hp.f((String) it2.next());
            if (f10.size() > 1) {
                arrayList = f10;
            } else {
                arrayList = null;
            }
            if (arrayList != null) {
                String t3 = e2.a.t(" ", d8.o.n0(arrayList, " ", null, null, null, 62), " ");
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList.size();
                int i11 = 0;
                while (i11 < size2) {
                    Object obj2 = arrayList.get(i11);
                    i11++;
                    if (!hp.d((String) obj2)) {
                        arrayList5.add(obj2);
                    }
                }
                jVar = new c8.j(t3, arrayList5);
            } else {
                jVar = null;
            }
            if (jVar != null) {
                arrayList4.add(jVar);
            }
        }
        this.f2306f = arrayList4;
    }
}
