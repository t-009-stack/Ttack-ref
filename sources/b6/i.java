package b6;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends z.c {

    /* renamed from: x, reason: collision with root package name */
    public final b f850x;

    public i(b bVar) {
        s8.j.f("latestEvent", bVar);
        this.f850x = bVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && i.class == obj.getClass() && s8.j.b(this.f850x, ((i) obj).f850x)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f850x.hashCode() - 31;
    }

    public final String toString() {
        return "InProgress(latestEvent=" + this.f850x + ", direction=-1)";
    }
}
