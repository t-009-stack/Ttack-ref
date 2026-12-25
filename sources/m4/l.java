package m4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements n {

    /* renamed from: a, reason: collision with root package name */
    public final y f6584a;

    /* renamed from: b, reason: collision with root package name */
    public final z f6585b;

    public l(z zVar, y yVar) {
        this.f6584a = yVar;
        this.f6585b = zVar;
    }

    @Override // m4.n
    public final int a() {
        return 0;
    }

    @Override // m4.n
    public final int b() {
        return 1;
    }

    @Override // m4.n
    public final z c() {
        return this.f6585b;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof l) {
                l lVar = (l) obj;
                if (!s8.j.b(this.f6585b, lVar.f6585b) || !this.f6584a.equals(lVar.f6584a)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f6584a.f6598a.hashCode() + a1.a.c(0, (1989682179 + this.f6585b.P) * 31, 31);
    }

    public final String toString() {
        return "Font(familyName=\"DeviceFontFamilyName(name=sans-serif-condensed)\", weight=" + this.f6585b + ", style=" + ((Object) v.a(0)) + ')';
    }
}
