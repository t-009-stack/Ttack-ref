package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class m4 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ l1.w Q;

    public /* synthetic */ m4(l1.w wVar, int i10) {
        this.P = i10;
        this.Q = wVar;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // r8.a
    public final Object a() {
        boolean z3;
        int h6;
        int i10 = this.P;
        l1.w wVar = this.Q;
        switch (i10) {
            case 0:
                if (wVar.e.f6074b.h() > 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case BuildConfig.VERSION_CODE /* 1 */:
                h6 = wVar.e.f6074b.h();
                return Integer.valueOf(h6);
            default:
                h6 = wVar.h().f6050n;
                return Integer.valueOf(h6);
        }
    }
}
