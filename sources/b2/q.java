package b2;

import android.os.CancellationSignal;
import d2.v1;
import d9.p1;
import i4.o0;
import s1.q0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class q implements CancellationSignal.OnCancelListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f750a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f751b;

    public /* synthetic */ q(int i10, Object obj) {
        this.f750a = i10;
        this.f751b = obj;
    }

    @Override // android.os.CancellationSignal.OnCancelListener
    public final void onCancel() {
        int i10 = this.f750a;
        Object obj = this.f751b;
        switch (i10) {
            case 0:
                v1 v1Var = (v1) obj;
                if (v1Var != null) {
                    q0 q0Var = v1Var.f2766d;
                    if (q0Var != null) {
                        q0Var.e(o0.f4776b);
                    }
                    q0 q0Var2 = v1Var.f2766d;
                    if (q0Var2 != null) {
                        q0Var2.f(o0.f4776b);
                        return;
                    }
                    return;
                }
                return;
            default:
                ((p1) obj).e(null);
                return;
        }
    }
}
