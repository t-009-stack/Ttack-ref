package b1;

import com.oxprobabillity.hardtack.cp;
import com.oxprobabillity.hardtack.hl;
import com.oxprobabillity.hardtack.ka;
import com.oxprobabillity.hardtack.pl;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class p1 implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ p1(Object obj, float f10, int i10) {
        this.P = i10;
        this.R = obj;
        this.Q = f10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        boolean z3;
        switch (this.P) {
            case 0:
                s1 s1Var = (s1) this.R;
                long longValue = ((Long) obj).longValue();
                boolean g5 = s1Var.g();
                k2.h1 h1Var = s1Var.f670g;
                if (!g5) {
                    if (h1Var.h() == Long.MIN_VALUE) {
                        h1Var.i(longValue);
                        s1Var.f665a.f654a.setValue(Boolean.TRUE);
                    }
                    long h6 = longValue - h1Var.h();
                    float f10 = this.Q;
                    if (f10 != 0.0f) {
                        h6 = u8.b.J(h6 / f10);
                    }
                    if (s1Var.f666b == null) {
                        s1Var.f669f.i(h6);
                    }
                    if (f10 == 0.0f) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    s1Var.h(h6, z3);
                }
                return c8.a0.f1343a;
            default:
                hl hlVar = (hl) this.R;
                double intBitsToFloat = Float.intBitsToFloat((int) (((e3.b) obj).f3041a >> 32));
                double d10 = this.Q;
                cp b10 = hlVar.c().b(intBitsToFloat / d10, Float.intBitsToFloat((int) (r15.f3041a & 4294967295L)) / d10, hlVar.f1751l, hlVar.f1752m);
                double c10 = (26 / hlVar.c().c(hlVar.f1751l, hlVar.f1752m)) / 0.017453292519943295d;
                pl j7 = hlVar.j(b10, c10, true);
                if (j7 == null) {
                    j7 = hlVar.j(b10, c10, false);
                }
                if (j7 != null) {
                    ka.a(2);
                } else {
                    j7 = null;
                }
                hlVar.m(j7);
                return c8.a0.f1343a;
        }
    }
}
