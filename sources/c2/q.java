package c2;

import c8.a0;
import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;
import v3.b1;
import v3.c1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q implements r8.c {
    public final /* synthetic */ int P;
    public final /* synthetic */ c1 Q;

    public /* synthetic */ q(c1 c1Var, int i10) {
        this.P = i10;
        this.Q = c1Var;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // r8.c
    public final Object g(Object obj) {
        b1 b1Var = (b1) obj;
        switch (this.P) {
            case 0:
                b1Var.g(this.Q, 0, 0, 0.0f);
                return a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                b1Var.g(this.Q, 0, 0, 0.0f);
                return a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                b1Var.g(this.Q, 0, 0, 0.0f);
                return a0.f1343a;
            case Logger.DEBUG /* 3 */:
                b1Var.g(this.Q, 0, 0, 0.0f);
                return a0.f1343a;
            case Logger.INFO /* 4 */:
                b1Var.g(this.Q, 0, 0, 0.0f);
                return a0.f1343a;
            case 5:
                b1.l(b1Var, this.Q, 0, 0);
                return a0.f1343a;
            case 6:
                b1.l(b1Var, this.Q, 0, 0);
                return a0.f1343a;
            case 7:
                u4.m e = b1Var.e();
                u4.m mVar = u4.m.P;
                c1 c1Var = this.Q;
                if (e != mVar && b1Var.f() != 0) {
                    long f10 = ((b1Var.f() - c1Var.P) - r1) << 32;
                    b1.a(b1Var, c1Var);
                    c1Var.o0(u4.j.c((((int) 0) & 4294967295L) | f10, c1Var.T), 0.0f, null);
                } else {
                    b1.a(b1Var, c1Var);
                    c1Var.o0(u4.j.c(0L, c1Var.T), 0.0f, null);
                }
                return a0.f1343a;
            case 8:
                b1.l(b1Var, this.Q, 0, 0);
                return a0.f1343a;
            case j1.d.f4947d /* 9 */:
                b1.l(b1Var, this.Q, 0, 0);
                return a0.f1343a;
            case j1.d.f4948f /* 10 */:
                b1Var.g(this.Q, 0, 0, 0.0f);
                return a0.f1343a;
            case 11:
                b1Var.g(this.Q, 0, 0, 0.0f);
                return a0.f1343a;
            default:
                b1.l(b1Var, this.Q, 0, 0);
                return a0.f1343a;
        }
    }
}
