package ba;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: d, reason: collision with root package name */
    public static final ha.i f1070d;
    public static final ha.i e;

    /* renamed from: f, reason: collision with root package name */
    public static final ha.i f1071f;

    /* renamed from: g, reason: collision with root package name */
    public static final ha.i f1072g;

    /* renamed from: h, reason: collision with root package name */
    public static final ha.i f1073h;

    /* renamed from: i, reason: collision with root package name */
    public static final ha.i f1074i;

    /* renamed from: a, reason: collision with root package name */
    public final ha.i f1075a;

    /* renamed from: b, reason: collision with root package name */
    public final ha.i f1076b;

    /* renamed from: c, reason: collision with root package name */
    public final int f1077c;

    static {
        ha.i iVar = ha.i.S;
        f1070d = e0.g.g(":");
        e = e0.g.g(":status");
        f1071f = e0.g.g(":method");
        f1072g = e0.g.g(":path");
        f1073h = e0.g.g(":scheme");
        f1074i = e0.g.g(":authority");
    }

    public b(ha.i iVar, ha.i iVar2) {
        s8.j.f("name", iVar);
        s8.j.f("value", iVar2);
        this.f1075a = iVar;
        this.f1076b = iVar2;
        this.f1077c = iVar2.a() + iVar.a() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (s8.j.b(this.f1075a, bVar.f1075a) && s8.j.b(this.f1076b, bVar.f1076b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1076b.hashCode() + (this.f1075a.hashCode() * 31);
    }

    public final String toString() {
        return this.f1075a.h() + ": " + this.f1076b.h();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(String str, String str2) {
        this(e0.g.g(str), e0.g.g(str2));
        s8.j.f("name", str);
        s8.j.f("value", str2);
        ha.i iVar = ha.i.S;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(ha.i iVar, String str) {
        this(iVar, e0.g.g(str));
        s8.j.f("name", iVar);
        s8.j.f("value", str);
        ha.i iVar2 = ha.i.S;
    }
}
