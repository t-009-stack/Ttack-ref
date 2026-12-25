package androidx.lifecycle;

import android.app.Application;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.MainActivity;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class n0 implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ MainActivity Q;

    public /* synthetic */ n0(MainActivity mainActivity, int i10) {
        this.P = i10;
        this.Q = mainActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [b6.f, java.lang.Object] */
    @Override // r8.a
    public final Object a() {
        Bundle bundle;
        switch (this.P) {
            case 0:
                return m0.f(this.Q);
            case BuildConfig.VERSION_CODE /* 1 */:
                MainActivity mainActivity = this.Q;
                b.b0 b0Var = new b.b0(new b.c(mainActivity, 0));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (!s8.j.b(Looper.myLooper(), Looper.getMainLooper())) {
                        new Handler(Looper.getMainLooper()).post(new a3.d(2, mainActivity, b0Var));
                    } else {
                        mainActivity.P.a(new b.d(b0Var, mainActivity));
                    }
                }
                return b0Var;
            case Logger.VERBOSE /* 2 */:
                this.Q.reportFullyDrawn();
                return c8.a0.f1343a;
            case Logger.DEBUG /* 3 */:
                MainActivity mainActivity2 = this.Q;
                return new b.u(mainActivity2.U, new n0(mainActivity2, 2));
            case Logger.INFO /* 4 */:
                ?? obj = new Object();
                this.Q.c().e(obj);
                return obj;
            default:
                MainActivity mainActivity3 = this.Q;
                Application application = mainActivity3.getApplication();
                if (mainActivity3.getIntent() != null) {
                    bundle = mainActivity3.getIntent().getExtras();
                } else {
                    bundle = null;
                }
                return new q0(application, mainActivity3, bundle);
        }
    }
}
