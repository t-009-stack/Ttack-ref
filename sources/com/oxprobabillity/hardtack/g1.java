package com.oxprobabillity.hardtack;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class g1 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.j1 f1654a;

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f1655b;

    static {
        Object d10;
        Object d11;
        c8.o oVar = ym.f2412a;
        try {
            r9.q qVar = h7.f1719c;
            String X = o8.j.X(new File(ym.b(), "bookmarks.json"));
            qVar.getClass();
            d10 = qVar.a(X, new q9.d(f1.Companion.serializer(), 0));
        } catch (Throwable th) {
            d10 = za.b.d(th);
        }
        Object obj = null;
        if (d10 instanceof c8.l) {
            d10 = null;
        }
        List list = (List) d10;
        List list2 = d8.v.P;
        if (list == null) {
            list = list2;
        }
        f1654a = k2.s.x(list);
        c8.o oVar2 = ym.f2412a;
        try {
            r9.q qVar2 = h7.f1719c;
            String X2 = o8.j.X(new File(ym.b(), "recent.json"));
            qVar2.getClass();
            d11 = qVar2.a(X2, new q9.d(f1.Companion.serializer(), 0));
        } catch (Throwable th2) {
            d11 = za.b.d(th2);
        }
        if (!(d11 instanceof c8.l)) {
            obj = d11;
        }
        List list3 = (List) obj;
        if (list3 != null) {
            list2 = list3;
        }
        f1655b = k2.s.x(list2);
    }

    public static void a(String str) {
        s8.j.f("module", str);
        List c10 = c();
        ArrayList arrayList = new ArrayList();
        for (Object obj : c10) {
            if (!s8.j.b(((f1) obj).f1610a, str)) {
                arrayList.add(obj);
            }
        }
        f1654a.setValue(arrayList);
        List b10 = b();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : b10) {
            if (!s8.j.b(((f1) obj2).f1610a, str)) {
                arrayList2.add(obj2);
            }
        }
        f1655b.setValue(arrayList2);
        c8.o oVar = ym.f2412a;
        List c11 = c();
        r9.q qVar = h7.f1719c;
        e1 e1Var = f1.Companion;
        ym.c("bookmarks.json", qVar.b(new q9.d(e1Var.serializer(), 0), c11));
        ym.c("recent.json", qVar.b(new q9.d(e1Var.serializer(), 0), b()));
    }

    public static List b() {
        return (List) f1655b.getValue();
    }

    public static List c() {
        return (List) f1654a.getValue();
    }

    public static boolean d(String str, String str2) {
        s8.j.f("module", str);
        s8.j.f("path", str2);
        List<f1> c10 = c();
        if (c10 == null || !c10.isEmpty()) {
            for (f1 f1Var : c10) {
                if (s8.j.b(f1Var.f1610a, str) && s8.j.b(f1Var.f1611b, str2)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void e(f1 f1Var) {
        ArrayList v0;
        s8.j.f("b", f1Var);
        if (d(f1Var.f1610a, f1Var.f1611b)) {
            List c10 = c();
            v0 = new ArrayList();
            for (Object obj : c10) {
                if (!s8.j.b(((f1) obj).a(), f1Var.a())) {
                    v0.add(obj);
                }
            }
        } else {
            v0 = d8.o.v0(z.c.J(f1Var), c());
        }
        f1654a.setValue(v0);
        c8.o oVar = ym.f2412a;
        ym.c("bookmarks.json", h7.f1719c.b(new q9.d(f1.Companion.serializer(), 0), c()));
    }
}
