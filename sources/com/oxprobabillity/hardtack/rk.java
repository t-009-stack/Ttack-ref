package com.oxprobabillity.hardtack;

import java.util.LinkedHashMap;
import java.util.ListIterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class rk {

    /* renamed from: a, reason: collision with root package name */
    public static final k2.j1 f2143a = k2.s.x(jn.R);

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f2144b;

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f2145c;

    /* renamed from: d, reason: collision with root package name */
    public static final k2.j1 f2146d;
    public static final k2.j1 e;

    static {
        k8.b bVar = jn.W;
        int G = d8.c0.G(d8.p.T(bVar, 10));
        if (G < 16) {
            G = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(G);
        c8.r rVar = new c8.r(4, bVar);
        while (rVar.hasNext()) {
            Object next = rVar.next();
            linkedHashMap.put(next, new om(((jn) next).name()));
        }
        f2144b = linkedHashMap;
        f2145c = k2.s.x(null);
        f2146d = k2.s.x(null);
        e = k2.s.x(null);
    }

    public static jn a() {
        return (jn) f2143a.getValue();
    }

    public static void b(lh lhVar) {
        s8.j.f("p", lhVar);
        if (a() == jn.T) {
            d(jn.R);
        }
        Object obj = f2144b.get(a());
        s8.j.c(obj);
        ((om) obj).b(lhVar);
    }

    public static void c(String str) {
        e.setValue(str);
    }

    public static void d(jn jnVar) {
        s8.j.f("v", jnVar);
        if (a() != jnVar) {
            f2143a.setValue(jnVar);
            ListIterator listIterator = j7.f1810a.listIterator();
            while (true) {
                e8.a aVar = (e8.a) listIterator;
                if (aVar.hasNext()) {
                    ((i7) aVar.next()).f1773b.setValue(Boolean.FALSE);
                } else {
                    return;
                }
            }
        }
    }

    public static void e(je jeVar) {
        f2145c.setValue(jeVar);
        d(jn.T);
    }
}
