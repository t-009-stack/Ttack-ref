package a8;

import com.github.luben.zstd.BuildConfig;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class l0 implements Runnable {
    public final /* synthetic */ int P;
    public final /* synthetic */ r8.a Q;

    public /* synthetic */ l0(int i10, r8.a aVar) {
        this.P = i10;
        this.Q = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.P;
        r8.a aVar = this.Q;
        switch (i10) {
            case 0:
                try {
                    aVar.a();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case BuildConfig.VERSION_CODE /* 1 */:
                aVar.a();
                return;
            case Logger.VERBOSE /* 2 */:
                aVar.a();
                return;
            case Logger.DEBUG /* 3 */:
                aVar.a();
                return;
            case Logger.INFO /* 4 */:
                aVar.a();
                return;
            case 5:
                aVar.a();
                return;
            default:
                aVar.a();
                return;
        }
    }
}
