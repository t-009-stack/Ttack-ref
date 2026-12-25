package z7;

import android.bluetooth.le.AdvertiseCallback;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends AdvertiseCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f10667a;

    public p(s sVar) {
        this.f10667a = sVar;
    }

    @Override // android.bluetooth.le.AdvertiseCallback
    public final void onStartFailure(int i10) {
        s sVar = this.f10667a;
        sVar.f10675c.b(new d(3, sVar, this));
    }
}
