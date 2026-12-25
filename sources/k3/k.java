package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5834c;

    public k(float f10) {
        super(3);
        this.f5834c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k) && Float.compare(this.f5834c, ((k) obj).f5834c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5834c);
    }

    public final String toString() {
        return a1.a.n(new StringBuilder("HorizontalTo(x="), this.f5834c, ')');
    }
}
