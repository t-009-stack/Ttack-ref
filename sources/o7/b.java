package o7;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7080a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7081b;

    public b(int i10, ArrayList arrayList) {
        this.f7080a = new ArrayList(arrayList);
        this.f7081b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        return this.f7080a.equals(((b) obj).f7080a);
    }

    public final int hashCode() {
        return this.f7080a.hashCode();
    }

    public final String toString() {
        return "{ " + this.f7080a + " }";
    }
}
