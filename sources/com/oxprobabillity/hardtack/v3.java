package com.oxprobabillity.hardtack;

import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v3 implements r8.a {
    public final /* synthetic */ String P;
    public final /* synthetic */ yc Q;
    public final /* synthetic */ ag R;
    public final /* synthetic */ String S;
    public final /* synthetic */ k2.z0 T;
    public final /* synthetic */ b8.y0 U;

    public v3(String str, yc ycVar, ag agVar, String str2, k2.z0 z0Var, b8.y0 y0Var) {
        this.P = str;
        this.Q = ycVar;
        this.R = agVar;
        this.S = str2;
        this.T = z0Var;
        this.U = y0Var;
    }

    @Override // r8.a
    public final Object a() {
        String str = this.Q.f2401a;
        Locale locale = Locale.ROOT;
        String str2 = this.P;
        String lowerCase = str2.toLowerCase(locale);
        s8.j.e("toLowerCase(...)", lowerCase);
        if (!a9.u.J(lowerCase, ".pdf")) {
            this.R.f1449a.g(new bh(this.S, str2));
        } else {
            k2.z0 z0Var = this.T;
            z0Var.setValue(str2);
            d9.z.r(h7.f1718b, null, null, new b1.f(str, str2, this.U, z0Var, (h8.c) null), 3);
        }
        return c8.a0.f1343a;
    }
}
