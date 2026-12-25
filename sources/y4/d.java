package y4;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends s8.k implements r8.a {
    public static final d R;
    public static final d S;
    public static final d T;
    public static final d U;
    public final /* synthetic */ int Q;

    static {
        int i10 = 0;
        R = new d(i10, 0);
        S = new d(i10, 1);
        T = new d(i10, 2);
        U = new d(i10, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.Q) {
            case 0:
                return UUID.randomUUID();
            case BuildConfig.VERSION_CODE /* 1 */:
                return Boolean.FALSE;
            case Logger.VERBOSE /* 2 */:
                return "DEFAULT_TEST_TAG";
            default:
                return UUID.randomUUID();
        }
    }
}
