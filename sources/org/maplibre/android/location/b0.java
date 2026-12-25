package org.maplibre.android.location;

import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b0 extends ValueAnimator implements ValueAnimator.AnimatorUpdateListener {
    public final a0 P;
    public final Object Q;
    public Object R;
    public final double S;
    public long T;
    public boolean U;

    public b0(Object[] objArr, a0 a0Var, int i10) {
        this.S = 1.0E9d / i10;
        setObjectValues(objArr);
        setEvaluator(a());
        this.P = a0Var;
        this.Q = objArr[objArr.length - 1];
        addUpdateListener(this);
        addListener(new m.b(1, this));
    }

    public abstract TypeEvaluator a();

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.R = valueAnimator.getAnimatedValue();
        long nanoTime = System.nanoTime();
        if (nanoTime - this.T < this.S) {
            return;
        }
        if (!this.U) {
            this.P.a(this.R);
        }
        this.T = nanoTime;
    }
}
