package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f5544a;

    public c1(String str) {
        this.f5544a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c1) && s8.j.b(this.f5544a, ((c1) obj).f5544a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5544a.hashCode();
    }

    public final String toString() {
        return e2.a.k(new StringBuilder("OpaqueKey(key="), this.f5544a, ')');
    }
}
