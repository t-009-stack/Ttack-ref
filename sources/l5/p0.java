package l5;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class p0 extends o0 {
    public p0(y0 y0Var, WindowInsets windowInsets) {
        super(y0Var, windowInsets);
    }

    @Override // l5.u0
    public y0 a() {
        return y0.c(null, this.f6215c.consumeDisplayCutout());
    }

    @Override // l5.n0, l5.u0
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (Objects.equals(this.f6215c, p0Var.f6215c) && Objects.equals(this.f6218g, p0Var.f6218g) && n0.B(this.f6219h, p0Var.f6219h)) {
            return true;
        }
        return false;
    }

    @Override // l5.u0
    public d f() {
        DisplayCutout displayCutout = this.f6215c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new d(displayCutout);
    }

    @Override // l5.u0
    public int hashCode() {
        return this.f6215c.hashCode();
    }

    public p0(y0 y0Var, p0 p0Var) {
        super(y0Var, p0Var);
    }
}
