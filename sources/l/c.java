package l;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import m.m0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ int P;
    public final /* synthetic */ k Q;

    public /* synthetic */ c(k kVar, int i10) {
        this.P = i10;
        this.Q = kVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.P) {
            case 0:
                f fVar = (f) this.Q;
                ArrayList arrayList = fVar.W;
                if (fVar.j() && arrayList.size() > 0) {
                    int i10 = 0;
                    if (!((e) arrayList.get(0)).f5902a.f6394j0) {
                        View view = fVar.f5908d0;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i10 < size) {
                                Object obj = arrayList.get(i10);
                                i10++;
                                ((e) obj).f5902a.b();
                            }
                            return;
                        }
                        fVar.dismiss();
                        return;
                    }
                    return;
                }
                return;
            default:
                r rVar = (r) this.Q;
                m0 m0Var = rVar.W;
                if (rVar.j() && !m0Var.f6394j0) {
                    View view2 = rVar.f5977b0;
                    if (view2 != null && view2.isShown()) {
                        m0Var.b();
                        return;
                    } else {
                        rVar.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
