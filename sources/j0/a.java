package j0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f4893a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4894b;

    /* renamed from: c, reason: collision with root package name */
    public final float f4895c;

    /* renamed from: d, reason: collision with root package name */
    public final float f4896d;

    public a(float f10, float f11, float f12, float f13) {
        this.f4893a = f10;
        this.f4894b = f11;
        this.f4895c = f12;
        this.f4896d = f13;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Float.floatToIntBits(this.f4893a) == Float.floatToIntBits(aVar.f4893a) && Float.floatToIntBits(this.f4894b) == Float.floatToIntBits(aVar.f4894b) && Float.floatToIntBits(this.f4895c) == Float.floatToIntBits(aVar.f4895c) && Float.floatToIntBits(this.f4896d) == Float.floatToIntBits(aVar.f4896d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f4896d) ^ ((((((Float.floatToIntBits(this.f4893a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f4894b)) * 1000003) ^ Float.floatToIntBits(this.f4895c)) * 1000003);
    }

    public final String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.f4893a + ", maxZoomRatio=" + this.f4894b + ", minZoomRatio=" + this.f4895c + ", linearZoom=" + this.f4896d + "}";
    }
}
