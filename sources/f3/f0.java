package f3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 extends y {

    /* renamed from: c, reason: collision with root package name */
    public final e3.c f3527c;

    public f0(e3.c cVar) {
        this.f3527c = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        if (s8.j.b(this.f3527c, ((f0) obj).f3527c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3527c.hashCode();
    }

    @Override // f3.y
    public final e3.c m() {
        return this.f3527c;
    }
}
