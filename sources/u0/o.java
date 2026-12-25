package u0;

import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import z.p0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends View {
    public Window P;
    public n Q;

    private float getBrightness() {
        Window window = this.P;
        if (window == null) {
            f2.c.u("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return Float.NaN;
        }
        return window.getAttributes().screenBrightness;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f10) {
        if (this.P == null) {
            f2.c.u("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f10)) {
            f2.c.u("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.P.getAttributes();
        attributes.screenBrightness = f10;
        this.P.setAttributes(attributes);
        f2.c.q("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(p0 p0Var) {
        f2.c.q("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public p0 getScreenFlash() {
        return this.Q;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(a aVar) {
        f2.a.e();
    }

    public void setScreenFlashWindow(Window window) {
        boolean z3;
        n nVar;
        f2.a.e();
        StringBuilder sb2 = new StringBuilder("updateScreenFlash: is new window null = ");
        boolean z10 = false;
        if (window == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb2.append(z3);
        sb2.append(",  is new window same as previous = ");
        if (window == this.P) {
            z10 = true;
        }
        sb2.append(z10);
        f2.c.q("ScreenFlashView", sb2.toString());
        if (this.P != window) {
            if (window == null) {
                nVar = null;
            } else {
                nVar = new n(this);
            }
            this.Q = nVar;
        }
        this.P = window;
        setScreenFlashUiInfo(getScreenFlash());
    }
}
