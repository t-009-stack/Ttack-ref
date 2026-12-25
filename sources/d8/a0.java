package d8;

import com.github.luben.zstd.BuildConfig;
import com.oxprobabillity.hardtack.jp;
import java.util.Iterator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a0 implements Iterable, t8.a {
    public final /* synthetic */ int P;
    public final Object Q;

    public /* synthetic */ a0(int i10, Object obj) {
        this.P = i10;
        this.Q = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.P) {
            case 0:
                return new b0(s8.j.i((Object[]) ((jp) this.Q).Q));
            case BuildConfig.VERSION_CODE /* 1 */:
                return new c8.r((q9.u) this.Q);
            default:
                return new a9.c((a9.d) this.Q);
        }
    }
}
