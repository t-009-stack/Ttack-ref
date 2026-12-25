package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class h9 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final h9 f1723a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.h9] */
    static {
        ?? obj = new Object();
        f1723a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Guide.Block", obj, 6);
        s0Var.l("type", false);
        s0Var.l("title", true);
        s0Var.l("text", true);
        s0Var.l("items", true);
        s0Var.l("columns", true);
        s0Var.l("rows", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        j9 j9Var = (j9) obj;
        s8.j.f("value", j9Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = j9.f1811g;
        String str = j9Var.f1812a;
        List list = j9Var.f1816f;
        List list2 = j9Var.e;
        List list3 = j9Var.f1815d;
        String str2 = j9Var.f1814c;
        String str3 = j9Var.f1813b;
        a10.v(eVar, 0, str);
        if (a10.x(eVar) || str3 != null) {
            a10.q(eVar, 1, q9.c1.f7711a, str3);
        }
        if (a10.x(eVar) || str2 != null) {
            a10.q(eVar, 2, q9.c1.f7711a, str2);
        }
        boolean x10 = a10.x(eVar);
        d8.v vVar = d8.v.P;
        if (x10 || !s8.j.b(list3, vVar)) {
            a10.r(eVar, 3, (m9.a) gVarArr[3].getValue(), list3);
        }
        if (a10.x(eVar) || !s8.j.b(list2, vVar)) {
            a10.r(eVar, 4, (m9.a) gVarArr[4].getValue(), list2);
        }
        if (a10.x(eVar) || !s8.j.b(list, vVar)) {
            a10.r(eVar, 5, (m9.a) gVarArr[5].getValue(), list);
        }
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = j9.f1811g;
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, f2.d.q(c1Var), f2.d.q(c1Var), gVarArr[3].getValue(), gVarArr[4].getValue(), gVarArr[5].getValue()};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = j9.f1811g;
        int i10 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        List list = null;
        List list2 = null;
        List list3 = null;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            switch (x10) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    str = n9.w(eVar, 0);
                    i10 |= 1;
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    str2 = (String) n9.a(eVar, 1, q9.c1.f7711a, str2);
                    i10 |= 2;
                    break;
                case Logger.VERBOSE /* 2 */:
                    str3 = (String) n9.a(eVar, 2, q9.c1.f7711a, str3);
                    i10 |= 4;
                    break;
                case Logger.DEBUG /* 3 */:
                    list = (List) n9.l(eVar, 3, (m9.a) gVarArr[3].getValue(), list);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    list2 = (List) n9.l(eVar, 4, (m9.a) gVarArr[4].getValue(), list2);
                    i10 |= 16;
                    break;
                case 5:
                    list3 = (List) n9.l(eVar, 5, (m9.a) gVarArr[5].getValue(), list3);
                    i10 |= 32;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new j9(i10, str, str2, str3, list, list2, list3);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
