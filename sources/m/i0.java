package m;

import android.widget.AbsListView;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 implements AbsListView.OnScrollListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m0 f6373a;

    public i0(m0 m0Var) {
        this.f6373a = m0Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i10) {
        m0 m0Var = this.f6373a;
        g0 g0Var = m0Var.f6387c0;
        r rVar = m0Var.f6395k0;
        if (i10 == 1 && rVar.getInputMethodMode() != 2 && rVar.getContentView() != null) {
            m0Var.f6391g0.removeCallbacks(g0Var);
            g0Var.run();
        }
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i10, int i11, int i12) {
    }
}
