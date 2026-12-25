package a8;

import com.github.luben.zstd.BuildConfig;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.util.Comparator;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i0 implements Comparator {
    public final /* synthetic */ int P;

    public /* synthetic */ i0(int i10) {
        this.P = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                return f2.d.k(Long.valueOf(((f0) obj).f191b), Long.valueOf(((f0) obj2).f191b));
            case BuildConfig.VERSION_CODE /* 1 */:
                return f2.d.k(Double.valueOf(((b8.q0) obj2).f985b), Double.valueOf(((b8.q0) obj).f985b));
            case Logger.VERBOSE /* 2 */:
                return f2.d.k(Double.valueOf(((b8.e0) obj2).f899b), Double.valueOf(((b8.e0) obj).f899b));
            case Logger.DEBUG /* 3 */:
                return f2.d.k(Long.valueOf(((b8.o0) obj2).f969b), Long.valueOf(((b8.o0) obj).f969b));
            case Logger.INFO /* 4 */:
                return f2.d.k(Long.valueOf(((b8.s0) obj).f1001a.f1051b), Long.valueOf(((b8.s0) obj2).f1001a.f1051b));
            case 5:
                return ((Comparable) obj).compareTo((Comparable) obj2);
            default:
                return f2.d.k(Boolean.valueOf(!(((InetAddress) obj) instanceof Inet4Address)), Boolean.valueOf(!(((InetAddress) obj2) instanceof Inet4Address)));
        }
    }
}
