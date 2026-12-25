package s;

import android.hardware.camera2.CameraCaptureSession;
import android.util.ArrayMap;
import f0.q1;
import f0.q2;
import f0.t1;
import f0.u2;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f8112a = new Object();

    public void a(u2 u2Var, f0.q0 q0Var) {
        f0.r0 r0Var = (f0.r0) u2Var.i(u2.f3289u, null);
        t1 t1Var = t1.R;
        f0.g gVar = f0.r0.f3268h;
        HashSet hashSet = new HashSet();
        f0.o1 m10 = f0.o1.m();
        ArrayList arrayList = new ArrayList();
        q1 a10 = q1.a();
        ArrayList arrayList2 = new ArrayList(hashSet);
        t1 g5 = t1.g(m10);
        ArrayList arrayList3 = new ArrayList(arrayList);
        q2 q2Var = q2.f3266b;
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = a10.f3267a;
        for (String str : arrayMap2.keySet()) {
            arrayMap.put(str, arrayMap2.get(str));
        }
        int i10 = -1;
        new f0.r0(arrayList2, g5, -1, arrayList3, false, new q2(arrayMap), null);
        if (r0Var != null) {
            i10 = r0Var.f3273c;
            q0Var.c(r0Var.f3274d);
            t1Var = r0Var.f3272b;
        }
        q0Var.S = f0.o1.p(t1Var);
        q0Var.P = ((Integer) u2Var.i(r.b.R, Integer.valueOf(i10))).intValue();
        q0Var.d(new o0((CameraCaptureSession.CaptureCallback) u2Var.i(r.b.V, new CameraCaptureSession.CaptureCallback())));
        q0Var.e(r.a.c(u2Var).b());
    }
}
