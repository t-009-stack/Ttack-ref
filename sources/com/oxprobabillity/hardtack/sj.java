package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.List;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class sj implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final sj f2179a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.sj, java.lang.Object] */
    static {
        ?? obj = new Object();
        f2179a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.ReleaseInfo", obj, 10);
        s0Var.l("latest", false);
        s0Var.l("name", false);
        s0Var.l("notes", true);
        s0Var.l("minimum", true);
        s0Var.l("recalled", true);
        s0Var.l("reason", true);
        s0Var.l("android", true);
        s0Var.l("url", true);
        s0Var.l("bytes", true);
        s0Var.l("sha256", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        uj ujVar = (uj) obj;
        s8.j.f("value", ujVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = uj.f2242k;
        int i10 = ujVar.f2243a;
        String str = ujVar.f2251j;
        long j7 = ujVar.f2250i;
        String str2 = ujVar.f2249h;
        int i11 = ujVar.f2248g;
        String str3 = ujVar.f2247f;
        List list = ujVar.e;
        int i12 = ujVar.f2246d;
        List list2 = ujVar.f2245c;
        a10.m(0, i10, eVar);
        a10.v(eVar, 1, ujVar.f2244b);
        boolean x10 = a10.x(eVar);
        d8.v vVar = d8.v.P;
        if (x10 || !s8.j.b(list2, vVar)) {
            a10.r(eVar, 2, (m9.a) gVarArr[2].getValue(), list2);
        }
        if (a10.x(eVar) || i12 != 1) {
            a10.m(3, i12, eVar);
        }
        if (a10.x(eVar) || !s8.j.b(list, vVar)) {
            a10.r(eVar, 4, (m9.a) gVarArr[4].getValue(), list);
        }
        if (a10.x(eVar) || !s8.j.b(str3, BuildConfig.FLAVOR)) {
            a10.v(eVar, 5, str3);
        }
        if (a10.x(eVar) || i11 != 0) {
            a10.m(6, i11, eVar);
        }
        if (a10.x(eVar) || !s8.j.b(str2, BuildConfig.FLAVOR)) {
            a10.v(eVar, 7, str2);
        }
        if (a10.x(eVar) || j7 != 0) {
            a10.o(eVar, 8, j7);
        }
        if (a10.x(eVar) || !s8.j.b(str, BuildConfig.FLAVOR)) {
            a10.v(eVar, 9, str);
        }
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = uj.f2242k;
        q9.f0 f0Var = q9.f0.f7724a;
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{f0Var, c1Var, gVarArr[2].getValue(), f0Var, gVarArr[4].getValue(), c1Var, f0Var, c1Var, q9.l0.f7754a, c1Var};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr = uj.f2242k;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        String str = null;
        List list = null;
        List list2 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        long j7 = 0;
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
                    str = n9.w(eVar, 1);
                    i10 |= 2;
                    break;
                case Logger.VERBOSE /* 2 */:
                    list = (List) n9.l(eVar, 2, (m9.a) gVarArr[2].getValue(), list);
                    i10 |= 4;
                    break;
                case Logger.DEBUG /* 3 */:
                    i12 = n9.z(eVar, 3);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    list2 = (List) n9.l(eVar, 4, (m9.a) gVarArr[4].getValue(), list2);
                    i10 |= 16;
                    break;
                case 5:
                    str2 = n9.w(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    i13 = n9.z(eVar, 6);
                    i10 |= 64;
                    break;
                case 7:
                    str3 = n9.w(eVar, 7);
                    i10 |= 128;
                    break;
                case 8:
                    j7 = n9.d(eVar, 8);
                    i10 |= 256;
                    break;
                case j1.d.f4947d /* 9 */:
                    str4 = n9.w(eVar, 9);
                    i10 |= 512;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new uj(i10, i11, str, list, i12, list2, str2, i13, str3, j7, str4);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
