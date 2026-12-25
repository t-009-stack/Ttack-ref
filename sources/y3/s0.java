package y3;

import android.os.Build;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s0 implements l2 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f9785a;

    public s0(ViewConfiguration viewConfiguration) {
        this.f9785a = viewConfiguration;
    }

    @Override // y3.l2
    public final float a() {
        return this.f9785a.getScaledMaximumFlingVelocity();
    }

    @Override // y3.l2
    public final long b() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // y3.l2
    public final long c() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // y3.l2
    public final float d() {
        return this.f9785a.getScaledTouchSlop();
    }

    @Override // y3.l2
    public final float e() {
        int scaledHandwritingSlop;
        if (Build.VERSION.SDK_INT >= 34) {
            scaledHandwritingSlop = this.f9785a.getScaledHandwritingSlop();
            return scaledHandwritingSlop;
        }
        return 2.0f;
    }

    @Override // y3.l2
    public final float f() {
        int scaledHandwritingGestureLineMargin;
        if (Build.VERSION.SDK_INT >= 34) {
            scaledHandwritingGestureLineMargin = this.f9785a.getScaledHandwritingGestureLineMargin();
            return scaledHandwritingGestureLineMargin;
        }
        return 16.0f;
    }
}
