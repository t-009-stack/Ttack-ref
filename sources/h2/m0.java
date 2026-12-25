package h2;

import com.github.luben.zstd.BuildConfig;
import java.util.WeakHashMap;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 implements r8.e {
    public static final m0 Q = new m0(0);
    public static final m0 R = new m0(1);
    public static final m0 S = new m0(2);
    public static final m0 T = new m0(3);
    public final /* synthetic */ int P;

    public /* synthetic */ m0(int i10) {
        this.P = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        c8.a0 a0Var = c8.a0.f1343a;
        boolean z3 = false;
        switch (i10) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                }
                if (rVar.T(intValue & 1, z3)) {
                    s.f4343a.a(null, 0.0f, 0.0f, null, 0L, rVar, 196608);
                } else {
                    rVar.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z3 = true;
                }
                if (rVar2.T(intValue2 & 1, z3)) {
                    s.f4343a.a(null, 0.0f, 0.0f, null, 0L, rVar2, 196608);
                } else {
                    rVar2.W();
                }
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Number) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z3 = true;
                }
                if (!rVar3.T(intValue3 & 1, z3)) {
                    rVar3.W();
                }
                return a0Var;
            default:
                k2.r rVar4 = (k2.r) obj;
                ((Number) obj2).intValue();
                rVar4.c0(-511854661);
                s sVar = s.f4343a;
                WeakHashMap weakHashMap = j1.f2.f4969w;
                j1.d1 d1Var = new j1.d1(j1.u.f(rVar4).f4980l, 48);
                rVar4.q(false);
                return d1Var;
        }
    }
}
