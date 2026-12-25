package u4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n implements v4.a {

    /* renamed from: a, reason: collision with root package name */
    public final float f8679a;

    public n(float f10) {
        this.f8679a = f10;
    }

    @Override // v4.a
    public final float a(float f10) {
        return f10 / this.f8679a;
    }

    @Override // v4.a
    public final float b(float f10) {
        return f10 * this.f8679a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof n) && Float.compare(this.f8679a, ((n) obj).f8679a) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f8679a);
    }

    public final String toString() {
        return a1.a.n(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f8679a, ')');
    }
}
