package b6;

import android.window.OnBackInvokedCallback;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l implements OnBackInvokedCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f854a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f855b;

    public /* synthetic */ l(int i10, Object obj) {
        this.f854a = i10;
        this.f855b = obj;
    }

    public final void onBackInvoked() {
        int i10 = this.f854a;
        Object obj = this.f855b;
        switch (i10) {
            case 0:
                ((k) obj).a();
                return;
            default:
                r8.a aVar = (r8.a) obj;
                if (aVar != null) {
                    aVar.a();
                    return;
                }
                return;
        }
    }
}
