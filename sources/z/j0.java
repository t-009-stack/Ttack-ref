package z;

import android.view.View;
import android.view.autofill.AutofillManager;
import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 implements i0.c {
    public final /* synthetic */ int P;
    public final Object Q;

    public /* synthetic */ j0(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    public void a(View view, int i10, boolean z3) {
        ((AutofillManager) this.Q).notifyViewVisibilityChanged(view, i10, z3);
    }

    @Override // i0.c
    public void v(Throwable th) {
        switch (this.P) {
            case 0:
                ((x0) this.Q).close();
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((m0) this.Q).close();
                return;
            default:
                return;
        }
    }

    @Override // i0.c
    public void x(Object obj) {
        switch (this.P) {
            case 0:
                return;
            case BuildConfig.VERSION_CODE /* 1 */:
                return;
            default:
                ((n0.e) this.Q).run();
                return;
        }
    }

    private final void b(Throwable th) {
    }
}
