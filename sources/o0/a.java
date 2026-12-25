package o0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final p0.b f6923a;

    /* renamed from: b, reason: collision with root package name */
    public final p0.b f6924b;

    public a(p0.b bVar, p0.b bVar2) {
        this.f6923a = bVar;
        this.f6924b = bVar2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f6923a.equals(aVar.f6923a) && this.f6924b.equals(aVar.f6924b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f6924b.hashCode() ^ ((this.f6923a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "DualOutConfig{primaryOutConfig=" + this.f6923a + ", secondaryOutConfig=" + this.f6924b + "}";
    }
}
