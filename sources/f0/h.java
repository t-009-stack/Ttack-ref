package f0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Object f3197a;

    public h(Object obj) {
        this.f3197a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return this.f3197a.equals(((h) obj).f3197a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f3197a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "Identifier{value=" + this.f3197a + "}";
    }
}
