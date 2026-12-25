package m;

import android.database.DataSetObserver;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h0 extends DataSetObserver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6360a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6361b;

    public /* synthetic */ h0(int i10, Object obj) {
        this.f6360a = i10;
        this.f6361b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f6360a) {
            case 0:
                m0 m0Var = (m0) this.f6361b;
                if (m0Var.f6395k0.isShowing()) {
                    m0Var.b();
                    return;
                }
                return;
            default:
                d1 d1Var = (d1) this.f6361b;
                d1Var.P = true;
                d1Var.notifyDataSetChanged();
                return;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        switch (this.f6360a) {
            case 0:
                ((m0) this.f6361b).dismiss();
                return;
            default:
                d1 d1Var = (d1) this.f6361b;
                d1Var.P = false;
                d1Var.notifyDataSetInvalidated();
                return;
        }
    }
}
