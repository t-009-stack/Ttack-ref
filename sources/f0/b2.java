package f0;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.util.Rational;
import android.util.Size;
import androidx.camera.camera2.internal.compat.quirk.PreviewPixelHDRnetQuirk;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b2 extends a2 {
    /* JADX WARN: Type inference failed for: r0v4, types: [f0.a2, f0.b2] */
    public static b2 d(u2 u2Var, Size size) {
        if (((s.i0) u2Var.i(u2.f3290v, null)) != null) {
            ?? a2Var = new a2();
            g2 g2Var = (g2) u2Var.i(u2.f3288t, null);
            t1 t1Var = t1.R;
            int i10 = g2.a().f3194g.f3273c;
            if (g2Var != null) {
                i10 = g2Var.f3194g.f3273c;
                for (CameraDevice.StateCallback stateCallback : g2Var.f3191c) {
                    ArrayList arrayList = a2Var.f3127c;
                    if (!arrayList.contains(stateCallback)) {
                        arrayList.add(stateCallback);
                    }
                }
                for (CameraCaptureSession.StateCallback stateCallback2 : g2Var.f3192d) {
                    ArrayList arrayList2 = a2Var.f3128d;
                    if (!arrayList2.contains(stateCallback2)) {
                        arrayList2.add(stateCallback2);
                    }
                }
                a2Var.f3126b.c(g2Var.f3194g.f3274d);
                t1Var = g2Var.f3194g.f3272b;
            }
            q0 q0Var = a2Var.f3126b;
            q0Var.getClass();
            q0Var.S = o1.p(t1Var);
            if (u2Var instanceof u1) {
                Rational rational = w.c.f9118a;
                if (((PreviewPixelHDRnetQuirk) v.a.f8981a.j(PreviewPixelHDRnetQuirk.class)) != null && !w.c.f9118a.equals(new Rational(size.getWidth(), size.getHeight()))) {
                    o1 m10 = o1.m();
                    m10.t(r.b.K(CaptureRequest.TONEMAP_MODE), 2);
                    a2Var.f3126b.e(new s.r0(26, t1.g(m10)));
                }
            }
            a2Var.f3126b.P = ((Integer) u2Var.i(r.b.R, Integer.valueOf(i10))).intValue();
            CameraDevice.StateCallback stateCallback3 = (CameraDevice.StateCallback) u2Var.i(r.b.T, new CameraDevice.StateCallback());
            ArrayList arrayList3 = a2Var.f3127c;
            if (!arrayList3.contains(stateCallback3)) {
                arrayList3.add(stateCallback3);
            }
            CameraCaptureSession.StateCallback stateCallback4 = (CameraCaptureSession.StateCallback) u2Var.i(r.b.U, new CameraCaptureSession.StateCallback());
            ArrayList arrayList4 = a2Var.f3128d;
            if (!arrayList4.contains(stateCallback4)) {
                arrayList4.add(stateCallback4);
            }
            s.o0 o0Var = new s.o0((CameraCaptureSession.CaptureCallback) u2Var.i(r.b.V, new CameraCaptureSession.CaptureCallback()));
            a2Var.f3126b.d(o0Var);
            ArrayList arrayList5 = a2Var.e;
            if (!arrayList5.contains(o0Var)) {
                arrayList5.add(o0Var);
            }
            g gVar = u2.F;
            Integer num = (Integer) u2Var.i(gVar, 0);
            int intValue = num.intValue();
            if (intValue != 0) {
                q0 q0Var2 = a2Var.f3126b;
                q0Var2.getClass();
                if (intValue != 0) {
                    ((o1) q0Var2.S).t(gVar, num);
                }
            }
            int w10 = u2Var.w();
            if (w10 != 0) {
                q0 q0Var3 = a2Var.f3126b;
                q0Var3.getClass();
                if (w10 != 0) {
                    ((o1) q0Var3.S).t(u2.E, Integer.valueOf(w10));
                }
            }
            o1 m11 = o1.m();
            g gVar2 = r.b.W;
            m11.t(gVar2, (String) u2Var.i(gVar2, null));
            g gVar3 = r.b.S;
            Long l10 = (Long) u2Var.i(gVar3, -1L);
            l10.getClass();
            m11.t(gVar3, l10);
            a2Var.f3126b.e(m11);
            a2Var.f3126b.e(r.a.c(u2Var).b());
            return a2Var;
        }
        throw new IllegalStateException("Implementation is missing option unpacker for " + ((String) u2Var.i(j0.l.K, u2Var.toString())));
    }

    public final void a(t0 t0Var) {
        this.f3126b.e(t0Var);
    }

    public final void b(w0 w0Var, z.w wVar, int i10) {
        cc.a a10 = i.a(w0Var);
        if (wVar != null) {
            a10.e = wVar;
            a10.f1402c = Integer.valueOf(i10);
            this.f3125a.add(a10.j());
            ((HashSet) this.f3126b.R).add(w0Var);
            return;
        }
        throw new NullPointerException("Null dynamicRange");
    }

    public final g2 c() {
        return new g2(new ArrayList(this.f3125a), new ArrayList(this.f3127c), new ArrayList(this.f3128d), new ArrayList(this.e), this.f3126b.f(), this.f3129f, this.f3130g, this.f3131h, this.f3132i);
    }
}
