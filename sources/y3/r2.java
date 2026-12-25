package y3;

import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r2 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ View P;
    public final /* synthetic */ k2.x1 Q;

    public r2(View view, k2.x1 x1Var) {
        this.P = view;
        this.Q = x1Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.P.removeOnAttachStateChangeListener(this);
        this.Q.x();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
