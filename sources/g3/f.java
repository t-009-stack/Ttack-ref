package g3;

import f3.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f extends g {
    public final q e;

    /* renamed from: f, reason: collision with root package name */
    public final q f3838f;

    /* renamed from: g, reason: collision with root package name */
    public final float[] f3839g;

    public f(q qVar, q qVar2) {
        super(qVar2, qVar, qVar2, null);
        float[] g5;
        this.e = qVar;
        this.f3838f = qVar2;
        float[] fArr = a.f3805b.f3806a;
        s sVar = qVar.f3854d;
        float[] fArr2 = qVar.f3858i;
        s sVar2 = qVar2.f3854d;
        float[] fArr3 = qVar2.f3859j;
        if (j.d(sVar, sVar2)) {
            g5 = j.g(fArr3, fArr2);
        } else {
            float[] a10 = sVar.a();
            float[] a11 = sVar2.a();
            s sVar3 = j.f3846b;
            g5 = j.g(j.d(sVar2, sVar3) ? fArr3 : j.f(j.g(j.c(fArr, a11, new float[]{0.964212f, 1.0f, 0.825188f}), qVar2.f3858i)), j.d(sVar, sVar3) ? fArr2 : j.g(j.c(fArr, a10, new float[]{0.964212f, 1.0f, 0.825188f}), fArr2));
        }
        this.f3839g = g5;
    }

    @Override // g3.g
    public final long a(long j7) {
        float h6 = f3.s.h(j7);
        float g5 = f3.s.g(j7);
        float e = f3.s.e(j7);
        float d10 = f3.s.d(j7);
        m mVar = this.e.f3865p;
        float c10 = (float) mVar.c(h6);
        float c11 = (float) mVar.c(g5);
        float c12 = (float) mVar.c(e);
        float[] fArr = this.f3839g;
        float f10 = (fArr[6] * c12) + (fArr[3] * c11) + (fArr[0] * c10);
        float f11 = (fArr[7] * c12) + (fArr[4] * c11) + (fArr[1] * c10);
        float f12 = (fArr[8] * c12) + (fArr[5] * c11) + (fArr[2] * c10);
        q qVar = this.f3838f;
        float c13 = (float) qVar.f3862m.c(f10);
        m mVar2 = qVar.f3862m;
        return y.b(c13, (float) mVar2.c(f11), (float) mVar2.c(f12), d10, qVar);
    }
}
