package x4;

import c8.a0;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;
import x3.f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l extends s8.k implements r8.e {
    public static final l R;
    public static final l S;
    public static final l T;
    public static final l U;
    public static final l V;
    public static final l W;
    public static final l X;
    public final /* synthetic */ int Q;

    static {
        int i10 = 2;
        R = new l(i10, 0);
        S = new l(i10, 1);
        T = new l(i10, 2);
        U = new l(i10, 3);
        V = new l(i10, 4);
        W = new l(i10, 5);
        X = new l(i10, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(int i10, int i11) {
        super(i10);
        this.Q = i11;
    }

    @Override // r8.e
    public final Object e(Object obj, Object obj2) {
        int i10;
        switch (this.Q) {
            case 0:
                j.e((f0) obj).setUpdateBlock((r8.c) obj2);
                return a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                j.e((f0) obj).setReleaseBlock((r8.c) obj2);
                return a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                j.e((f0) obj).setModifier((y2.r) obj2);
                return a0.f1343a;
            case Logger.DEBUG /* 3 */:
                j.e((f0) obj).setDensity((u4.c) obj2);
                return a0.f1343a;
            case Logger.INFO /* 4 */:
                j.e((f0) obj).setLifecycleOwner((androidx.lifecycle.t) obj2);
                return a0.f1343a;
            case 5:
                j.e((f0) obj).setSavedStateRegistryOwner((e6.e) obj2);
                return a0.f1343a;
            default:
                w e = j.e((f0) obj);
                int ordinal = ((u4.m) obj2).ordinal();
                if (ordinal != 0) {
                    i10 = 1;
                    if (ordinal != 1) {
                        throw new RuntimeException();
                    }
                } else {
                    i10 = 0;
                }
                e.setLayoutDirection(i10);
                return a0.f1343a;
        }
    }
}
