package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class f9 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final f9 f1625a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.f9] */
    static {
        ?? obj = new Object();
        f1625a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Guide", obj, 10);
        s0Var.l("id", false);
        s0Var.l("title", false);
        s0Var.l("summary", false);
        s0Var.l("symbol", false);
        s0Var.l("urgent", true);
        s0Var.l("tool", true);
        s0Var.l("keywords", true);
        s0Var.l("blocks", false);
        s0Var.l("related", true);
        s0Var.l("sources", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        r9 r9Var = (r9) obj;
        s8.j.f("value", r9Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = r9.f2095k;
        String str = r9Var.f2096a;
        List list = r9Var.f2104j;
        List list2 = r9Var.f2103i;
        List list3 = r9Var.f2101g;
        String str2 = r9Var.f2100f;
        boolean z3 = r9Var.e;
        a10.v(eVar, 0, str);
        a10.v(eVar, 1, r9Var.f2097b);
        a10.v(eVar, 2, r9Var.f2098c);
        a10.v(eVar, 3, r9Var.f2099d);
        if (a10.x(eVar) || z3) {
            a10.c(eVar, 4, z3);
        }
        if (a10.x(eVar) || str2 != null) {
            a10.q(eVar, 5, q9.c1.f7711a, str2);
        }
        boolean x10 = a10.x(eVar);
        d8.v vVar = d8.v.P;
        if (x10 || !s8.j.b(list3, vVar)) {
            a10.r(eVar, 6, (m9.a) gVarArr[6].getValue(), list3);
        }
        a10.r(eVar, 7, (m9.a) gVarArr[7].getValue(), r9Var.f2102h);
        if (a10.x(eVar) || !s8.j.b(list2, vVar)) {
            a10.r(eVar, 8, (m9.a) gVarArr[8].getValue(), list2);
        }
        if (a10.x(eVar) || !s8.j.b(list, vVar)) {
            a10.r(eVar, 9, (m9.a) gVarArr[9].getValue(), list);
        }
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = r9.f2095k;
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var, c1Var, c1Var, q9.g.f7728a, f2.d.q(c1Var), gVarArr[6].getValue(), gVarArr[7].getValue(), gVarArr[8].getValue(), gVarArr[9].getValue()};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = r9.f2095k;
        List list = null;
        List list2 = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        List list3 = null;
        List list4 = null;
        boolean z3 = true;
        int i10 = 0;
        boolean z10 = false;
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
                    str2 = n9.w(eVar, 1);
                    i10 |= 2;
                    break;
                case Logger.VERBOSE /* 2 */:
                    str3 = n9.w(eVar, 2);
                    i10 |= 4;
                    break;
                case Logger.DEBUG /* 3 */:
                    str4 = n9.w(eVar, 3);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    z10 = n9.f(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    str5 = (String) n9.a(eVar, 5, q9.c1.f7711a, str5);
                    i10 |= 32;
                    break;
                case 6:
                    list3 = (List) n9.l(eVar, 6, (m9.a) gVarArr[6].getValue(), list3);
                    i10 |= 64;
                    break;
                case 7:
                    list4 = (List) n9.l(eVar, 7, (m9.a) gVarArr[7].getValue(), list4);
                    i10 |= 128;
                    break;
                case 8:
                    list = (List) n9.l(eVar, 8, (m9.a) gVarArr[8].getValue(), list);
                    i10 |= 256;
                    break;
                case j1.d.f4947d /* 9 */:
                    list2 = (List) n9.l(eVar, 9, (m9.a) gVarArr[9].getValue(), list2);
                    i10 |= 512;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new r9(i10, str, str2, str3, str4, z10, str5, list3, list4, list, list2);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
