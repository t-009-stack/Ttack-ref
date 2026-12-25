package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 implements r8.f {
    public static final p0 Q = new p0(0);
    public static final p0 R = new p0(1);
    public static final p0 S = new p0(2);
    public final /* synthetic */ int P;

    public /* synthetic */ p0(int i10) {
        this.P = i10;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        int i10 = this.P;
        boolean z3 = false;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 17) != 16) {
                    z3 = true;
                }
                if (rVar.T(intValue & 1, z3)) {
                    c7.b(i2.h.l(2131624039, rVar), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, rVar, 0, 0, 262142);
                } else {
                    rVar.W();
                }
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Number) obj3).intValue();
                if ((intValue2 & 17) != 16) {
                    z3 = true;
                }
                if (rVar2.T(intValue2 & 1, z3)) {
                    c7.b(i2.h.l(2131624027, rVar2), null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, rVar2, 0, 0, 262142);
                } else {
                    rVar2.W();
                }
                return a0Var;
            default:
                h3.e eVar = (h3.e) obj;
                long j7 = ((e3.b) obj2).f3041a;
                long j9 = ((f3.s) obj3).f3588a;
                a6 a6Var = a6.f4078a;
                h3.e.g0(eVar, j9, eVar.z(a6.f4080c) / 2.0f, j7, null, 0, 120);
                return a0Var;
        }
    }
}
