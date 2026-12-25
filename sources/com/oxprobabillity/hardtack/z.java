package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class z implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ z(Object obj, boolean z3, int i10) {
        this.P = i10;
        this.R = obj;
        this.Q = z3;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        boolean z3 = this.Q;
        c8.a0 a0Var = c8.a0.f1343a;
        Object obj3 = this.R;
        switch (i10) {
            case 0:
                ((Integer) obj2).getClass();
                c0.c((p8) obj3, z3, (k2.r) obj, k2.s.G(1));
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                d9.z.r(h7.f1718b, null, null, new ce(((Long) obj).longValue(), ((Long) obj2).longValue(), (y7.g) obj3, this.Q, null), 3);
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                h3.e eVar = (h3.e) obj;
                h2.a6 a6Var = h2.a6.f4078a;
                long a10 = ((h2.u5) obj3).a(z3, true);
                float f10 = h2.a6.f4079b;
                h3.e.g0(eVar, a10, eVar.z(f10) / 2.0f, ((e3.b) obj2).f3041a, null, 0, 120);
                return a0Var;
            default:
                ((Integer) obj2).getClass();
                s1.m0.j((d2.v1) obj3, z3, (k2.r) obj, k2.s.G(1));
                return a0Var;
        }
    }

    public /* synthetic */ z(Object obj, boolean z3, int i10, int i11) {
        this.P = i11;
        this.R = obj;
        this.Q = z3;
    }
}
