package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final v3.a f4929a;

    public a(v3.a aVar) {
        this.f4929a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && s8.j.b(this.f4929a, ((a) obj).f4929a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4929a.hashCode();
    }

    public final String toString() {
        return "Value(alignmentLine=" + this.f4929a + ')';
    }
}
