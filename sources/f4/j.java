package f4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final int f3621a;

    public final boolean equals(Object obj) {
        if (obj instanceof j) {
            if (this.f3621a != ((j) obj).f3621a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3621a);
    }

    public final String toString() {
        int i10 = this.f3621a;
        if (i10 == 0) {
            return "Button";
        }
        if (i10 == 1) {
            return "Checkbox";
        }
        if (i10 == 2) {
            return "Switch";
        }
        if (i10 == 3) {
            return "RadioButton";
        }
        if (i10 == 4) {
            return "Tab";
        }
        if (i10 == 5) {
            return "Image";
        }
        if (i10 == 6) {
            return "DropdownList";
        }
        if (i10 == 7) {
            return "Picker";
        }
        if (i10 == 8) {
            return "Carousel";
        }
        return "Unknown";
    }
}
