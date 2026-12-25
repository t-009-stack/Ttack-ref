package b8;

import android.media.MediaCodec;
import com.github.luben.zstd.BuildConfig;
import java.util.Comparator;
import org.maplibre.android.log.Logger;
import z.e1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final /* synthetic */ class c0 implements Comparator {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    public /* synthetic */ c0(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i10;
        int i11 = this.P;
        Object obj3 = this.Q;
        switch (i11) {
            case 0:
                return ((Number) ((b0) obj3).e(obj, obj2)).intValue();
            case BuildConfig.VERSION_CODE /* 1 */:
                return ((Number) ((b0) obj3).e(obj, obj2)).intValue();
            case Logger.VERBOSE /* 2 */:
                return ((Number) ((a9.v) obj3).e(obj, obj2)).intValue();
            case Logger.DEBUG /* 3 */:
                return ((Number) ((r8.e) obj3).e(obj, obj2)).intValue();
            case Logger.INFO /* 4 */:
                for (r8.c cVar : (r8.c[]) obj3) {
                    int k10 = f2.d.k((Comparable) cVar.g(obj), (Comparable) cVar.g(obj2));
                    if (k10 != 0) {
                        return k10;
                    }
                }
                return 0;
            default:
                f0.i iVar = (f0.i) obj2;
                ((l0.b) obj3).getClass();
                Class cls = ((f0.i) obj).f3201a.f3307j;
                int i12 = 0;
                if (cls == MediaCodec.class) {
                    i10 = 2;
                } else if (cls != e1.class && cls != r0.d.class) {
                    i10 = 1;
                } else {
                    i10 = 0;
                }
                Class cls2 = iVar.f3201a.f3307j;
                if (cls2 == MediaCodec.class) {
                    i12 = 2;
                } else if (cls2 != e1.class && cls2 != r0.d.class) {
                    i12 = 1;
                }
                return i10 - i12;
        }
    }
}
