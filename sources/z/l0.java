package z;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l0 implements y {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ l0(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // z.y
    public final void c(z zVar) {
        y yVar;
        int i10 = this.P;
        Object obj = this.Q;
        switch (i10) {
            case 0:
                n0 n0Var = (n0) ((WeakReference) ((m0) obj).T).get();
                if (n0Var != null) {
                    n0Var.f10497k0.execute(new t0.c(7, n0Var));
                    return;
                }
                return;
            default:
                f0.q0 q0Var = (f0.q0) obj;
                synchronized (q0Var.R) {
                    try {
                        int i11 = q0Var.P - 1;
                        q0Var.P = i11;
                        if (q0Var.Q && i11 == 0) {
                            q0Var.close();
                        }
                        yVar = (y) q0Var.U;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (yVar != null) {
                    yVar.c(zVar);
                    return;
                }
                return;
        }
    }
}
