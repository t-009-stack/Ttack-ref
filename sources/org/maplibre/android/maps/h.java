package org.maplibre.android.maps;

import android.animation.ValueAnimator;
import android.graphics.PointF;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int P;
    public final /* synthetic */ PointF Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ h(Object obj, PointF pointF, int i10) {
        this.P = i10;
        this.R = obj;
        this.Q = pointF;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.P) {
            case 0:
                m0 m0Var = ((i) this.R).f7379f.f7404a;
                double d10 = m0Var.d() + ((Float) valueAnimator.getAnimatedValue()).floatValue();
                PointF pointF = this.Q;
                ((NativeMapView) m0Var.f7398a).K(d10, pointF.x, pointF.y, 0L);
                return;
            default:
                ((n) this.R).f7404a.l(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.Q);
                return;
        }
    }
}
