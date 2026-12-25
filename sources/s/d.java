package s;

import android.util.Range;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f8099a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8100b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8101c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f8102d;
    public final boolean e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8103f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8104g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f8105h;

    /* renamed from: i, reason: collision with root package name */
    public final Range f8106i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f8107j;

    public d(int i10, boolean z3, int i11, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, Range range, boolean z15) {
        this.f8099a = i10;
        this.f8100b = z3;
        this.f8101c = i11;
        this.f8102d = z10;
        this.e = z11;
        this.f8103f = z12;
        this.f8104g = z13;
        this.f8105h = z14;
        if (range != null) {
            this.f8106i = range;
            this.f8107j = z15;
            return;
        }
        throw new NullPointerException("Null getTargetFpsRange");
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (this.f8099a == dVar.f8099a && this.f8100b == dVar.f8100b && this.f8101c == dVar.f8101c && this.f8102d == dVar.f8102d && this.e == dVar.e && this.f8103f == dVar.f8103f && this.f8104g == dVar.f8104g && this.f8105h == dVar.f8105h && this.f8106i.equals(dVar.f8106i) && this.f8107j == dVar.f8107j) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16 = (this.f8099a ^ 1000003) * 1000003;
        int i17 = 1237;
        if (this.f8100b) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i18 = (((i16 ^ i10) * 1000003) ^ this.f8101c) * 1000003;
        if (this.f8102d) {
            i11 = 1231;
        } else {
            i11 = 1237;
        }
        int i19 = (i18 ^ i11) * 1000003;
        if (this.e) {
            i12 = 1231;
        } else {
            i12 = 1237;
        }
        int i20 = (i19 ^ i12) * 1000003;
        if (this.f8103f) {
            i13 = 1231;
        } else {
            i13 = 1237;
        }
        int i21 = (i20 ^ i13) * 1000003;
        if (this.f8104g) {
            i14 = 1231;
        } else {
            i14 = 1237;
        }
        int i22 = (i21 ^ i14) * 1000003;
        if (this.f8105h) {
            i15 = 1231;
        } else {
            i15 = 1237;
        }
        int hashCode = (((i22 ^ i15) * 1000003) ^ this.f8106i.hashCode()) * 1000003;
        if (this.f8107j) {
            i17 = 1231;
        }
        return hashCode ^ i17;
    }

    public final String toString() {
        return "FeatureSettings{getCameraMode=" + this.f8099a + ", hasVideoCapture=" + this.f8100b + ", getRequiredMaxBitDepth=" + this.f8101c + ", isPreviewStabilizationOn=" + this.f8102d + ", isUltraHdrOn=" + this.e + ", isHighSpeedOn=" + this.f8103f + ", isFeatureComboInvocation=" + this.f8104g + ", requiresFeatureComboQuery=" + this.f8105h + ", getTargetFpsRange=" + this.f8106i + ", isStrictFpsRequired=" + this.f8107j + "}";
    }
}
