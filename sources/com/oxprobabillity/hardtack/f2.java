package com.oxprobabillity.hardtack;

import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f2 {
    public static final e2 Companion = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final c8.g[] f1614d;

    /* renamed from: a, reason: collision with root package name */
    public final Map f1615a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f1616b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f1617c;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.e2, java.lang.Object] */
    static {
        c8.h hVar = c8.h.P;
        f1614d = new c8.g[]{z.c.H(hVar, new b1.v1(19)), z.c.H(hVar, new b1.v1(20)), z.c.H(hVar, new b1.v1(21))};
    }

    public /* synthetic */ f2(int i10, Map map, Map map2, Map map3) {
        if (7 != (i10 & 7)) {
            q9.q0.f(i10, 7, d2.f1553a.d());
            throw null;
        }
        this.f1615a = map;
        this.f1616b = map2;
        this.f1617c = map3;
    }

    public f2(Map map, Map map2, Map map3) {
        s8.j.f("people", map);
        s8.j.f("threads", map2);
        s8.j.f("read", map3);
        this.f1615a = map;
        this.f1616b = map2;
        this.f1617c = map3;
    }
}
