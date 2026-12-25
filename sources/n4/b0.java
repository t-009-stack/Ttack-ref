package n4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    public final i4.g f6822a;

    /* renamed from: b, reason: collision with root package name */
    public final p f6823b;

    public b0(i4.g gVar, p pVar) {
        this.f6822a = gVar;
        this.f6823b = pVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (s8.j.b(this.f6822a, b0Var.f6822a) && s8.j.b(this.f6823b, b0Var.f6823b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6823b.hashCode() + (this.f6822a.hashCode() * 31);
    }

    public final String toString() {
        return "TransformedText(text=" + ((Object) this.f6822a) + ", offsetMapping=" + this.f6823b + ')';
    }
}
