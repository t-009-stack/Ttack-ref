package b1;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class z implements y, p.a, g3.i, z.d1, k2.g, n4.d0 {
    public final /* synthetic */ int P;

    public /* synthetic */ z(int i10) {
        this.P = i10;
    }

    @Override // p.a
    public Object apply(Object obj) {
        switch (this.P) {
            case BuildConfig.VERSION_CODE /* 1 */:
                return obj;
            case 18:
                return t0.g.f8556b;
            default:
                return null;
        }
    }

    @Override // n4.d0
    public n4.b0 b(i4.g gVar) {
        return new n4.b0(gVar, n4.o.f6856a);
    }

    @Override // g3.i
    public double c(double d10) {
        double d11;
        double d12;
        double d13;
        double d14;
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                if (d10 < 0.0d) {
                    d11 = -d10;
                } else {
                    d11 = d10;
                }
                if (d11 >= 0.0031308049535603718d) {
                    d12 = (Math.pow(d11, 0.4166666666666667d) - 0.05213270142180095d) / 0.9478672985781991d;
                } else {
                    d12 = d11 / 0.07739938080495357d;
                }
                return Math.copySign(d12, d10);
            case Logger.DEBUG /* 3 */:
                if (d10 < 0.0d) {
                    d13 = -d10;
                } else {
                    d13 = d10;
                }
                if (d13 >= 0.04045d) {
                    d14 = Math.pow((0.9478672985781991d * d13) + 0.05213270142180095d, 2.4d);
                } else {
                    d14 = d13 * 0.07739938080495357d;
                }
                return Math.copySign(d14, d10);
            case Logger.INFO /* 4 */:
                float[] fArr = g3.d.f3814a;
                return g3.d.b(g3.d.f3816c, d10);
            case 5:
                float[] fArr2 = g3.d.f3814a;
                return g3.d.a(g3.d.f3816c, d10);
            case 6:
                float[] fArr3 = g3.d.f3814a;
                return g3.d.d(g3.d.f3817d, d10);
            case 7:
                float[] fArr4 = g3.d.f3814a;
                return g3.d.c(g3.d.f3817d, d10);
            default:
                return d10;
        }
    }

    @Override // z.d1
    public void y(z.n1 n1Var) {
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(n1Var.f10502b.getWidth(), n1Var.f10502b.getHeight());
        surfaceTexture.detachFromGLContext();
        Surface surface = new Surface(surfaceTexture);
        n1Var.a(surface, f2.g.w(), new j0.d(0, surface, surfaceTexture));
    }

    @Override // k2.g
    public void cancel() {
    }

    @Override // b1.y
    public float a(float f10) {
        return f10;
    }
}
