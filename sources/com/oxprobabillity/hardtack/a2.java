package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class a2 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final a2 f1437a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.a2] */
    static {
        ?? obj = new Object();
        f1437a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Chat.Person", obj, 7);
        s0Var.l("id", false);
        s0Var.l("name", false);
        s0Var.l("card", false);
        s0Var.l("seen", false);
        s0Var.l("verified", true);
        s0Var.l("blocked", true);
        s0Var.l("added", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        c2 c2Var = (c2) obj;
        s8.j.f("value", c2Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        String str = c2Var.f1504a;
        boolean z3 = c2Var.f1509g;
        boolean z10 = c2Var.f1508f;
        boolean z11 = c2Var.e;
        a10.v(eVar, 0, str);
        a10.v(eVar, 1, c2Var.f1505b);
        a10.v(eVar, 2, c2Var.f1506c);
        a10.o(eVar, 3, c2Var.f1507d);
        if (a10.x(eVar) || z11) {
            a10.c(eVar, 4, z11);
        }
        if (a10.x(eVar) || z10) {
            a10.c(eVar, 5, z10);
        }
        if (a10.x(eVar) || z3) {
            a10.c(eVar, 6, z3);
        }
        a10.w(eVar);
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        q9.g gVar = q9.g.f7728a;
        return new m9.a[]{c1Var, c1Var, c1Var, q9.l0.f7754a, gVar, gVar, gVar};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        int i10 = 0;
        boolean z3 = false;
        boolean z10 = false;
        boolean z11 = false;
        String str = null;
        String str2 = null;
        String str3 = null;
        long j7 = 0;
        boolean z12 = true;
        while (z12) {
            int x10 = n9.x(eVar);
            switch (x10) {
                case -1:
                    z12 = false;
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
                    j7 = n9.d(eVar, 3);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    z3 = n9.f(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    z10 = n9.f(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    z11 = n9.f(eVar, 6);
                    i10 |= 64;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new c2(i10, str, str2, str3, j7, z3, z10, z11);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
