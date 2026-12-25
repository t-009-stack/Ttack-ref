package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s extends a0 {

    /* renamed from: c, reason: collision with root package name */
    public final float f5858c;

    public s(float f10) {
        super(3);
        this.f5858c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof s) && Float.compare(this.f5858c, ((s) obj).f5858c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f5858c);
    }

    public final String toString() {
        return a1.a.n(new StringBuilder("RelativeHorizontalTo(dx="), this.f5858c, ')');
    }
}
