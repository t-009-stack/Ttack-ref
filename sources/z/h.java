package z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final n0.l f10478a;

    public h(n0.l lVar) {
        this.f10478a = lVar;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof h) && this.f10478a.equals(((h) obj).f10478a)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f10478a.hashCode() ^ (-721379959);
    }

    public final String toString() {
        return "Event{eventCode=0, surfaceOutput=" + this.f10478a + "}";
    }
}
