package m;

import java.util.WeakHashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ m0 Q;

    public /* synthetic */ g0(m0 m0Var, int i10) {
        this.P = i10;
        this.Q = m0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.P;
        m0 m0Var = this.Q;
        switch (i10) {
            case 0:
                l0 l0Var = m0Var.R;
                if (l0Var != null) {
                    l0Var.setListSelectionHidden(true);
                    l0Var.requestLayout();
                    return;
                }
                return;
            default:
                l0 l0Var2 = m0Var.R;
                if (l0Var2 != null) {
                    WeakHashMap weakHashMap = l5.w.f6235a;
                    if (l0Var2.isAttachedToWindow() && m0Var.R.getCount() > m0Var.R.getChildCount() && m0Var.R.getChildCount() <= Integer.MAX_VALUE) {
                        m0Var.f6395k0.setInputMethodMode(2);
                        m0Var.b();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
