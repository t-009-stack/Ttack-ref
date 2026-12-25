package x4;

import android.view.WindowInsets;
import c8.a0;
import com.github.luben.zstd.BuildConfig;
import java.util.HashMap;
import l5.y0;
import x3.f0;
import x3.m1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ w R;
    public final /* synthetic */ f0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(w wVar, f0 f0Var, int i10) {
        super(1);
        this.Q = i10;
        this.R = wVar;
        this.S = f0Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        y3.t tVar;
        WindowInsets b10;
        switch (this.Q) {
            case 0:
                m1 m1Var = (m1) obj;
                if (m1Var instanceof y3.t) {
                    tVar = (y3.t) m1Var;
                } else {
                    tVar = null;
                }
                w wVar = this.R;
                if (tVar != null) {
                    HashMap<h, f0> holderToLayoutNode = tVar.getAndroidViewsHandler$ui().getHolderToLayoutNode();
                    f0 f0Var = this.S;
                    holderToLayoutNode.put(wVar, f0Var);
                    tVar.getAndroidViewsHandler$ui().addView(wVar);
                    tVar.getAndroidViewsHandler$ui().getLayoutNodeToHolder().put(f0Var, wVar);
                    wVar.setImportantForAccessibility(1);
                    l5.w.b(wVar, new y3.m(tVar, f0Var, tVar));
                }
                if (wVar.getView().getParent() != wVar) {
                    wVar.addView(wVar.getView());
                }
                return a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                j.d(this.R, this.S);
                return a0.f1343a;
            default:
                f0 f0Var2 = this.S;
                w wVar2 = this.R;
                j.d(wVar2, f0Var2);
                ((y3.t) wVar2.R).f9835y0 = true;
                int[] iArr = wVar2.f9458f0;
                int i10 = iArr[0];
                int i11 = iArr[1];
                wVar2.getView().getLocationOnScreen(iArr);
                long j7 = wVar2.f9459g0;
                long M = ((v3.u) obj).M();
                wVar2.f9459g0 = M;
                y0 y0Var = wVar2.f9460h0;
                if (y0Var != null && ((i10 != iArr[0] || i11 != iArr[1] || !u4.l.a(j7, M)) && (b10 = wVar2.m(y0Var).b()) != null)) {
                    wVar2.getView().dispatchApplyWindowInsets(b10);
                }
                return a0.f1343a;
        }
    }
}
