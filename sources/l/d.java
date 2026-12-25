package l;

import android.animation.ValueAnimator;
import android.view.View;
import l5.d0;
import l5.h0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements Runnable {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    public d(h3.c cVar, e eVar, j jVar, i iVar) {
        this.T = cVar;
        this.Q = eVar;
        this.R = jVar;
        this.S = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                f fVar = (f) ((h3.c) this.T).Q;
                j jVar = (j) this.R;
                e eVar = (e) this.Q;
                if (eVar != null) {
                    fVar.f5919o0 = true;
                    eVar.f5903b.c(false);
                    fVar.f5919o0 = false;
                }
                if (jVar.isEnabled() && jVar.hasSubMenu()) {
                    ((i) this.S).p(jVar, null, 4);
                    return;
                }
                return;
            default:
                d0.i((View) this.Q, (h0) this.R, (l0.a) this.S);
                ((ValueAnimator) this.T).start();
                return;
        }
    }

    public d(View view, h0 h0Var, l0.a aVar, ValueAnimator valueAnimator) {
        this.Q = view;
        this.R = h0Var;
        this.S = aVar;
        this.T = valueAnimator;
    }
}
