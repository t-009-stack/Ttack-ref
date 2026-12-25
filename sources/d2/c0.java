package d2;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c0 implements r8.e {
    public final /* synthetic */ int P;
    public final /* synthetic */ y2.r Q;
    public final /* synthetic */ s2.d R;
    public final /* synthetic */ int S;

    public /* synthetic */ c0(y2.r rVar, s2.d dVar, int i10, int i11) {
        this.P = 0;
        this.Q = rVar;
        this.R = dVar;
        this.S = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10 = this.P;
        k2.r rVar = (k2.r) obj;
        ((Integer) obj2).getClass();
        switch (i10) {
            case 0:
                f1.c(this.Q, this.R, rVar, k2.s.G(49), this.S);
                break;
            case BuildConfig.VERSION_CODE /* 1 */:
                x1.g.c(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
            case Logger.VERBOSE /* 2 */:
                x1.g.d(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
            case Logger.DEBUG /* 3 */:
                x1.i.d(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
            case Logger.INFO /* 4 */:
                x1.g.b(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
            default:
                x1.g.a(this.Q, this.R, rVar, k2.s.G(this.S | 1));
                break;
        }
        return c8.a0.f1343a;
    }

    public /* synthetic */ c0(y2.r rVar, s2.d dVar, int i10, int i11, byte b10) {
        this.P = i11;
        this.Q = rVar;
        this.R = dVar;
        this.S = i10;
    }
}
