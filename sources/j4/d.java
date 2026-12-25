package j4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f5456a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5457b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f5458c;

    public d(int i10, int i11, boolean z3) {
        this.f5456a = i10;
        this.f5457b = i11;
        this.f5458c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f5456a == dVar.f5456a && this.f5457b == dVar.f5457b && this.f5458c == dVar.f5458c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5458c) + a1.a.c(this.f5457b, Integer.hashCode(this.f5456a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.f5456a + ", end=" + this.f5457b + ", isRtl=" + this.f5458c + ')';
    }
}
