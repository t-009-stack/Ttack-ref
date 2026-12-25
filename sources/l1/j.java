package l1;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class j implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ n1.a0 R;

    public /* synthetic */ j(n1.a0 a0Var, int i10, int i11) {
        this.P = i11;
        this.R = a0Var;
        this.Q = i10;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        boolean z3;
        boolean z10;
        boolean z11;
        switch (this.P) {
            case 0:
                k kVar = (k) this.R;
                k2.r rVar = (k2.r) obj;
                int intValue = ((Integer) obj2).intValue();
                if ((intValue & 3) != 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (rVar.T(intValue & 1, z3)) {
                    d2.h hVar = kVar.f6007b.f6005b;
                    int i10 = this.Q;
                    n1.i b10 = hVar.b(i10);
                    ((g) b10.f6747c).f6004c.j(kVar.f6008c, Integer.valueOf(i10 - b10.f6745a), rVar, 0);
                } else {
                    rVar.W();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                m1.h hVar2 = (m1.h) this.R;
                k2.r rVar2 = (k2.r) obj;
                int intValue2 = ((Integer) obj2).intValue();
                if ((intValue2 & 3) != 2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (rVar2.T(intValue2 & 1, z10)) {
                    d2.h hVar3 = hVar2.f6475b.f6473c;
                    int i11 = this.Q;
                    n1.i b11 = hVar3.b(i11);
                    ((m1.f) b11.f6747c).f6470c.j(m1.i.f6477a, Integer.valueOf(i11 - b11.f6745a), rVar2, 6);
                } else {
                    rVar2.W();
                }
                return c8.a0.f1343a;
            default:
                o1.p pVar = (o1.p) this.R;
                k2.r rVar3 = (k2.r) obj;
                int intValue3 = ((Integer) obj2).intValue();
                if ((intValue3 & 3) != 2) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (rVar3.T(intValue3 & 1, z11)) {
                    d2.h k10 = pVar.f7002b.k();
                    int i12 = this.Q;
                    n1.i b12 = k10.b(i12);
                    ((o1.k) b12.f6747c).f6998b.j(o1.s.f7032a, Integer.valueOf(i12 - b12.f6745a), rVar3, 0);
                } else {
                    rVar3.W();
                }
                return c8.a0.f1343a;
        }
    }
}
