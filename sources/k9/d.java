package k9;

import d9.t;
import d9.u0;
import i9.u;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d extends u0 implements Executor {
    public static final d R = new t();
    public static final t S;

    /* JADX WARN: Type inference failed for: r0v0, types: [d9.t, k9.d] */
    static {
        l lVar = l.R;
        int i10 = u.f4884a;
        if (64 >= i10) {
            i10 = 64;
        }
        S = lVar.L(i9.b.l(i10, 12, "kotlinx.coroutines.io.parallelism"));
    }

    @Override // d9.t
    public final void I(h8.h hVar, Runnable runnable) {
        S.I(hVar, runnable);
    }

    @Override // d9.t
    public final void J(h8.h hVar, Runnable runnable) {
        S.J(hVar, runnable);
    }

    @Override // d9.t
    public final t L(int i10) {
        return l.R.L(i10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        I(h8.i.P, runnable);
    }

    @Override // d9.t
    public final String toString() {
        return "Dispatchers.IO";
    }
}
