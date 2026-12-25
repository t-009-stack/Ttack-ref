package u5;

import b1.e2;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j extends f2.f {
    public final /* synthetic */ f2.f V;
    public final /* synthetic */ ThreadPoolExecutor W;

    public j(f2.f fVar, ThreadPoolExecutor threadPoolExecutor) {
        this.V = fVar;
        this.W = threadPoolExecutor;
    }

    @Override // f2.f
    public final void F(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.W;
        try {
            this.V.F(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // f2.f
    public final void G(e2 e2Var) {
        ThreadPoolExecutor threadPoolExecutor = this.W;
        try {
            this.V.G(e2Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
