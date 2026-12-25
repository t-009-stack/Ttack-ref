package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class oh implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final oh f2009a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.oh, java.lang.Object] */
    static {
        ?? obj = new Object();
        f2009a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Passage", obj, 7);
        s0Var.l("id", false);
        s0Var.l("guide", true);
        s0Var.l("module", true);
        s0Var.l("path", true);
        s0Var.l("title", false);
        s0Var.l("book", false);
        s0Var.l("text", false);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        qh qhVar = (qh) obj;
        s8.j.f("value", qhVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        int i10 = qhVar.f2068a;
        String str = qhVar.f2071d;
        String str2 = qhVar.f2070c;
        String str3 = qhVar.f2069b;
        a10.m(0, i10, eVar);
        if (a10.x(eVar) || str3 != null) {
            a10.q(eVar, 1, q9.c1.f7711a, str3);
        }
        if (a10.x(eVar) || str2 != null) {
            a10.q(eVar, 2, q9.c1.f7711a, str2);
        }
        if (a10.x(eVar) || str != null) {
            a10.q(eVar, 3, q9.c1.f7711a, str);
        }
        a10.v(eVar, 4, qhVar.e);
        a10.v(eVar, 5, qhVar.f2072f);
        a10.v(eVar, 6, qhVar.f2073g);
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{q9.f0.f7724a, f2.d.q(c1Var), f2.d.q(c1Var), f2.d.q(c1Var), c1Var, c1Var, c1Var};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        int i11 = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            switch (x10) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    i11 = n9.z(eVar, 0);
                    i10 |= 1;
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    str = (String) n9.a(eVar, 1, q9.c1.f7711a, str);
                    i10 |= 2;
                    break;
                case Logger.VERBOSE /* 2 */:
                    str2 = (String) n9.a(eVar, 2, q9.c1.f7711a, str2);
                    i10 |= 4;
                    break;
                case Logger.DEBUG /* 3 */:
                    str3 = (String) n9.a(eVar, 3, q9.c1.f7711a, str3);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    str4 = n9.w(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    str5 = n9.w(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    str6 = n9.w(eVar, 6);
                    i10 |= 64;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new qh(i10, i11, str, str2, str3, str4, str5, str6);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
