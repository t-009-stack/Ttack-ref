package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final long f10001a;

    /* renamed from: b, reason: collision with root package name */
    public final String f10002b;

    /* renamed from: c, reason: collision with root package name */
    public final String f10003c;

    /* renamed from: d, reason: collision with root package name */
    public final s0 f10004d;
    public final u e;

    /* renamed from: f, reason: collision with root package name */
    public final String f10005f;

    /* renamed from: g, reason: collision with root package name */
    public final String f10006g;

    public f(long j7, String str, String str2, s0 s0Var, u uVar, String str3, String str4) {
        this.f10001a = j7;
        this.f10002b = str;
        this.f10003c = str2;
        this.f10004d = s0Var;
        this.e = uVar;
        this.f10005f = str3;
        this.f10006g = str4;
    }

    public static f a(f fVar, String str) {
        return new f(fVar.f10001a, fVar.f10002b, fVar.f10003c, fVar.f10004d, fVar.e, str, fVar.f10006g);
    }

    public final String b() {
        String o10;
        s0 s0Var = this.f10004d;
        if (s0Var != null && (o10 = j.o(s0Var.P, new String[0])) != null) {
            return o10;
        }
        Object obj = n0.f10105a;
        return j.o(n0.a(this.f10003c), new String[0]);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f10001a == fVar.f10001a && s8.j.b(this.f10002b, fVar.f10002b) && s8.j.b(this.f10003c, fVar.f10003c) && this.f10004d == fVar.f10004d && s8.j.b(this.e, fVar.e) && s8.j.b(this.f10005f, fVar.f10005f) && s8.j.b(this.f10006g, fVar.f10006g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = Long.hashCode(this.f10001a) * 31;
        int i10 = 0;
        String str = this.f10002b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int e = a1.a.e((hashCode4 + hashCode) * 31, 31, this.f10003c);
        s0 s0Var = this.f10004d;
        if (s0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = s0Var.hashCode();
        }
        int hashCode5 = (this.e.hashCode() + ((e + hashCode2) * 31)) * 31;
        String str2 = this.f10005f;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i11 = (hashCode5 + hashCode3) * 31;
        String str3 = this.f10006g;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i11 + i10;
    }

    public final String toString() {
        return "AtlasPlace(id=" + this.f10001a + ", name=" + this.f10002b + ", kind=" + this.f10003c + ", poi=" + this.f10004d + ", point=" + this.e + ", detail=" + this.f10005f + ", latinName=" + this.f10006g + ")";
    }
}
