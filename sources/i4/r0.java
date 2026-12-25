package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 implements b {

    /* renamed from: a, reason: collision with root package name */
    public final String f4797a;

    public r0(String str) {
        this.f4797a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        if (s8.j.b(this.f4797a, ((r0) obj).f4797a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4797a.hashCode();
    }

    public final String toString() {
        return e2.a.k(new StringBuilder("VerbatimTtsAnnotation(verbatim="), this.f4797a, ')');
    }
}
