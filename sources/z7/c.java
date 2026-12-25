package z7;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c implements r8.a {
    public final /* synthetic */ int P;
    public final /* synthetic */ g Q;

    public /* synthetic */ c(g gVar, int i10) {
        this.P = i10;
        this.Q = gVar;
    }

    @Override // r8.a
    public final Object a() {
        switch (this.P) {
            case 0:
                g gVar = this.Q;
                if (!gVar.e) {
                    gVar.close();
                }
                return c8.a0.f1343a;
            case BuildConfig.VERSION_CODE /* 1 */:
                g gVar2 = this.Q;
                if (!gVar2.f10646k) {
                    try {
                        gVar2.f10641f = gVar2.f10637a.connectGatt(gVar2.f10653r.f10674b, false, gVar2, 2);
                    } catch (Exception unused) {
                    }
                    if (gVar2.f10641f == null) {
                        gVar2.close();
                    }
                }
                return c8.a0.f1343a;
            case Logger.VERBOSE /* 2 */:
                this.Q.e();
                break;
            case Logger.DEBUG /* 3 */:
                this.Q.close();
                break;
            default:
                g gVar3 = this.Q;
                if (gVar3.e) {
                    gVar3.f10651p = true;
                    gVar3.e();
                }
                return c8.a0.f1343a;
        }
        return c8.a0.f1343a;
    }
}
