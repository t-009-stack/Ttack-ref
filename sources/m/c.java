package m;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ ActionBarOverlayLayout Q;

    public /* synthetic */ c(ActionBarOverlayLayout actionBarOverlayLayout, int i10) {
        this.P = i10;
        this.Q = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.Q;
                actionBarOverlayLayout.g();
                actionBarOverlayLayout.f333l0 = actionBarOverlayLayout.R.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f334m0);
                return;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.Q;
                actionBarOverlayLayout2.g();
                actionBarOverlayLayout2.f333l0 = actionBarOverlayLayout2.R.animate().translationY(-actionBarOverlayLayout2.R.getHeight()).setListener(actionBarOverlayLayout2.f334m0);
                return;
        }
    }
}
