package j3;

import f3.g;
import f3.m;
import h3.c;
import s8.j;
import x3.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public g f5450a;

    /* renamed from: b, reason: collision with root package name */
    public m f5451b;

    /* renamed from: c, reason: collision with root package name */
    public float f5452c = 1.0f;

    /* renamed from: d, reason: collision with root package name */
    public u4.m f5453d = u4.m.P;

    public abstract void a(float f10);

    public abstract void b(m mVar);

    public final void c(h0 h0Var, long j7, float f10, m mVar) {
        h3.b bVar = h0Var.P;
        if (this.f5452c != f10) {
            a(f10);
            this.f5452c = f10;
        }
        if (!j.b(this.f5451b, mVar)) {
            b(mVar);
            this.f5451b = mVar;
        }
        u4.m layoutDirection = h0Var.getLayoutDirection();
        if (this.f5453d != layoutDirection) {
            this.f5453d = layoutDirection;
        }
        int i10 = (int) (j7 >> 32);
        float intBitsToFloat = Float.intBitsToFloat((int) (bVar.c() >> 32)) - Float.intBitsToFloat(i10);
        int i11 = (int) (j7 & 4294967295L);
        float intBitsToFloat2 = Float.intBitsToFloat((int) (bVar.c() & 4294967295L)) - Float.intBitsToFloat(i11);
        ((c) bVar.Q.R).o(0.0f, 0.0f, intBitsToFloat, intBitsToFloat2);
        if (f10 > 0.0f) {
            try {
                if (Float.intBitsToFloat(i10) > 0.0f && Float.intBitsToFloat(i11) > 0.0f) {
                    e(h0Var);
                }
            } finally {
                ((c) bVar.Q.R).o(-0.0f, -0.0f, -intBitsToFloat, -intBitsToFloat2);
            }
        }
    }

    public abstract long d();

    public abstract void e(h0 h0Var);
}
