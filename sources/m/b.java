package m;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6312a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6313b;

    public /* synthetic */ b(int i10, Object obj) {
        this.f6312a = i10;
        this.f6313b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f6312a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f6313b;
                actionBarOverlayLayout.f333l0 = null;
                actionBarOverlayLayout.f323b0 = false;
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
            default:
                super.onAnimationCancel(animator);
                return;
            case Logger.VERBOSE /* 2 */:
                ((org.maplibre.android.maps.n) this.f6313b).f7404a.c();
                return;
            case Logger.DEBUG /* 3 */:
                ((org.maplibre.android.maps.i) this.f6313b).f7379f.f7404a.c();
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.f6312a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f6313b;
                actionBarOverlayLayout.f333l0 = null;
                actionBarOverlayLayout.f323b0 = false;
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                org.maplibre.android.location.b0 b0Var = (org.maplibre.android.location.b0) this.f6313b;
                if (!b0Var.U) {
                    b0Var.P.a(b0Var.R);
                    return;
                }
                return;
            case Logger.VERBOSE /* 2 */:
                ((org.maplibre.android.maps.n) this.f6313b).c();
                return;
            default:
                ((org.maplibre.android.maps.i) this.f6313b).f7379f.c();
                return;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f6312a) {
            case Logger.VERBOSE /* 2 */:
                org.maplibre.android.maps.n nVar = (org.maplibre.android.maps.n) this.f6313b;
                nVar.f7404a.c();
                nVar.e.c(1);
                return;
            case Logger.DEBUG /* 3 */:
                org.maplibre.android.maps.i iVar = (org.maplibre.android.maps.i) this.f6313b;
                iVar.f7379f.f7404a.c();
                iVar.f7379f.e.c(1);
                return;
            default:
                super.onAnimationStart(animator);
                return;
        }
    }
}
