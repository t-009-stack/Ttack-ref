package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class n2 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.a Q;

    public /* synthetic */ n2(int i10, r8.a aVar) {
        this.P = i10;
        this.Q = aVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.P) {
            case 0:
                s8.j.f("it", (String) obj);
                this.Q.a();
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                lh lhVar = (lh) obj;
                s8.j.f("it", lhVar);
                this.Q.a();
                rk.b(lhVar);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                return (e3.b) this.Q.a();
            case Logger.DEBUG /* 3 */:
                return (e3.b) this.Q.a();
            case Logger.INFO /* 4 */:
                this.Q.a();
                return c8.a0.f1343a;
            case 5:
                this.Q.a();
                return c8.a0.f1343a;
            case 6:
                this.Q.a();
                return c8.a0.f1343a;
            default:
                ((Float) obj).floatValue();
                return Float.valueOf(((Number) this.Q.a()).floatValue());
        }
    }
}
