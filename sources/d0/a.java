package d0;

import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements e {

    /* renamed from: a, reason: collision with root package name */
    public final b0.c f2456a;

    public a(b0.c cVar) {
        this.f2456a = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && j.b(this.f2456a, ((a) obj).f2456a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2456a.hashCode();
    }

    public final String toString() {
        return "Supported(resolvedFeatureGroup=" + this.f2456a + ')';
    }
}
