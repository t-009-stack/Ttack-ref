package f0;

import android.util.Size;
import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final Size f3245a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f3246b;

    /* renamed from: c, reason: collision with root package name */
    public final Size f3247c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f3248d;
    public final Size e;

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f3249f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f3250g;

    /* renamed from: h, reason: collision with root package name */
    public final HashMap f3251h;

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f3252i;

    public m(Size size, HashMap hashMap, Size size2, HashMap hashMap2, Size size3, HashMap hashMap3, HashMap hashMap4, HashMap hashMap5, HashMap hashMap6) {
        if (size != null) {
            this.f3245a = size;
            this.f3246b = hashMap;
            if (size2 != null) {
                this.f3247c = size2;
                this.f3248d = hashMap2;
                if (size3 != null) {
                    this.e = size3;
                    this.f3249f = hashMap3;
                    this.f3250g = hashMap4;
                    this.f3251h = hashMap5;
                    this.f3252i = hashMap6;
                    return;
                }
                throw new NullPointerException("Null recordSize");
            }
            throw new NullPointerException("Null previewSize");
        }
        throw new NullPointerException("Null analysisSize");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof m) {
                m mVar = (m) obj;
                if (this.f3245a.equals(mVar.f3245a) && this.f3246b.equals(mVar.f3246b) && this.f3247c.equals(mVar.f3247c) && this.f3248d.equals(mVar.f3248d) && this.e.equals(mVar.e) && this.f3249f.equals(mVar.f3249f) && this.f3250g.equals(mVar.f3250g) && this.f3251h.equals(mVar.f3251h) && this.f3252i.equals(mVar.f3252i)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f3252i.hashCode() ^ ((((((((((((((((this.f3245a.hashCode() ^ 1000003) * 1000003) ^ this.f3246b.hashCode()) * 1000003) ^ this.f3247c.hashCode()) * 1000003) ^ this.f3248d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f3249f.hashCode()) * 1000003) ^ this.f3250g.hashCode()) * 1000003) ^ this.f3251h.hashCode()) * 1000003);
    }

    public final String toString() {
        return "SurfaceSizeDefinition{analysisSize=" + this.f3245a + ", s720pSizeMap=" + this.f3246b + ", previewSize=" + this.f3247c + ", s1440pSizeMap=" + this.f3248d + ", recordSize=" + this.e + ", maximumSizeMap=" + this.f3249f + ", maximum4x3SizeMap=" + this.f3250g + ", maximum16x9SizeMap=" + this.f3251h + ", ultraMaximumSizeMap=" + this.f3252i + "}";
    }
}
