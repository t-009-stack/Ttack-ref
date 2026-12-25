package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class mf implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final mf f1918a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, com.oxprobabillity.hardtack.mf, java.lang.Object] */
    static {
        ?? obj = new Object();
        f1918a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.ModuleSource", obj, 15);
        s0Var.l("id", false);
        s0Var.l("kind", false);
        s0Var.l("title", false);
        s0Var.l("summary", false);
        s0Var.l("symbol", false);
        s0Var.l("url", false);
        s0Var.l("bytes", false);
        s0Var.l("version", false);
        s0Var.l("fileName", false);
        s0Var.l("checksumURL", true);
        s0Var.l("sha256", true);
        s0Var.l("publisher", true);
        s0Var.l("license", true);
        s0Var.l("edition", true);
        s0Var.l("isStreamed", true);
        descriptor = s0Var;
    }

    @Override // m9.a
    public final void a(s9.o oVar, Object obj) {
        of ofVar = (of) obj;
        s8.j.f("value", ofVar);
        o9.e eVar = descriptor;
        s9.o a10 = oVar.a(eVar);
        c8.g[] gVarArr = of.f1993p;
        String str = ofVar.f1994a;
        boolean z3 = ofVar.f2007o;
        String str2 = ofVar.f2006n;
        String str3 = ofVar.f2005m;
        String str4 = ofVar.f2004l;
        String str5 = ofVar.f2003k;
        String str6 = ofVar.f2002j;
        a10.v(eVar, 0, str);
        a10.r(eVar, 1, (m9.a) gVarArr[1].getValue(), ofVar.f1995b);
        a10.v(eVar, 2, ofVar.f1996c);
        a10.v(eVar, 3, ofVar.f1997d);
        a10.v(eVar, 4, ofVar.e);
        a10.v(eVar, 5, ofVar.f1998f);
        a10.o(eVar, 6, ofVar.f1999g);
        a10.v(eVar, 7, ofVar.f2000h);
        a10.v(eVar, 8, ofVar.f2001i);
        if (a10.x(eVar) || str6 != null) {
            a10.q(eVar, 9, q9.c1.f7711a, str6);
        }
        if (a10.x(eVar) || str5 != null) {
            a10.q(eVar, 10, q9.c1.f7711a, str5);
        }
        if (a10.x(eVar) || !s8.j.b(str4, BuildConfig.FLAVOR)) {
            a10.v(eVar, 11, str4);
        }
        if (a10.x(eVar) || str3 != null) {
            a10.q(eVar, 12, q9.c1.f7711a, str3);
        }
        if (a10.x(eVar) || str2 != null) {
            a10.q(eVar, 13, q9.c1.f7711a, str2);
        }
        if (a10.x(eVar) || z3) {
            a10.c(eVar, 14, z3);
        }
        a10.w(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q9.z
    public final m9.a[] b() {
        c8.g[] gVarArr = of.f1993p;
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, gVarArr[1].getValue(), c1Var, c1Var, c1Var, c1Var, q9.l0.f7754a, c1Var, c1Var, f2.d.q(c1Var), f2.d.q(c1Var), c1Var, f2.d.q(c1Var), f2.d.q(c1Var), q9.g.f7728a};
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:4:0x002b. Please report as an issue. */
    @Override // m9.a
    public final Object c(p9.b bVar) {
        c8.g[] gVarArr;
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        c8.g[] gVarArr2 = of.f1993p;
        String str = null;
        String str2 = null;
        String str3 = null;
        lf lfVar = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        long j7 = 0;
        int i10 = 0;
        boolean z3 = true;
        boolean z10 = false;
        String str11 = null;
        String str12 = null;
        while (z3) {
            int x10 = n9.x(eVar);
            switch (x10) {
                case -1:
                    gVarArr = gVarArr2;
                    z3 = false;
                    gVarArr2 = gVarArr;
                case 0:
                    gVarArr = gVarArr2;
                    str3 = n9.w(eVar, 0);
                    i10 |= 1;
                    gVarArr2 = gVarArr;
                case BuildConfig.VERSION_CODE /* 1 */:
                    gVarArr = gVarArr2;
                    lfVar = (lf) n9.l(eVar, 1, (m9.a) gVarArr[1].getValue(), lfVar);
                    i10 |= 2;
                    gVarArr2 = gVarArr;
                case Logger.VERBOSE /* 2 */:
                    gVarArr = gVarArr2;
                    str4 = n9.w(eVar, 2);
                    i10 |= 4;
                    gVarArr2 = gVarArr;
                case Logger.DEBUG /* 3 */:
                    gVarArr = gVarArr2;
                    str5 = n9.w(eVar, 3);
                    i10 |= 8;
                    gVarArr2 = gVarArr;
                case Logger.INFO /* 4 */:
                    gVarArr = gVarArr2;
                    str6 = n9.w(eVar, 4);
                    i10 |= 16;
                    gVarArr2 = gVarArr;
                case 5:
                    gVarArr = gVarArr2;
                    str7 = n9.w(eVar, 5);
                    i10 |= 32;
                    gVarArr2 = gVarArr;
                case 6:
                    gVarArr = gVarArr2;
                    j7 = n9.d(eVar, 6);
                    i10 |= 64;
                    gVarArr2 = gVarArr;
                case 7:
                    gVarArr = gVarArr2;
                    str8 = n9.w(eVar, 7);
                    i10 |= 128;
                    gVarArr2 = gVarArr;
                case 8:
                    gVarArr = gVarArr2;
                    str9 = n9.w(eVar, 8);
                    i10 |= 256;
                    gVarArr2 = gVarArr;
                case j1.d.f4947d /* 9 */:
                    gVarArr = gVarArr2;
                    str = (String) n9.a(eVar, 9, q9.c1.f7711a, str);
                    i10 |= 512;
                    gVarArr2 = gVarArr;
                case j1.d.f4948f /* 10 */:
                    gVarArr = gVarArr2;
                    str11 = (String) n9.a(eVar, 10, q9.c1.f7711a, str11);
                    i10 |= 1024;
                    gVarArr2 = gVarArr;
                case 11:
                    gVarArr = gVarArr2;
                    str10 = n9.w(eVar, 11);
                    i10 |= 2048;
                    gVarArr2 = gVarArr;
                case 12:
                    gVarArr = gVarArr2;
                    str12 = (String) n9.a(eVar, 12, q9.c1.f7711a, str12);
                    i10 |= 4096;
                    gVarArr2 = gVarArr;
                case 13:
                    gVarArr = gVarArr2;
                    str2 = (String) n9.a(eVar, 13, q9.c1.f7711a, str2);
                    i10 |= 8192;
                    gVarArr2 = gVarArr;
                case 14:
                    z10 = n9.f(eVar, 14);
                    i10 |= 16384;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new of(i10, str3, lfVar, str4, str5, str6, str7, j7, str8, str9, str, str11, str10, str12, str2, z10);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
