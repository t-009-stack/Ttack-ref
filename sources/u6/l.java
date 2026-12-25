package u6;

import com.github.luben.zstd.BuildConfig;
import java.util.Calendar;
import java.util.GregorianCalendar;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements r6.v {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ l(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // r6.v
    public final r6.u create(r6.l lVar, y6.a aVar) {
        switch (this.P) {
            case 0:
                if (aVar.f9927a == Number.class) {
                    return (d) this.Q;
                }
                return null;
            case BuildConfig.VERSION_CODE /* 1 */:
                if (aVar.f9927a == Object.class) {
                    return new m(lVar, (r6.t) this.Q);
                }
                return null;
            default:
                Class cls = aVar.f9927a;
                if (cls != Calendar.class && cls != GregorianCalendar.class) {
                    return null;
                }
                return (r6.i) this.Q;
        }
    }

    public String toString() {
        switch (this.P) {
            case Logger.VERBOSE /* 2 */:
                return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((r6.i) this.Q) + "]";
            default:
                return super.toString();
        }
    }
}
