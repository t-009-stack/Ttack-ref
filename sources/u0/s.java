package u0;

import com.github.luben.zstd.BuildConfig;
import d2.s1;
import f0.f1;
import f0.q0;
import f0.x0;
import java.util.concurrent.Executor;
import org.maplibre.android.log.Logger;
import z.a1;
import z.d1;
import z.n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class s implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    public /* synthetic */ s(int i10, Object obj, Object obj2) {
        this.P = i10;
        this.Q = obj;
        this.R = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.P) {
            case 0:
                v vVar = (v) this.Q;
                n1 n1Var = (n1) this.R;
                n1 n1Var2 = vVar.f8662h;
                if (n1Var2 != null && n1Var2 == n1Var) {
                    vVar.f8662h = null;
                    vVar.f8661g = null;
                }
                x0 x0Var = vVar.f8666l;
                if (x0Var != null) {
                    x0Var.c();
                    vVar.f8666l = null;
                    return;
                }
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                s1 s1Var = (s1) this.Q;
                f1 f1Var = (f1) this.R;
                s1Var.getClass();
                f1Var.c(s1Var);
                return;
            case Logger.VERBOSE /* 2 */:
                z.s sVar = (z.s) this.Q;
                z4.i iVar = (z4.i) this.R;
                s.m mVar = sVar.f10551g;
                x.a aVar = mVar.f8204b;
                synchronized (aVar.f9223a) {
                    aVar.f9225c.clear();
                    aVar.f9226d.clear();
                    aVar.f9227f.clear();
                    aVar.e.clear();
                    aVar.f9228g = 0;
                }
                mVar.f8211j.k();
                if (sVar.f10550f != null) {
                    Executor executor = sVar.f10549d;
                    if (executor instanceof z.m) {
                        z.m mVar2 = (z.m) executor;
                        synchronized (mVar2.P) {
                            try {
                                if (!mVar2.Q.isShutdown()) {
                                    mVar2.Q.shutdown();
                                }
                            } finally {
                            }
                        }
                    }
                    sVar.f10550f.quit();
                }
                iVar.a(null);
                return;
            case Logger.DEBUG /* 3 */:
                q0 q0Var = (q0) this.Q;
                q0 q0Var2 = (q0) this.R;
                q0Var.l();
                if (q0Var2 != null) {
                    q0Var2.l();
                    return;
                }
                return;
            case Logger.INFO /* 4 */:
                a1 a1Var = (a1) this.Q;
                f1 f1Var2 = (f1) this.R;
                a1Var.getClass();
                f1Var2.c(a1Var);
                return;
            default:
                ((d1) this.Q).y((n1) this.R);
                return;
        }
    }
}
