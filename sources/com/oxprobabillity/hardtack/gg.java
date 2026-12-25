package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class gg {

    /* renamed from: a, reason: collision with root package name */
    public static final c8.o f1669a = z.c.I(new pe(9));

    /* renamed from: b, reason: collision with root package name */
    public static final c8.o f1670b = z.c.I(new pe(10));

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f1671c;

    /* renamed from: d, reason: collision with root package name */
    public static final k2.j1 f1672d;

    static {
        Boolean bool = Boolean.FALSE;
        f1671c = k2.s.x(bool);
        f1672d = k2.s.x(bool);
    }

    public static Object a(String str, r8.c cVar) {
        s8.j.f("url", str);
        u9.q qVar = (u9.q) f1669a.getValue();
        cc.a aVar = new cc.a(10);
        aVar.F(str);
        s.b1 k10 = aVar.k();
        qVar.getClass();
        u9.t f10 = new y9.i(qVar, k10).f();
        int i10 = f10.S;
        boolean z3 = false;
        if (200 <= i10 && i10 < 300) {
            z3 = true;
        }
        try {
            if (z3) {
                u9.u uVar = f10.V;
                s8.j.c(uVar);
                Object g5 = cVar.g(uVar.g().H());
                f10.close();
                return g5;
            }
            throw new cg(i10);
        } finally {
        }
    }

    public static boolean b() {
        if (((Boolean) f1672d.getValue()).booleanValue()) {
            if (!((Boolean) f1671c.getValue()).booleanValue()) {
                uk.f2252a.getClass();
                if (!uk.m()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }
}
