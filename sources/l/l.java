package l;

import android.widget.PopupWindow;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements PopupWindow.OnDismissListener {
    public final /* synthetic */ m P;

    public l(m mVar) {
        this.P = mVar;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.P.c();
    }
}
