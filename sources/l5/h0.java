package l5;

import android.os.Build;
import android.view.animation.Interpolator;
import com.oxprobabillity.hardtack.uc;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public g0 f6203a;

    public h0(int i10, Interpolator interpolator, long j7) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f6203a = new f0(uc.j(i10, interpolator, j7));
        } else {
            this.f6203a = new g0(i10, interpolator, j7);
        }
    }
}
