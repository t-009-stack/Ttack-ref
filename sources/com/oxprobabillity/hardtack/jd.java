package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class jd implements androidx.lifecycle.r {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ jd(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // androidx.lifecycle.r
    public final void g(androidx.lifecycle.t tVar, androidx.lifecycle.n nVar) {
        int i10 = this.P;
        Object obj = this.Q;
        switch (i10) {
            case 0:
                ((k2.z0) obj).setValue(tVar.g().f495c);
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                g6.a aVar = (g6.a) obj;
                if (nVar == androidx.lifecycle.n.ON_START) {
                    aVar.f3912h = true;
                    return;
                } else {
                    if (nVar == androidx.lifecycle.n.ON_STOP) {
                        aVar.f3912h = false;
                        return;
                    }
                    return;
                }
            default:
                ((r8.c) obj).g(nVar);
                return;
        }
    }
}
