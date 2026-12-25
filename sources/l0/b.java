package l0;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import com.oxprobabillity.hardtack.i1;
import f0.o1;
import f0.q0;
import f0.r0;
import f0.t1;
import f0.w0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f5987a;

    public b(i1 i1Var) {
        this.f5987a = i1Var.g(Preview3AThreadCrashQuirk.class);
    }

    public static r0 a(r0 r0Var) {
        q0 q0Var = new q0();
        q0Var.P = r0Var.f3273c;
        Iterator it = Collections.unmodifiableList(r0Var.f3271a).iterator();
        while (it.hasNext()) {
            ((HashSet) q0Var.R).add((w0) it.next());
        }
        q0Var.e(r0Var.f3272b);
        o1 m10 = o1.m();
        m10.t(r.b.K(CaptureRequest.FLASH_MODE), 0);
        q0Var.e(new s.r0(26, t1.g(m10)));
        return q0Var.f();
    }

    public boolean b(ArrayList arrayList, boolean z3) {
        if (this.f5987a && z3) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                Integer num = (Integer) ((CaptureRequest) obj).get(CaptureRequest.FLASH_MODE);
                if (num != null && num.intValue() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean c(ArrayList arrayList, boolean z3) {
        if (this.f5987a && z3) {
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                int intValue = ((Integer) ((CaptureRequest) obj).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (intValue == 2 || intValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public b(int i10) {
        switch (i10) {
            case Logger.VERBOSE /* 2 */:
                this.f5987a = ((StillCaptureFlashStopRepeatingQuirk) v.a.f8981a.j(StillCaptureFlashStopRepeatingQuirk.class)) != null;
                return;
            case Logger.DEBUG /* 3 */:
                this.f5987a = v.a.f8981a.j(TorchIsClosedAfterImageCapturingQuirk.class) != null;
                return;
            default:
                this.f5987a = k0.a.f5534a.j(SurfaceOrderQuirk.class) != null;
                return;
        }
    }
}
