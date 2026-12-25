package l5;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ h0 P;
    public final /* synthetic */ y0 Q;
    public final /* synthetic */ y0 R;
    public final /* synthetic */ int S;
    public final /* synthetic */ View T;

    public b0(h0 h0Var, y0 y0Var, y0 y0Var2, int i10, View view) {
        this.P = h0Var;
        this.Q = y0Var;
        this.R = y0Var2;
        this.S = i10;
        this.T = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        m0 i0Var;
        float animatedFraction = valueAnimator.getAnimatedFraction();
        h0 h0Var = this.P;
        g0 g0Var = h0Var.f6203a;
        g0Var.e(animatedFraction);
        y0 y0Var = this.Q;
        u0 u0Var = y0Var.f6240a;
        float c10 = g0Var.c();
        PathInterpolator pathInterpolator = d0.e;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            i0Var = new l0(y0Var);
        } else if (i10 >= 31) {
            i0Var = new k0(y0Var);
        } else if (i10 >= 30) {
            i0Var = new j0(y0Var);
        } else {
            i0Var = new i0(y0Var);
        }
        for (int i11 = 1; i11 <= 512; i11 <<= 1) {
            if ((this.S & i11) == 0) {
                i0Var.c(i11, u0Var.g(i11));
            } else {
                e5.b g5 = u0Var.g(i11);
                e5.b g10 = this.R.f6240a.g(i11);
                float f10 = 1.0f - c10;
                i0Var.c(i11, y0.a(g5, (int) (((g5.f3067a - g10.f3067a) * f10) + 0.5d), (int) (((g5.f3068b - g10.f3068b) * f10) + 0.5d), (int) (((g5.f3069c - g10.f3069c) * f10) + 0.5d), (int) (((g5.f3070d - g10.f3070d) * f10) + 0.5d)));
            }
        }
        d0.h(this.T, i0Var.b(), Collections.singletonList(h0Var));
    }
}
