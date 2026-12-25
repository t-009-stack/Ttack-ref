package e4;

import c8.a0;
import com.github.luben.zstd.BuildConfig;
import s8.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends k implements r8.c {
    public static final b R;
    public static final b S;
    public static final b T;
    public final /* synthetic */ int Q;

    static {
        int i10 = 1;
        R = new b(i10, 0);
        S = new b(i10, 1);
        T = new b(i10, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                ((Number) obj).longValue();
                return a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                return Integer.valueOf(((i) obj).f3063b);
            default:
                return Integer.valueOf(((i) obj).f3064c.b());
        }
    }
}
