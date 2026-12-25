package h2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z7 {

    /* renamed from: a, reason: collision with root package name */
    public final int f4488a;

    public final boolean equals(Object obj) {
        if (obj instanceof z7) {
            if (this.f4488a != ((z7) obj).f4488a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4488a);
    }

    public final String toString() {
        int i10 = this.f4488a;
        if (i10 == 0) {
            return "Hour";
        }
        if (i10 == 1) {
            return "Minute";
        }
        return BuildConfig.FLAVOR;
    }
}
