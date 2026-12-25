package y2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final float f9657a;

    public i(float f10) {
        this.f9657a = f10;
    }

    public final int a(int i10, int i11) {
        return Math.round((1 + this.f9657a) * ((i11 - i10) / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i) && Float.compare(this.f9657a, ((i) obj).f9657a) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9657a);
    }

    public final String toString() {
        return a1.a.n(new StringBuilder("Vertical(bias="), this.f9657a, ')');
    }
}
