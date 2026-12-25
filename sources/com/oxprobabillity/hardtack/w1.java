package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class w1 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final w1 f2322a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.w1, java.lang.Object] */
    static {
        ?? obj = new Object();
        f2322a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.Chat.Message", obj, 8);
        s0Var.l("id", false);
        s0Var.l("from", true);
        s0Var.l("name", true);
        s0Var.l("text", false);
        s0Var.l("place", true);
        s0Var.l("time", false);
        s0Var.l("state", true);
        s0Var.l("tried", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        z1 z1Var = (z1) obj;
        s8.j.f("value", z1Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = z1.f2416i;
        bp bpVar = bp.f1501a;
        UUID uuid = z1Var.f2417a;
        long j7 = z1Var.f2423h;
        y1 y1Var = z1Var.f2422g;
        a8.s0 s0Var = z1Var.e;
        String str = z1Var.f2419c;
        String str2 = z1Var.f2418b;
        a10.r(eVar, 0, bpVar, uuid);
        if (a10.x(eVar) || str2 != null) {
            a10.q(eVar, 1, q9.c1.f7711a, str2);
        }
        if (a10.x(eVar) || str != null) {
            a10.q(eVar, 2, q9.c1.f7711a, str);
        }
        a10.v(eVar, 3, z1Var.f2420d);
        if (a10.x(eVar) || s0Var != null) {
            a10.q(eVar, 4, a8.q0.f248a, s0Var);
        }
        a10.o(eVar, 5, z1Var.f2421f);
        if (a10.x(eVar) || y1Var != y1.P) {
            a10.r(eVar, 6, (m9.a) gVarArr[6].getValue(), y1Var);
        }
        if (a10.x(eVar) || j7 != System.currentTimeMillis()) {
            a10.o(eVar, 7, j7);
        }
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = z1.f2416i;
        q9.c1 c1Var = q9.c1.f7711a;
        q9.l0 l0Var = q9.l0.f7754a;
        return new m9.a[]{bp.f1501a, f2.d.q(c1Var), f2.d.q(c1Var), c1Var, f2.d.q(a8.q0.f248a), l0Var, gVarArr[6].getValue(), l0Var};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = z1.f2416i;
        y1 y1Var = null;
        int i10 = 0;
        UUID uuid = null;
        String str = null;
        String str2 = null;
        String str3 = null;
        a8.s0 s0Var = null;
        long j7 = 0;
        long j9 = 0;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            switch (x10) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    uuid = (UUID) n9.l(eVar, 0, bp.f1501a, uuid);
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
                    str3 = n9.w(eVar, 3);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    s0Var = (a8.s0) n9.a(eVar, 4, a8.q0.f248a, s0Var);
                    i10 |= 16;
                    break;
                case 5:
                    j7 = n9.d(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    y1Var = (y1) n9.l(eVar, 6, (m9.a) gVarArr[6].getValue(), y1Var);
                    i10 |= 64;
                    break;
                case 7:
                    j9 = n9.d(eVar, 7);
                    i10 |= 128;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new z1(i10, uuid, str, str2, str3, s0Var, j7, y1Var, j9);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
