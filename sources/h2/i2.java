package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i2 implements r8.f {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;

    public /* synthetic */ i2(String str, int i10) {
        this.P = i10;
        this.Q = str;
    }

    @Override // r8.f
    public final Object c(Object obj, Object obj2, Object obj3) {
        boolean z3;
        boolean i10;
        int i11;
        boolean z10;
        boolean i12;
        int i13;
        switch (this.P) {
            case 0:
                h8 h8Var = (h8) obj;
                k2.r rVar = (k2.r) obj2;
                int intValue = ((Number) obj3).intValue();
                if ((intValue & 6) == 0) {
                    if ((intValue & 8) == 0) {
                        i10 = rVar.g(h8Var);
                    } else {
                        i10 = rVar.i(h8Var);
                    }
                    if (i10) {
                        i11 = 4;
                    } else {
                        i11 = 2;
                    }
                    intValue |= i11;
                }
                if ((intValue & 19) != 18) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    f8.a(h8Var, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, s2.i.c(1905952188, new w0(this.Q, 1), rVar), rVar, (intValue & 14) | 805306368);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            default:
                h8 h8Var2 = (h8) obj;
                k2.r rVar2 = (k2.r) obj2;
                int intValue2 = ((Number) obj3).intValue();
                if ((intValue2 & 6) == 0) {
                    if ((intValue2 & 8) == 0) {
                        i12 = rVar2.g(h8Var2);
                    } else {
                        i12 = rVar2.i(h8Var2);
                    }
                    if (i12) {
                        i13 = 4;
                    } else {
                        i13 = 2;
                    }
                    intValue2 |= i13;
                }
                if ((intValue2 & 19) != 18) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    f8.a(h8Var2, null, 0.0f, null, 0L, 0L, 0.0f, 0.0f, s2.i.c(-999924215, new w0(this.Q, 2), rVar2), rVar2, (intValue2 & 14) | 805306368);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
        }
    }
}
