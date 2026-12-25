package f4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f3604a;

    /* renamed from: b, reason: collision with root package name */
    public final c8.e f3605b;

    public a(String str, c8.e eVar) {
        this.f3604a = str;
        this.f3605b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (s8.j.b(this.f3604a, aVar.f3604a) && s8.j.b(this.f3605b, aVar.f3605b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = 0;
        String str = this.f3604a;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        c8.e eVar = this.f3605b;
        if (eVar != null) {
            i11 = eVar.hashCode();
        }
        return i12 + i11;
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f3604a + ", action=" + this.f3605b + ')';
    }
}
