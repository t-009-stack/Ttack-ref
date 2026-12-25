package s;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z implements Runnable {
    public final Executor P;
    public boolean Q = false;
    public final /* synthetic */ a0 R;

    public z(a0 a0Var, h0.k kVar) {
        this.R = a0Var;
        this.P = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.P.execute(new a3.a(27, this));
    }
}
