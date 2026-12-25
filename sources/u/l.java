package u;

import android.hardware.camera2.params.OutputConfiguration;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends k {
    @Override // u.k
    public final Object a() {
        Object obj = this.f8628a;
        f2.c.e(obj instanceof OutputConfiguration);
        return obj;
    }

    @Override // u.k
    public final void c(long j7) {
        ((OutputConfiguration) a()).setDynamicRangeProfile(j7);
    }

    @Override // u.k
    public final void d(int i10) {
        ((OutputConfiguration) a()).setMirrorMode(i10);
    }

    @Override // u.k
    public final void e(long j7) {
        if (j7 == -1) {
            return;
        }
        ((OutputConfiguration) a()).setStreamUseCase(j7);
    }
}
