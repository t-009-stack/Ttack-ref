package h2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o5 implements q3.a {
    public final /* synthetic */ s5 P;
    public final /* synthetic */ r8.c Q;

    public o5(s5 s5Var, r8.c cVar) {
        f1.n1 n1Var = f1.n1.P;
        this.P = s5Var;
        this.Q = cVar;
    }

    @Override // q3.a
    public final Object H(long j7, h8.c cVar) {
        f1.n1 n1Var = f1.n1.P;
        float c10 = u4.q.c(j7);
        s5 s5Var = this.P;
        float f10 = s5Var.f4360d.f();
        float c11 = s5Var.f4360d.d().c();
        if (c10 < 0.0f && f10 > c11) {
            this.Q.g(new Float(c10));
        } else {
            j7 = 0;
        }
        return new u4.q(j7);
    }

    @Override // q3.a
    public final long M(long j7, int i10, long j9) {
        float h6;
        if (i10 == 1) {
            i2.o oVar = this.P.f4360d;
            f1.n1 n1Var = f1.n1.P;
            float e = oVar.e(Float.intBitsToFloat((int) (4294967295L & j9)));
            k2.f1 f1Var = oVar.f4613j;
            if (Float.isNaN(f1Var.h())) {
                h6 = 0.0f;
            } else {
                h6 = f1Var.h();
            }
            f1Var.i(e);
            return a(e - h6);
        }
        return 0L;
    }

    @Override // q3.a
    public final Object Z(long j7, long j9, h8.c cVar) {
        f1.n1 n1Var = f1.n1.P;
        this.Q.g(new Float(u4.q.c(j9)));
        return new u4.q(j9);
    }

    public final long a(float f10) {
        f1.n1 n1Var = f1.n1.P;
        f1.n1 n1Var2 = f1.n1.P;
        return (Float.floatToRawIntBits(f10) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
    }

    @Override // q3.a
    public final long i(long j7, int i10) {
        f1.n1 n1Var = f1.n1.P;
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 & 4294967295L));
        float f10 = 0.0f;
        if (intBitsToFloat < 0.0f && i10 == 1) {
            i2.o oVar = this.P.f4360d;
            float e = oVar.e(intBitsToFloat);
            k2.f1 f1Var = oVar.f4613j;
            if (!Float.isNaN(f1Var.h())) {
                f10 = f1Var.h();
            }
            f1Var.i(e);
            return a(e - f10);
        }
        return 0L;
    }
}
