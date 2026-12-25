package m4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final n f6583a;

    public i(n nVar) {
        this.f6583a = nVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof i) || !s8.j.b(this.f6583a, ((i) obj).f6583a)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6583a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.f6583a + ", loaderKey=null)";
    }
}
