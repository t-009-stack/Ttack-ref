package n1;

import com.github.luben.zstd.BuildConfig;
import java.util.Comparator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements Comparator {
    public final /* synthetic */ int P;
    public final /* synthetic */ d2.h Q;

    public /* synthetic */ v(d2.h hVar, int i10) {
        this.P = i10;
        this.Q = hVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                Object key = ((g0) obj).getKey();
                d2.h hVar = this.Q;
                return f2.d.k(Integer.valueOf(hVar.c(key)), Integer.valueOf(hVar.c(((g0) obj2).getKey())));
            case BuildConfig.VERSION_CODE /* 1 */:
                Object key2 = ((g0) obj).getKey();
                d2.h hVar2 = this.Q;
                return f2.d.k(Integer.valueOf(hVar2.c(key2)), Integer.valueOf(hVar2.c(((g0) obj2).getKey())));
            case Logger.VERBOSE /* 2 */:
                Object key3 = ((g0) obj2).getKey();
                d2.h hVar3 = this.Q;
                return f2.d.k(Integer.valueOf(hVar3.c(key3)), Integer.valueOf(hVar3.c(((g0) obj).getKey())));
            default:
                Object key4 = ((g0) obj2).getKey();
                d2.h hVar4 = this.Q;
                return f2.d.k(Integer.valueOf(hVar4.c(key4)), Integer.valueOf(hVar4.c(((g0) obj).getKey())));
        }
    }
}
