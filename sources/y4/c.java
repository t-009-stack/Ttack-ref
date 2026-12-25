package y4;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends s8.k implements r8.c {
    public static final c R;
    public static final c S;
    public static final c T;
    public static final c U;
    public static final c V;
    public static final c W;
    public final /* synthetic */ int Q;

    static {
        int i10 = 1;
        R = new c(i10, 0);
        S = new c(i10, 1);
        T = new c(i10, 2);
        U = new c(i10, 3);
        V = new c(i10, 4);
        W = new c(i10, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        int i10 = this.Q;
        c8.a0 a0Var = c8.a0.f1343a;
        switch (i10) {
            case 0:
                y8.d[] dVarArr = f4.x.f3704a;
                ((f4.a0) obj).a(f4.v.f3699x, a0Var);
                return a0Var;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((Number) obj).longValue();
                return a0Var;
            case Logger.VERBOSE /* 2 */:
                return a0Var;
            case Logger.DEBUG /* 3 */:
                y8.d[] dVarArr2 = f4.x.f3704a;
                ((f4.a0) obj).a(f4.v.f3698w, a0Var);
                return a0Var;
            case Logger.INFO /* 4 */:
                return a0Var;
            default:
                w wVar = (w) obj;
                if (wVar.isAttachedToWindow()) {
                    wVar.o();
                }
                return a0Var;
        }
    }
}
