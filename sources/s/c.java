package s;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final List f8088a;

    /* renamed from: b, reason: collision with root package name */
    public final List f8089b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8090c;

    /* renamed from: d, reason: collision with root package name */
    public final int f8091d;
    public final int e;

    public c(List list, List list2, int i10, int i11, int i12) {
        this.f8088a = list;
        this.f8089b = list2;
        this.f8090c = i10;
        this.f8091d = i11;
        this.e = i12;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            List list = cVar.f8089b;
            List list2 = cVar.f8088a;
            List list3 = this.f8088a;
            if (list3 != null ? list3.equals(list2) : list2 == null) {
                List list4 = this.f8089b;
                if (list4 != null ? list4.equals(list) : list == null) {
                    if (this.f8090c == cVar.f8090c && this.f8091d == cVar.f8091d && this.e == cVar.e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        List list = this.f8088a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = (hashCode ^ 1000003) * 1000003;
        List list2 = this.f8089b;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return this.e ^ ((((((i10 ^ i11) * 1000003) ^ this.f8090c) * 1000003) ^ this.f8091d) * 1000003);
    }

    public final String toString() {
        return "BestSizesAndMaxFpsForConfigs{bestSizes=" + this.f8088a + ", bestSizesForStreamUseCase=" + this.f8089b + ", maxFpsForBestSizes=" + this.f8090c + ", maxFpsForStreamUseCase=" + this.f8091d + ", maxFpsForAllSizes=" + this.e + "}";
    }
}
