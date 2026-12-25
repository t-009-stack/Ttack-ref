package s;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;
import f0.t1;
import f0.u2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 extends f0 {

    /* renamed from: b, reason: collision with root package name */
    public static final y0 f8279b;

    /* JADX WARN: Type inference failed for: r0v0, types: [s.y0, java.lang.Object] */
    static {
        new t6.e(15);
        f8279b = new Object();
    }

    @Override // s.f0
    public final void a(u2 u2Var, f0.q0 q0Var) {
        super.a(u2Var, q0Var);
        if (u2Var instanceof f0.c1) {
            f0.c1 c1Var = (f0.c1) u2Var;
            f0.o1 m10 = f0.o1.m();
            f0.g gVar = f0.c1.Q;
            if (c1Var.a(gVar)) {
                int intValue = ((Integer) c1Var.b(gVar)).intValue();
                if (((ImageCapturePixelHDRPlusQuirk) v.a.f8981a.j(ImageCapturePixelHDRPlusQuirk.class)) != null) {
                    if (intValue != 0) {
                        if (intValue == 1) {
                            CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                            m10.t(r.b.K(key), Boolean.FALSE);
                        }
                    } else {
                        CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                        m10.t(r.b.K(key2), Boolean.TRUE);
                    }
                }
            }
            q0Var.e(new r0(26, t1.g(m10)));
            return;
        }
        throw new IllegalArgumentException("config is not ImageCaptureConfig");
    }
}
