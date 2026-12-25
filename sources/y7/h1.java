package y7;

import com.github.luben.zstd.BuildConfig;
import java.util.Comparator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 implements Comparator {
    public final /* synthetic */ int P;

    public /* synthetic */ h1(int i10) {
        this.P = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                h hVar = (h) obj;
                return f2.d.k(Long.valueOf((hVar.f10017a << 48) | (hVar.f10018b << 24) | hVar.f10019c), Long.valueOf((r7.f10018b << 24) | (((h) obj2).f10017a << 48) | r7.f10019c));
            case BuildConfig.VERSION_CODE /* 1 */:
                return f2.d.k(Double.valueOf(((o) obj).f10110a), Double.valueOf(((o) obj2).f10110a));
            case Logger.VERBOSE /* 2 */:
                return f2.d.k(Double.valueOf(((k2) obj2).f10065b), Double.valueOf(((k2) obj).f10065b));
            default:
                return f2.d.k(Double.valueOf(((i0) obj2).f10028d), Double.valueOf(((i0) obj).f10028d));
        }
    }
}
