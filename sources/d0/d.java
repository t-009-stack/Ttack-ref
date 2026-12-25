package d0;

import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f2459a;

    /* renamed from: b, reason: collision with root package name */
    public final a0.b f2460b;

    public d(String str, a0.b bVar) {
        j.f("featureRequiring", bVar);
        this.f2459a = str;
        this.f2460b = bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (j.b(this.f2459a, dVar.f2459a) && j.b(this.f2460b, dVar.f2460b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2460b.hashCode() + (this.f2459a.hashCode() * 31);
    }

    public final String toString() {
        return "UseCaseMissing(requiredUseCases=" + this.f2459a + ", featureRequiring=" + this.f2460b + ')';
    }
}
