package a1;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g0 extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ v3.c1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g0(v3.c1 c1Var, int i10) {
        super(1);
        this.Q = i10;
        this.R = c1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                ((v3.b1) obj).g(this.R, 0, 0, 0.0f);
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((v3.b1) obj).g(this.R, 0, 0, 0.0f);
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                ((v3.b1) obj).g(this.R, 0, 0, 0.0f);
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                v3.b1.l((v3.b1) obj, this.R, 0, 0);
                return c8.a0.f1343a;
            case Logger.INFO /* 4 */:
                v3.b1.m((v3.b1) obj, this.R, 0, 0);
                return c8.a0.f1343a;
            case 5:
                ((v3.b1) obj).g(this.R, 0, 0, 0.0f);
                return c8.a0.f1343a;
            default:
                v3.b1.l((v3.b1) obj, this.R, 0, 0);
                return c8.a0.f1343a;
        }
    }
}
