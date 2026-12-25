package o1;

import f1.n1;
import java.util.concurrent.CancellationException;
import k2.f1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements q3.a {
    public final b P;

    public a(b bVar) {
        n1 n1Var = n1.P;
        this.P = bVar;
    }

    @Override // q3.a
    public final long M(long j7, int i10, long j9) {
        if (i10 == 2) {
            n1 n1Var = n1.P;
            if (Float.intBitsToFloat((int) (j9 >> 32)) != 0.0f) {
                throw new CancellationException("Scroll cancelled");
            }
            return 0L;
        }
        return 0L;
    }

    @Override // q3.a
    public final Object Z(long j7, long j9, h8.c cVar) {
        n1 n1Var = n1.P;
        n1 n1Var2 = n1.P;
        return new u4.q(u4.q.a(j9, 0.0f, 0.0f, 1));
    }

    @Override // q3.a
    public final long i(long j7, int i10) {
        n1 n1Var = n1.P;
        b bVar = this.P;
        t tVar = bVar.f6947d;
        if (i10 == 1 && Math.abs(((f1) tVar.f7036d).h()) > 1.0E-6d) {
            int i11 = (int) (j7 >> 32);
            if (Math.abs(Float.intBitsToFloat(i11)) > 0.0f) {
                float h6 = ((f1) tVar.f7036d).h() * bVar.n();
                float f10 = ((bVar.l().f7013b + bVar.l().f7014c) * (-Math.signum(((f1) tVar.f7036d).h()))) + h6;
                if (((f1) tVar.f7036d).h() > 0.0f) {
                    f10 = h6;
                    h6 = f10;
                }
                float f11 = -bVar.f6953k.e(-f2.e.k(Float.intBitsToFloat(i11), h6, f10));
                n1 n1Var2 = n1.P;
                float intBitsToFloat = Float.intBitsToFloat((int) (j7 & 4294967295L));
                return (Float.floatToRawIntBits(intBitsToFloat) & 4294967295L) | (Float.floatToRawIntBits(f11) << 32);
            }
            return 0L;
        }
        return 0L;
    }
}
