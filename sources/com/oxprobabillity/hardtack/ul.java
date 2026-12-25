package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class ul implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ hl Q;
    public final /* synthetic */ r8.a R;

    public /* synthetic */ ul(hl hlVar, r8.a aVar, int i10, int i11) {
        this.P = i11;
        this.Q = hlVar;
        this.R = aVar;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        k2.r rVar = (k2.r) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                jm.c(this.Q, this.R, rVar, k2.s.G(49));
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                jm.c(this.Q, this.R, rVar, k2.s.G(49));
                break;
            default:
                jm.g(this.Q, this.R, rVar, k2.s.G(49));
                break;
        }
        return c8.a0.f1343a;
    }
}
