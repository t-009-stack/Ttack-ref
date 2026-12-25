package z2;

import android.graphics.Rect;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import d3.c0;
import f4.t;
import x3.f0;
import y0.h0;
import y0.x;
import z.j0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends i implements d3.j {
    public final j0 P;
    public final t Q;
    public final y3.t R;
    public final g4.b S;
    public final String T;
    public final Rect U = new Rect();
    public final AutofillId V;
    public final x W;
    public boolean X;

    public c(j0 j0Var, t tVar, y3.t tVar2, g4.b bVar, String str) {
        this.P = j0Var;
        this.Q = tVar;
        this.R = tVar2;
        this.S = bVar;
        this.T = str;
        tVar2.setImportantForAutofill(1);
        AutofillId autofillId = tVar2.getAutofillId();
        if (autofillId != null) {
            this.V = autofillId;
            this.W = new x();
            return;
        }
        throw e2.a.c("Required value was null.");
    }

    @Override // d3.j
    public final void a(c0 c0Var, c0 c0Var2) {
        f0 v10;
        f4.n w10;
        f0 v11;
        f4.n w11;
        if (c0Var != null && (v11 = x3.l.v(c0Var)) != null && (w11 = v11.w()) != null) {
            h0 h0Var = w11.P;
            if (h0Var.b(f4.m.f3642g) || h0Var.b(f4.m.f3643h)) {
                ((AutofillManager) this.P.Q).notifyViewExited(this.R, v11.Q);
            }
        }
        if (c0Var2 != null && (v10 = x3.l.v(c0Var2)) != null && (w10 = v10.w()) != null) {
            h0 h0Var2 = w10.P;
            if (!h0Var2.b(f4.m.f3642g) && !h0Var2.b(f4.m.f3643h)) {
                return;
            }
            int i10 = v10.Q;
            this.S.f3878a.m(i10, new a(this, i10));
        }
    }
}
