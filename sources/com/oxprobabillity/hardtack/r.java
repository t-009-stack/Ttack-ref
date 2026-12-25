package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f2083a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final k2.j1 f2084b;

    /* renamed from: c, reason: collision with root package name */
    public static final k2.j1 f2085c;

    /* renamed from: d, reason: collision with root package name */
    public static final k2.j1 f2086d;
    public static d9.p1 e;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.r, java.lang.Object] */
    static {
        Object d10;
        c8.o oVar = ym.f2412a;
        try {
            r9.q qVar = h7.f1719c;
            String X = o8.j.X(new File(ym.b(), "ask.json"));
            qVar.getClass();
            d10 = qVar.a(X, new q9.d(p8.Companion.serializer(), 0));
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
        f2084b = k2.s.x(obj);
        f2085c = k2.s.x(Boolean.FALSE);
        f2086d = k2.s.x(BuildConfig.FLAVOR);
    }

    public static final void a(String str, r8.c cVar) {
        List<p8> c10 = c();
        ArrayList arrayList = new ArrayList(d8.p.T(c10, 10));
        for (p8 p8Var : c10) {
            if (s8.j.b(p8Var.f2037a, str)) {
                p8Var = (p8) cVar.g(p8Var);
            }
            arrayList.add(p8Var);
        }
        f2084b.setValue(arrayList);
    }

    public static void b(String str) {
        s8.j.f("raw", str);
        String obj = a9.n.y0(str).toString();
        if (obj.length() == 0 || d()) {
            return;
        }
        p8 p8Var = (p8) d8.o.q0(c());
        String uuid = UUID.randomUUID().toString();
        s8.j.e("toString(...)", uuid);
        p8 p8Var2 = new p8(uuid, obj, BuildConfig.FLAVOR, d8.v.P, null);
        f2084b.setValue(d8.o.w0(c(), p8Var2));
        e(true);
        f(e9.F1("Looking through your library", new Object[0], null, null, 28));
        e = d9.z.r(h7.f1718b, null, null, new b1.g(p8Var, obj, p8Var2, null), 3);
    }

    public static List c() {
        return (List) f2084b.getValue();
    }

    public static boolean d() {
        return ((Boolean) f2085c.getValue()).booleanValue();
    }

    public static void e(boolean z3) {
        f2085c.setValue(Boolean.valueOf(z3));
    }

    public static void f(String str) {
        f2086d.setValue(str);
    }
}
