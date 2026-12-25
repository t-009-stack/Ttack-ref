package v4;

import u4.i;
import y0.r0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[] f9089a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* renamed from: b, reason: collision with root package name */
    public static volatile r0 f9090b = new r0(0);

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f9091c;

    static {
        Object[] objArr = new Object[0];
        f9091c = objArr;
        synchronized (objArr) {
            f9090b.e((int) 115.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f9090b.e((int) 130.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f9090b.e((int) 150.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f9090b.e((int) 180.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f9090b.e((int) 200.0f, new c(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f9090b.P[0] / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        i.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static a a(float f10) {
        float f11;
        a aVar;
        float f12;
        float[] fArr = f9089a;
        if (f10 >= 1.03f) {
            int i10 = (int) (f10 * 100.0f);
            a aVar2 = (a) f9090b.d(i10);
            if (aVar2 != null) {
                return aVar2;
            }
            r0 r0Var = f9090b;
            int a10 = z0.a.a(r0Var.R, i10, r0Var.P);
            if (a10 >= 0) {
                return (a) f9090b.f(a10);
            }
            int i11 = -(a10 + 1);
            int i12 = i11 - 1;
            if (i11 >= f9090b.R) {
                c cVar = new c(new float[]{1.0f}, new float[]{f10});
                b(f10, cVar);
                return cVar;
            }
            if (i12 < 0) {
                aVar = new c(fArr, fArr);
                f11 = 1.0f;
            } else {
                f11 = f9090b.P[i12] / 100.0f;
                aVar = (a) f9090b.f(i12);
            }
            float f13 = f9090b.P[i11] / 100.0f;
            if (f11 == f13) {
                f12 = 0.0f;
            } else {
                f12 = (f10 - f11) / (f13 - f11);
            }
            float max = (Math.max(0.0f, Math.min(1.0f, f12)) * 1.0f) + 0.0f;
            a aVar3 = (a) f9090b.f(i11);
            float[] fArr2 = new float[9];
            for (int i13 = 0; i13 < 9; i13++) {
                float f14 = fArr[i13];
                float b10 = aVar.b(f14);
                fArr2[i13] = ((aVar3.b(f14) - b10) * max) + b10;
            }
            c cVar2 = new c(fArr, fArr2);
            b(f10, cVar2);
            return cVar2;
        }
        return null;
    }

    public static void b(float f10, c cVar) {
        synchronized (f9091c) {
            r0 clone = f9090b.clone();
            clone.e((int) (f10 * 100.0f), cVar);
            f9090b = clone;
        }
    }
}
