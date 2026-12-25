package a9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f270a;

    /* renamed from: b, reason: collision with root package name */
    public final x8.d f271b;

    public g(String str, x8.d dVar) {
        this.f270a = str;
        this.f271b = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (s8.j.b(this.f270a, gVar.f270a) && s8.j.b(this.f271b, gVar.f271b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f271b.hashCode() + (this.f270a.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f270a + ", range=" + this.f271b + ')';
    }
}
