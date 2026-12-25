package l5;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6236a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f6237b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6238c;

    public /* synthetic */ y(Object obj, View view, int i10) {
        this.f6236a = i10;
        this.f6238c = obj;
        this.f6237b = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f6236a) {
            case 0:
                return;
            default:
                super.onAnimationCancel(animator);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6236a) {
            case 0:
                mb.a aVar = (mb.a) ((h3.c) this.f6238c).Q;
                aVar.setLayerType(0, null);
                aVar.setVisibility(4);
                aVar.b();
                return;
            default:
                h0 h0Var = (h0) this.f6238c;
                h0Var.f6203a.e(1.0f);
                d0.f(this.f6237b, h0Var);
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f6236a) {
            case 0:
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }

    private final void a(Animator animator) {
    }

    private final void b(Animator animator) {
    }
}
