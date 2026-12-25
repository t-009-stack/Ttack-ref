package m;

import android.view.View;
import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i1 implements View.OnClickListener {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ Object Q;

    public i1(n1 n1Var) {
        this.Q = n1Var;
        n1Var.f6402a.getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        l.j jVar;
        switch (this.P) {
            case 0:
                j1 j1Var = ((Toolbar) this.Q).A0;
                if (j1Var == null) {
                    jVar = null;
                } else {
                    jVar = j1Var.Q;
                }
                if (jVar != null) {
                    jVar.collapseActionView();
                    return;
                }
                return;
            default:
                n1 n1Var = (n1) this.Q;
                if (n1Var.f6411k != null) {
                    n1Var.getClass();
                    return;
                }
                return;
        }
    }

    public i1(Toolbar toolbar) {
        this.Q = toolbar;
    }
}
