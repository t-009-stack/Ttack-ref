package z7;

import a8.e1;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends ScanCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s f10669a;

    public r(s sVar) {
        this.f10669a = sVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i10) {
        s sVar = this.f10669a;
        sVar.f10675c.b(new d(4, sVar, this));
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i10, ScanResult scanResult) {
        s8.j.f("r", scanResult);
        s sVar = this.f10669a;
        sVar.f10675c.b(new e1(sVar, this, scanResult, 23));
    }
}
