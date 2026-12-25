package z;

import com.github.luben.zstd.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 extends z {
    public final /* synthetic */ int S = 1;
    public final Object T;

    public m0(x0 x0Var) {
        super(x0Var);
        this.T = new AtomicBoolean(false);
    }

    @Override // z.z, java.lang.AutoCloseable
    public void close() {
        switch (this.S) {
            case BuildConfig.VERSION_CODE /* 1 */:
                if (!((AtomicBoolean) this.T).getAndSet(true)) {
                    super.close();
                    return;
                }
                return;
            default:
                super.close();
                return;
        }
    }

    public m0(x0 x0Var, n0 n0Var) {
        super(x0Var);
        this.T = new WeakReference(n0Var);
        c(new l0(0, this));
    }
}
