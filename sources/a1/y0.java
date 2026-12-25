package a1;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ r8.c R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y0(r8.c cVar, int i10) {
        super(1);
        this.Q = i10;
        this.R = cVar;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                return new u4.l((((Number) this.R.g(Integer.valueOf((int) (r0 & 4294967295L)))).intValue() & 4294967295L) | (((int) (((u4.l) obj).f8678a >> 32)) << 32));
            case BuildConfig.VERSION_CODE /* 1 */:
                return new u4.l((((Number) this.R.g(Integer.valueOf((int) (r0 & 4294967295L)))).intValue() & 4294967295L) | (((int) (((u4.l) obj).f8678a >> 32)) << 32));
            case Logger.VERBOSE /* 2 */:
                return new u4.j((((Number) this.R.g(Integer.valueOf((int) (((u4.l) obj).f8678a >> 32)))).intValue() << 32) | (0 & 4294967295L));
            case Logger.DEBUG /* 3 */:
                return new u4.j((((Number) this.R.g(Integer.valueOf((int) (((u4.l) obj).f8678a & 4294967295L)))).intValue() & 4294967295L) | (0 << 32));
            case Logger.INFO /* 4 */:
                return new u4.j((((Number) this.R.g(Integer.valueOf((int) (((u4.l) obj).f8678a >> 32)))).intValue() << 32) | (0 & 4294967295L));
            default:
                return new u4.j((((Number) this.R.g(Integer.valueOf((int) (((u4.l) obj).f8678a & 4294967295L)))).intValue() & 4294967295L) | (0 << 32));
        }
    }
}
