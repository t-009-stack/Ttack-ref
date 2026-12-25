package c2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final i4.g f1269a;

    /* renamed from: b, reason: collision with root package name */
    public i4.g f1270b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1271c = false;

    /* renamed from: d, reason: collision with root package name */
    public e f1272d = null;

    public s(i4.g gVar, i4.g gVar2) {
        this.f1269a = gVar;
        this.f1270b = gVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        if (s8.j.b(this.f1269a, sVar.f1269a) && s8.j.b(this.f1270b, sVar.f1270b) && this.f1271c == sVar.f1271c && s8.j.b(this.f1272d, sVar.f1272d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int f10 = a1.a.f((this.f1270b.hashCode() + (this.f1269a.hashCode() * 31)) * 31, 31, this.f1271c);
        e eVar = this.f1272d;
        if (eVar == null) {
            hashCode = 0;
        } else {
            hashCode = eVar.hashCode();
        }
        return f10 + hashCode;
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f1269a) + ", substitution=" + ((Object) this.f1270b) + ", isShowingSubstitution=" + this.f1271c + ", layoutCache=" + this.f1272d + ')';
    }
}
