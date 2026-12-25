package c2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f1296a;

    /* renamed from: b, reason: collision with root package name */
    public String f1297b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1298c = false;

    /* renamed from: d, reason: collision with root package name */
    public g f1299d = null;

    public w(String str, String str2) {
        this.f1296a = str;
        this.f1297b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (s8.j.b(this.f1296a, wVar.f1296a) && s8.j.b(this.f1297b, wVar.f1297b) && this.f1298c == wVar.f1298c && s8.j.b(this.f1299d, wVar.f1299d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int f10 = a1.a.f(a1.a.e(this.f1296a.hashCode() * 31, 31, this.f1297b), 31, this.f1298c);
        g gVar = this.f1299d;
        if (gVar == null) {
            hashCode = 0;
        } else {
            hashCode = gVar.hashCode();
        }
        return f10 + hashCode;
    }

    public final String toString() {
        return "TextSubstitution(layoutCache=" + this.f1299d + ", isShowingSubstitution=" + this.f1298c + ')';
    }
}
