package u0;

import android.animation.ValueAnimator;
import z.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public ValueAnimator f8656a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o f8657b;

    public n(o oVar) {
        this.f8657b = oVar;
    }

    @Override // z.p0
    public final void clear() {
        f2.c.q("ScreenFlashView", "ScreenFlash#clear");
        ValueAnimator valueAnimator = this.f8656a;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f8656a = null;
        }
        o oVar = this.f8657b;
        oVar.setAlpha(0.0f);
        oVar.setBrightness(0.0f);
    }
}
