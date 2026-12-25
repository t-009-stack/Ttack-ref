package n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final int f6749a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6750b;

    public k(int i10, int i11) {
        boolean z3;
        this.f6749a = i10;
        this.f6750b = i11;
        if (i10 >= 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (!z3) {
            i1.b.a("negative start index");
        }
        if (!(i11 >= i10)) {
            i1.b.a("end index greater than start");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f6749a == kVar.f6749a && this.f6750b == kVar.f6750b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6750b) + (Integer.hashCode(this.f6749a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Interval(start=");
        sb2.append(this.f6749a);
        sb2.append(", end=");
        return a1.a.o(sb2, this.f6750b, ')');
    }
}
