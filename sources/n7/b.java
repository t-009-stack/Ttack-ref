package n7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f6898a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6899b;

    public b(int i10, int i11) {
        this.f6898a = i10;
        this.f6899b = i11;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f6898a != bVar.f6898a || this.f6899b != bVar.f6899b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6899b ^ this.f6898a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f6898a);
        sb2.append("(");
        return a1.a.o(sb2, this.f6899b, ')');
    }
}
