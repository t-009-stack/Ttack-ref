package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class w implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ ag Q;
    public final /* synthetic */ r9 R;

    public /* synthetic */ w(ag agVar, r9 r9Var, int i10) {
        this.P = i10;
        this.Q = agVar;
        this.R = r9Var;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.f1449a.g(new ug(this.R.f2096a));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                this.Q.f1449a.g(new ug(this.R.f2096a));
                break;
            case Logger.VERBOSE /* 2 */:
                this.Q.f1449a.g(new ug(this.R.f2096a));
                break;
            case Logger.DEBUG /* 3 */:
                this.Q.f1449a.g(new ug(this.R.f2096a));
                break;
            default:
                this.Q.f1449a.g(new ug(this.R.f2096a));
                break;
        }
        return c8.a0.f1343a;
    }
}
