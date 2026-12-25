package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.Map;
import java.util.Set;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l7 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final l7 f1891a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.l7, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1891a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.DownloadItem", obj, 10);
        s0Var.l("source", false);
        s0Var.l("state", false);
        s0Var.l("total", false);
        s0Var.l("chunkSize", false);
        s0Var.l("done", true);
        s0Var.l("partial", true);
        s0Var.l("error", true);
        s0Var.l("addedAt", true);
        s0Var.l("retries", true);
        s0Var.l("place", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        o7 o7Var = (o7) obj;
        s8.j.f("value", o7Var);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = o7.f1978k;
        mf mfVar = mf.f1918a;
        of ofVar = o7Var.f1979a;
        String str = o7Var.f1987j;
        int i10 = o7Var.f1986i;
        long j7 = o7Var.f1985h;
        String str2 = o7Var.f1984g;
        Map map = o7Var.f1983f;
        Set set = o7Var.e;
        a10.r(eVar, 0, mfVar, ofVar);
        a10.r(eVar, 1, (m9.a) gVarArr[1].getValue(), o7Var.f1980b);
        a10.o(eVar, 2, o7Var.f1981c);
        a10.o(eVar, 3, o7Var.f1982d);
        if (a10.x(eVar) || !s8.j.b(set, d8.x.P)) {
            a10.r(eVar, 4, (m9.a) gVarArr[4].getValue(), set);
        }
        if (a10.x(eVar) || !s8.j.b(map, d8.w.P)) {
            a10.r(eVar, 5, (m9.a) gVarArr[5].getValue(), map);
        }
        if (a10.x(eVar) || str2 != null) {
            a10.q(eVar, 6, q9.c1.f7711a, str2);
        }
        if (a10.x(eVar) || j7 != System.currentTimeMillis()) {
            a10.o(eVar, 7, j7);
        }
        if (a10.x(eVar) || i10 != 0) {
            a10.m(8, i10, eVar);
        }
        if (a10.x(eVar) || !s8.j.b(str, "phone")) {
            a10.v(eVar, 9, str);
        }
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = o7.f1978k;
        q9.l0 l0Var = q9.l0.f7754a;
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{mf.f1918a, gVarArr[1].getValue(), l0Var, l0Var, gVarArr[4].getValue(), gVarArr[5].getValue(), f2.d.q(c1Var), l0Var, q9.f0.f7724a, c1Var};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = o7.f1978k;
        Set set = null;
        of ofVar = null;
        n7 n7Var = null;
        String str = null;
        long j7 = 0;
        long j9 = 0;
        long j10 = 0;
        boolean z3 = true;
        int i10 = 0;
        int i11 = 0;
        Map map = null;
        String str2 = null;
        while (z3) {
            int x10 = n9.x(eVar);
            switch (x10) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    ofVar = (of) n9.l(eVar, 0, mf.f1918a, ofVar);
                    i10 |= 1;
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    n7Var = (n7) n9.l(eVar, 1, (m9.a) gVarArr[1].getValue(), n7Var);
                    i10 |= 2;
                    break;
                case Logger.VERBOSE /* 2 */:
                    j7 = n9.d(eVar, 2);
                    i10 |= 4;
                    break;
                case Logger.DEBUG /* 3 */:
                    j9 = n9.d(eVar, 3);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    set = (Set) n9.l(eVar, 4, (m9.a) gVarArr[4].getValue(), set);
                    i10 |= 16;
                    break;
                case 5:
                    map = (Map) n9.l(eVar, 5, (m9.a) gVarArr[5].getValue(), map);
                    i10 |= 32;
                    break;
                case 6:
                    str2 = (String) n9.a(eVar, 6, q9.c1.f7711a, str2);
                    i10 |= 64;
                    break;
                case 7:
                    j10 = n9.d(eVar, 7);
                    i10 |= 128;
                    break;
                case 8:
                    i11 = n9.z(eVar, 8);
                    i10 |= 256;
                    break;
                case j1.d.f4947d /* 9 */:
                    str = n9.w(eVar, 9);
                    i10 |= 512;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new o7(i10, ofVar, n7Var, j7, j9, set, map, str2, j10, i11, str);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
