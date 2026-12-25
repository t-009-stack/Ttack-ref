package f4;

import com.github.luben.zstd.BuildConfig;
import java.util.Comparator;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h implements Comparator {
    public static final h Q = new h(0);
    public static final h R = new h(1);
    public static final h S = new h(2);
    public final /* synthetic */ int P;

    public /* synthetic */ h(int i10) {
        this.P = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                e3.c h6 = ((r) obj).h();
                e3.c h10 = ((r) obj2).h();
                int compare = Float.compare(h6.f3042a, h10.f3042a);
                if (compare == 0) {
                    int compare2 = Float.compare(h6.f3043b, h10.f3043b);
                    if (compare2 == 0) {
                        int compare3 = Float.compare(h6.f3045d, h10.f3045d);
                        if (compare3 == 0) {
                            return Float.compare(h6.f3044c, h10.f3044c);
                        }
                        return compare3;
                    }
                    return compare2;
                }
                return compare;
            case BuildConfig.VERSION_CODE /* 1 */:
                e3.c h11 = ((r) obj).h();
                e3.c h12 = ((r) obj2).h();
                int compare4 = Float.compare(h12.f3044c, h11.f3044c);
                if (compare4 == 0) {
                    int compare5 = Float.compare(h11.f3043b, h12.f3043b);
                    if (compare5 == 0) {
                        int compare6 = Float.compare(h11.f3045d, h12.f3045d);
                        if (compare6 == 0) {
                            return Float.compare(h12.f3042a, h11.f3042a);
                        }
                        return compare6;
                    }
                    return compare5;
                }
                return compare4;
            default:
                c8.j jVar = (c8.j) obj;
                c8.j jVar2 = (c8.j) obj2;
                int compare7 = Float.compare(((e3.c) jVar.P).f3043b, ((e3.c) jVar2.P).f3043b);
                if (compare7 == 0) {
                    return Float.compare(((e3.c) jVar.P).f3045d, ((e3.c) jVar2.P).f3045d);
                }
                return compare7;
        }
    }
}
