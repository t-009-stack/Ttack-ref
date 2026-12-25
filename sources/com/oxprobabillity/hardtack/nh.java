package com.oxprobabillity.hardtack;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class nh {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.j1 f1954a;

    static {
        Object d10;
        c8.o oVar = ym.f2412a;
        try {
            r9.q qVar = h7.f1719c;
            String X = o8.j.X(new File(ym.b(), "supplies.json"));
            qVar.getClass();
            d10 = qVar.a(X, new q9.d(hn.Companion.serializer(), 0));
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        if (d10 instanceof c8.l) {
            d10 = null;
        }
        Object obj = (List) d10;
        if (obj == null) {
            obj = d8.v.P;
        }
        f1954a = k2.s.x(obj);
    }

    public static List a() {
        return (List) f1954a.getValue();
    }

    public static int b() {
        uk.f2252a.getClass();
        return Math.max(1, (int) ((Number) uk.B.u(uk.f2253b[25])).longValue());
    }

    public static void c(ArrayList arrayList) {
        f1954a.setValue(arrayList);
        c8.o oVar = ym.f2412a;
        ym.c("supplies.json", h7.f1719c.b(new q9.d(hn.Companion.serializer(), 0), arrayList));
    }

    public static double d(gn gnVar) {
        List a10 = a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : a10) {
            if (((hn) obj).f1767c == gnVar) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        double d10 = 0.0d;
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            hn hnVar = (hn) obj2;
            d10 += hnVar.f1768d * hnVar.e;
        }
        return d10;
    }
}
