package org.maplibre.android.maps;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.camera.CameraPosition;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l0 implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ l0.a Q;

    public /* synthetic */ l0(l0.a aVar, int i10) {
        this.P = i10;
        this.Q = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z3;
        switch (this.P) {
            case 0:
                this.Q.E();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                l0.a aVar = this.Q;
                if (aVar != null) {
                    aVar.E();
                    return;
                }
                return;
            default:
                l0.a aVar2 = this.Q;
                org.maplibre.android.location.l lVar = (org.maplibre.android.location.l) aVar2.R;
                lVar.f7187j = false;
                org.maplibre.android.location.r rVar = (org.maplibre.android.location.r) aVar2.Q;
                if (rVar != null) {
                    int i10 = lVar.f7179a;
                    org.maplibre.android.location.u uVar = rVar.f7201a;
                    org.maplibre.android.location.d dVar = uVar.f7212j;
                    CameraPosition b10 = uVar.f7204a.b();
                    if (i10 == 36) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    dVar.h(b10, z3);
                    return;
                }
                return;
        }
    }
}
