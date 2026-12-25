package b2;

import android.os.Build;
import android.view.View;
import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.id;
import k2.z0;
import org.maplibre.android.log.Logger;
import y3.v1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b implements g9.g {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ b(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // g9.g
    public final Object k(Object obj, h8.c cVar) {
        switch (this.P) {
            case 0:
                s sVar = (s) this.Q;
                if (Build.VERSION.SDK_INT >= 34) {
                    sVar.l().startStylusHandwriting((View) sVar.Q);
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                ((id) this.Q).i();
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                z0 z0Var = (z0) this.Q;
                z0Var.setValue(((String) z0Var.getValue()) + ((String) obj));
                return c8.a0.f1343a;
            default:
                ((v1) this.Q).P.i(((Number) obj).floatValue());
                return c8.a0.f1343a;
        }
    }
}
