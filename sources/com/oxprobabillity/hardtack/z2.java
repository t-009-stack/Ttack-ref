package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z2 implements r8.c {
    public final /* synthetic */ int P;
    public Object Q;

    public /* synthetic */ z2() {
        this.P = 4;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        switch (this.P) {
            case 0:
                ((a9.h) this.Q).get(((Number) obj).intValue());
                return null;
            case BuildConfig.VERSION_CODE /* 1 */:
                if (s1.m0.f8369a.a(((p3.b) obj).f7569a) == s1.i0.f8337h0) {
                    ((d2.d1) this.Q).b();
                    z3 = true;
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case Logger.VERBOSE /* 2 */:
                d9.k kVar = (d9.k) this.Q;
                c8.a0 a0Var = c8.a0.f1343a;
                kVar.q(a0Var);
                return a0Var;
            case Logger.DEBUG /* 3 */:
                ((k2.g) this.Q).cancel();
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                r3.a0 a0Var2 = (r3.a0) this.Q;
                if (a0Var2 != null) {
                    a0Var2.f7873c = booleanValue;
                }
                return c8.a0.f1343a;
            default:
                float[] fArr = ((f3.d0) obj).f3520a;
                v3.u uVar = (v3.u) this.Q;
                if (uVar.F()) {
                    v3.x.h(uVar).R(uVar, fArr);
                }
                return c8.a0.f1343a;
        }
    }

    public /* synthetic */ z2(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }
}
