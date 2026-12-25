package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w0 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    public /* synthetic */ w0(String str, int i10) {
        this.P = i10;
        this.Q = str;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        switch (this.P) {
            case 0:
                k2.r rVar = (k2.r) obj;
                int intValue = ((Number) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    Object Q = rVar.Q();
                    if (Q == k2.m.f5607a) {
                        Q = new z(1);
                        rVar.m0(Q);
                    }
                    c7.b(this.Q, f4.p.a(y2.o.f9663a, (r8.c) Q), 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, rVar, 0, 0, 262140);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Number) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    c7.b(this.Q, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, rVar2, 0, 0, 262142);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            default:
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Number) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar3.T(intValue3 & 1, z11)) {
                    c7.b(this.Q, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, null, rVar3, 0, 0, 262142);
                } else {
                    rVar3.W();
                }
                return c8.a0.f1343a;
        }
    }
}
