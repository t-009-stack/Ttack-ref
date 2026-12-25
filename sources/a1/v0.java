package a1;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v0 extends s8.k implements r8.c {
    public final /* synthetic */ int Q;
    public final /* synthetic */ e1 R;
    public final /* synthetic */ f1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v0(e1 e1Var, f1 f1Var, int i10) {
        super(1);
        this.Q = i10;
        this.R = e1Var;
        this.S = f1Var;
    }

    @Override // r8.c
    public final Object g(Object obj) {
        b1.b0 b0Var;
        b1.b0 b0Var2;
        switch (this.Q) {
            case 0:
                b1.m1 m1Var = (b1.m1) obj;
                s0 s0Var = s0.P;
                s0 s0Var2 = s0.Q;
                if (m1Var.a(s0Var, s0Var2)) {
                    g1 g1Var = this.R.f40a.f74a;
                    if (g1Var == null || (b0Var2 = g1Var.f45b) == null) {
                        return z0.f103b;
                    }
                    return b0Var2;
                }
                if (m1Var.a(s0Var2, s0.R)) {
                    g1 g1Var2 = this.S.f43a.f74a;
                    if (g1Var2 == null || (b0Var = g1Var2.f45b) == null) {
                        return z0.f103b;
                    }
                    return b0Var;
                }
                return z0.f103b;
            case BuildConfig.VERSION_CODE /* 1 */:
                int ordinal = ((s0) obj).ordinal();
                float f10 = 1.0f;
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        if (ordinal == 2) {
                            g1 g1Var3 = this.S.f43a.f74a;
                            if (g1Var3 != null) {
                                f10 = g1Var3.f44a;
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    g1 g1Var4 = this.R.f40a.f74a;
                    if (g1Var4 != null) {
                        f10 = g1Var4.f44a;
                    }
                }
                return Float.valueOf(f10);
            case Logger.VERBOSE /* 2 */:
                b1.m1 m1Var2 = (b1.m1) obj;
                s0 s0Var3 = s0.P;
                s0 s0Var4 = s0.Q;
                if (m1Var2.a(s0Var3, s0Var4)) {
                    l1 l1Var = this.R.f40a.f77d;
                    if (l1Var != null) {
                        return l1Var.f57c;
                    }
                    return z0.f103b;
                }
                if (m1Var2.a(s0Var4, s0.R)) {
                    l1 l1Var2 = this.S.f43a.f77d;
                    if (l1Var2 != null) {
                        return l1Var2.f57c;
                    }
                    return z0.f103b;
                }
                return z0.f103b;
            default:
                int ordinal2 = ((s0) obj).ordinal();
                float f11 = 1.0f;
                if (ordinal2 != 0) {
                    if (ordinal2 != 1) {
                        if (ordinal2 == 2) {
                            l1 l1Var3 = this.S.f43a.f77d;
                            if (l1Var3 != null) {
                                f11 = l1Var3.f55a;
                            }
                        } else {
                            throw new RuntimeException();
                        }
                    }
                } else {
                    l1 l1Var4 = this.R.f40a.f77d;
                    if (l1Var4 != null) {
                        f11 = l1Var4.f55a;
                    }
                }
                return Float.valueOf(f11);
        }
    }
}
