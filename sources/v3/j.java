package v3;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends c1 {
    public final /* synthetic */ int U;

    public j(int i10, int i11, int i12) {
        this.U = i12;
        switch (i12) {
            case BuildConfig.VERSION_CODE /* 1 */:
                q0((i11 & 4294967295L) | (i10 << 32));
                return;
            case Logger.VERBOSE /* 2 */:
                q0((i11 & 4294967295L) | (i10 << 32));
                return;
            default:
                q0((i11 & 4294967295L) | (i10 << 32));
                return;
        }
    }

    @Override // v3.c1
    public final int d0(a aVar) {
        switch (this.U) {
            case 0:
                return Integer.MIN_VALUE;
            case BuildConfig.VERSION_CODE /* 1 */:
                return Integer.MIN_VALUE;
            default:
                return Integer.MIN_VALUE;
        }
    }

    @Override // v3.c1
    public final void o0(long j7, float f10, r8.c cVar) {
        int i10 = this.U;
    }

    private final void s0(long j7, float f10, r8.c cVar) {
    }

    private final void u0(long j7, float f10, r8.c cVar) {
    }

    private final void v0(long j7, float f10, r8.c cVar) {
    }
}
