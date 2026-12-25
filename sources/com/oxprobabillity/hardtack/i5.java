package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class i5 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.a Q;
    public final /* synthetic */ r8.a R;

    public /* synthetic */ i5(r8.a aVar, r8.a aVar2, int i10) {
        this.P = i10;
        this.Q = aVar;
        this.R = aVar2;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        boolean z10;
        switch (this.P) {
            case 0:
                s8.j.f("$this$DisposableEffect", (k2.i0) obj);
                this.Q.a();
                return new c.b(3, this.R);
            case BuildConfig.VERSION_CODE /* 1 */:
                v1.g gVar = (v1.g) obj;
                this.Q.a();
                r8.a aVar = this.R;
                if (aVar != null) {
                    z3 = ((Boolean) aVar.a()).booleanValue();
                } else {
                    z3 = true;
                }
                if (z3) {
                    gVar.close();
                }
                return c8.a0.f1343a;
            default:
                v1.g gVar2 = (v1.g) obj;
                this.Q.a();
                r8.a aVar2 = this.R;
                if (aVar2 != null) {
                    z10 = ((Boolean) aVar2.a()).booleanValue();
                } else {
                    z10 = true;
                }
                if (z10) {
                    gVar2.close();
                }
                return c8.a0.f1343a;
        }
    }
}
