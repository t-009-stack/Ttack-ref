package x4;

import android.view.View;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v extends y2.q implements d3.u {
    @Override // d3.u
    public final void R(d3.r rVar) {
        boolean z3;
        View c10 = j.c(this);
        if (this.P.f9666c0 && j.c(this).hasFocusable()) {
            z3 = true;
        } else {
            z3 = false;
        }
        rVar.d(z3);
        View findFocus = c10.findFocus();
        if (findFocus != null) {
            rVar.c(d3.h.a(findFocus, c10));
        }
    }
}
