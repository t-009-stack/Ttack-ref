package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class mk implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final mk f1939a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.mk, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1939a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Report", obj, 7);
        s0Var.l("id", false);
        s0Var.l("kind", false);
        s0Var.l("reason", false);
        s0Var.l("text", false);
        s0Var.l("question", true);
        s0Var.l("model", true);
        s0Var.l("app", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        ok okVar = (ok) obj;
        s8.j.f("value", okVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        String str = okVar.f2015a;
        String str2 = okVar.f2020g;
        String str3 = okVar.f2019f;
        String str4 = okVar.e;
        a10.v(eVar, 0, str);
        a10.v(eVar, 1, okVar.f2016b);
        a10.v(eVar, 2, okVar.f2017c);
        a10.v(eVar, 3, okVar.f2018d);
        if (a10.x(eVar) || !s8.j.b(str4, BuildConfig.FLAVOR)) {
            a10.v(eVar, 4, str4);
        }
        if (a10.x(eVar) || !s8.j.b(str3, BuildConfig.FLAVOR)) {
            a10.v(eVar, 5, str3);
        }
        if (a10.x(eVar) || !s8.j.b(str2, "1.2.1 (6) Android")) {
            a10.v(eVar, 6, str2);
        }
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var, c1Var, c1Var, c1Var, c1Var, c1Var};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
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
                    str5 = n9.w(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    str6 = n9.w(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    str7 = n9.w(eVar, 6);
                    i10 |= 64;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new ok(i10, str, str2, str3, str4, str5, str6, str7);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
