package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class fl implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;

    public /* synthetic */ fl(long j7, int i10) {
        this.P = i10;
        this.Q = j7;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        d9.k kVar;
        Object d10;
        switch (this.P) {
            case 0:
                return Double.valueOf(Math.min(1.0d, (((Long) obj).longValue() - this.Q) / 9.0E8d));
            case BuildConfig.VERSION_CODE /* 1 */:
                long j7 = this.Q;
                k2.d dVar = (k2.d) obj;
                r8.c cVar = dVar.f5546b;
                if (cVar != null && (kVar = dVar.f5545a) != null) {
                    try {
                        d10 = cVar.g(Long.valueOf(j7));
                    } catch (Throwable th) {
                        d10 = za.b.d(th);
                    }
                    kVar.q(d10);
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                c3.d dVar2 = (c3.d) obj;
                float intBitsToFloat = Float.intBitsToFloat((int) (dVar2.P.c() >> 32)) / 2.0f;
                return dVar2.a(new f1.c3(intBitsToFloat, d2.f1.q(dVar2, intBitsToFloat), new f3.m(this.Q, 5), 3));
            default:
                ((f4.a0) obj).a(d2.s0.f2741c, new d2.r0(s1.e0.P, this.Q, d2.q0.Q, true));
                return c8.a0.f1343a;
        }
    }
}
