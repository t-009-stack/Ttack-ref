package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class p2 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ ag Q;
    public final /* synthetic */ String R;

    public /* synthetic */ p2(ag agVar, String str, int i10) {
        this.P = i10;
        this.Q = agVar;
        this.R = str;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.f1449a.g(new eh(this.R));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                this.Q.f1449a.g(new eh(this.R));
                break;
            default:
                this.Q.f1449a.g(new pg(this.R));
                break;
        }
        return c8.a0.f1343a;
    }
}
