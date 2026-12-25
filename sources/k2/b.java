package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends s {

    /* renamed from: d, reason: collision with root package name */
    public final int f5538d;

    public b(int i10) {
        this.f5538d = i10;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof b) && ((b) obj).f5538d == this.f5538d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5538d * 31;
    }
}
