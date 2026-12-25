package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class t implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ s5 Q;

    public /* synthetic */ t(s5 s5Var, int i10) {
        this.P = i10;
        this.Q = s5Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        float f10;
        float f11;
        float f12;
        float f13;
        f3.l0 l0Var = (f3.l0) obj;
        switch (this.P) {
            case 0:
                i2.o oVar = this.Q.f4360d;
                float h6 = oVar.f4613j.h();
                float c10 = oVar.d().c();
                if (h6 < c10) {
                    f10 = c10 - h6;
                } else {
                    f10 = 0.0f;
                }
                if (f10 > 0.0f) {
                    f11 = (Float.intBitsToFloat((int) (l0Var.f3548d0 & 4294967295L)) + f10) / Float.intBitsToFloat((int) (4294967295L & l0Var.f3548d0));
                } else {
                    f11 = 1.0f;
                }
                l0Var.h(f11);
                l0Var.n(f3.y.h(0.5f, 0.0f));
                break;
            default:
                i2.o oVar2 = this.Q.f4360d;
                float h10 = oVar2.f4613j.h();
                float c11 = oVar2.d().c();
                if (h10 < c11) {
                    f12 = c11 - h10;
                } else {
                    f12 = 0.0f;
                }
                if (f12 > 0.0f) {
                    f13 = 1 / ((Float.intBitsToFloat((int) (l0Var.f3548d0 & 4294967295L)) + f12) / Float.intBitsToFloat((int) (l0Var.f3548d0 & 4294967295L)));
                } else {
                    f13 = 1.0f;
                }
                l0Var.h(f13);
                l0Var.n(f3.y.h(0.5f, 0.0f));
                break;
        }
        return c8.a0.f1343a;
    }
}
