package m4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Object f6578a;

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (!s8.j.b(this.f6578a, ((h) obj).f6578a)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f6578a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "AsyncTypefaceResult(result=" + this.f6578a + ')';
    }
}
