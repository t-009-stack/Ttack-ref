package n4;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends s8.k implements r8.c {
    public static final b R;
    public static final b S;
    public static final b T;
    public static final b U;
    public static final b V;
    public static final b W;
    public final /* synthetic */ int Q;

    static {
        int i10 = 1;
        R = new b(i10, 0);
        S = new b(i10, 1);
        T = new b(i10, 2);
        U = new b(i10, 3);
        V = new b(i10, 4);
        W = new b(i10, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.c
    public final /* synthetic */ Object g(Object obj) {
        switch (this.Q) {
            case 0:
                float[] fArr = ((f3.d0) obj).f3520a;
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                float[] fArr2 = ((f3.d0) obj).f3520a;
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                int i10 = ((i) obj).f6845a;
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                return c8.a0.f1343a;
            default:
                int i11 = ((i) obj).f6845a;
                return c8.a0.f1343a;
        }
    }
}
