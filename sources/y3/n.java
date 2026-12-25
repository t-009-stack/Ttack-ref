package y3;

import android.content.Context;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n extends s8.k implements r8.c {
    public static final n R;
    public static final n S;
    public static final n T;
    public static final n U;
    public final /* synthetic */ int Q;

    static {
        int i10 = 1;
        R = new n(i10, 0);
        S = new n(i10, 1);
        T = new n(i10, 2);
        U = new n(i10, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        switch (this.Q) {
            case 0:
                return Boolean.TRUE;
            case BuildConfig.VERSION_CODE /* 1 */:
                f4.n k10 = ((f4.r) obj).k();
                return Boolean.valueOf(k10.P.c(f4.v.A));
            case Logger.VERBOSE /* 2 */:
                k2.o1 o1Var = (k2.o1) obj;
                k2.c0 c0Var = k0.f9745a;
                o1Var.getClass();
                k2.s.y(o1Var, c0Var);
                return ((Context) k2.s.y(o1Var, k0.f9746b)).getResources();
            default:
                return Boolean.valueOf(f0.e(obj));
        }
    }
}
