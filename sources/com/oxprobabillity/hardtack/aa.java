package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class aa implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ r9 Q;

    public /* synthetic */ aa(r9 r9Var, int i10) {
        this.P = i10;
        this.Q = r9Var;
    }

    @Override // r8.a
    public final Object a() {
        LinkedHashSet D;
        String str;
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        r9 r9Var = this.Q;
        switch (i10) {
            case 0:
                j7.a(new s2.d(new b2.k(3, r9Var), true, -328987076));
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                ArrayList arrayList = z9.f2436a;
                String str2 = r9Var.f2096a;
                s8.j.f("id", str2);
                uk.f2252a.getClass();
                if (uk.i().contains(str2)) {
                    D = d8.h0.A(uk.i(), str2);
                } else {
                    D = d8.h0.D(uk.i(), str2);
                }
                uk.f2270t.E(uk.f2253b[17], D);
                ka.a(2);
                return a0Var;
            default:
                String str3 = r9Var.f2097b;
                String b10 = r9Var.b();
                h1.P.getClass();
                h1 e = lp.e(r9Var);
                if (e == null || (str = a1.a.m("\n\n", e.a())) == null) {
                    str = BuildConfig.FLAVOR;
                }
                p.l(str3 + "\n\n" + b10 + str);
                return a0Var;
        }
    }
}
