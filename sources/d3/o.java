package d3;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(int i10, int i11) {
        super(1);
        this.Q = i11;
        this.R = i10;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                return Boolean.valueOf(((c0) obj).V0(this.R));
            case BuildConfig.VERSION_CODE /* 1 */:
                return Boolean.valueOf(((c0) obj).V0(this.R));
            case Logger.VERBOSE /* 2 */:
                return Boolean.valueOf(((c0) obj).O0(this.R));
            case Logger.DEBUG /* 3 */:
                return Boolean.valueOf(((c0) obj).V0(this.R));
            default:
                return Boolean.valueOf(((c0) obj).V0(this.R));
        }
    }
}
