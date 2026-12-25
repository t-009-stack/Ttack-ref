package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q1 implements q9.z {

    /* renamed from: a, reason: collision with root package name */
    public static final q1 f2054a;
    private static final o9.e descriptor;

    /* JADX WARN: Type inference failed for: r0v0, types: [q9.z, java.lang.Object, com.oxprobabillity.hardtack.q1] */
    static {
        ?? obj = new Object();
        f2054a = obj;
        q9.s0 s0Var = new q9.s0("com.oxprobabillity.hardtack.CatalogEntry", obj, 13);
        s0Var.l("i", true);
        s0Var.l("n", true);
        s0Var.l("f", true);
        s0Var.l("t", true);
        s0Var.l("s", true);
        s0Var.l("l", true);
        s0Var.l("c", true);
        s0Var.l("g", true);
        s0Var.l("a", true);
        s0Var.l("u", true);
        s0Var.l("b", true);
        s0Var.l("d", true);
        s0Var.l("h", true);
        descriptor = s0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fe, code lost:
    
        if (s8.j.b(r0, com.github.luben.zstd.BuildConfig.FLAVOR) == false) goto L74;
     */
    @Override // m9.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(s9.o r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.q1.a(s9.o, java.lang.Object):void");
    }

    @Override // q9.z
    public final m9.a[] b() {
        q9.c1 c1Var = q9.c1.f7711a;
        return new m9.a[]{c1Var, c1Var, c1Var, c1Var, c1Var, c1Var, c1Var, c1Var, q9.f0.f7724a, c1Var, q9.l0.f7754a, c1Var, f2.d.q(c1Var)};
    }

    @Override // m9.a
    public final Object c(p9.b bVar) {
        o9.e eVar = descriptor;
        p9.a n9 = bVar.n(eVar);
        String str = null;
        int i10 = 0;
        int i11 = 0;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String str10 = null;
        String str11 = null;
        long j7 = 0;
        boolean z3 = true;
        while (z3) {
            int x10 = n9.x(eVar);
            switch (x10) {
                case -1:
                    z3 = false;
                    break;
                case 0:
                    str2 = n9.w(eVar, 0);
                    i10 |= 1;
                    break;
                case BuildConfig.VERSION_CODE /* 1 */:
                    str3 = n9.w(eVar, 1);
                    i10 |= 2;
                    break;
                case Logger.VERBOSE /* 2 */:
                    str4 = n9.w(eVar, 2);
                    i10 |= 4;
                    break;
                case Logger.DEBUG /* 3 */:
                    str5 = n9.w(eVar, 3);
                    i10 |= 8;
                    break;
                case Logger.INFO /* 4 */:
                    str6 = n9.w(eVar, 4);
                    i10 |= 16;
                    break;
                case 5:
                    str7 = n9.w(eVar, 5);
                    i10 |= 32;
                    break;
                case 6:
                    str8 = n9.w(eVar, 6);
                    i10 |= 64;
                    break;
                case 7:
                    str9 = n9.w(eVar, 7);
                    i10 |= 128;
                    break;
                case 8:
                    i11 = n9.z(eVar, 8);
                    i10 |= 256;
                    break;
                case j1.d.f4947d /* 9 */:
                    str10 = n9.w(eVar, 9);
                    i10 |= 512;
                    break;
                case j1.d.f4948f /* 10 */:
                    j7 = n9.d(eVar, 10);
                    i10 |= 1024;
                    break;
                case 11:
                    str11 = n9.w(eVar, 11);
                    i10 |= 2048;
                    break;
                case 12:
                    str = (String) n9.a(eVar, 12, q9.c1.f7711a, str);
                    i10 |= 4096;
                    break;
                default:
                    throw new m9.c(x10);
            }
        }
        n9.y(eVar);
        return new s1(i10, str2, str3, str4, str5, str6, str7, str8, str9, i11, str10, j7, str11, str);
    }

    @Override // m9.a
    public final o9.e d() {
        return descriptor;
    }
}
