package b8;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f874a;

    /* renamed from: b, reason: collision with root package name */
    public final String f875b;

    /* renamed from: c, reason: collision with root package name */
    public final String f876c;

    /* renamed from: d, reason: collision with root package name */
    public final String f877d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f878f;

    /* renamed from: g, reason: collision with root package name */
    public final String f879g;

    /* renamed from: h, reason: collision with root package name */
    public final String f880h;

    /* renamed from: i, reason: collision with root package name */
    public final int f881i;

    /* renamed from: j, reason: collision with root package name */
    public final int f882j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f883k;

    public c1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i10, int i11, ArrayList arrayList) {
        this.f874a = str;
        this.f875b = str2;
        this.f876c = str3;
        this.f877d = str4;
        this.e = str5;
        this.f878f = str6;
        this.f879g = str7;
        this.f880h = str8;
        this.f881i = i10;
        this.f882j = i11;
        this.f883k = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof c1) {
                c1 c1Var = (c1) obj;
                if (!s8.j.b(this.f874a, c1Var.f874a) || !s8.j.b(this.f875b, c1Var.f875b) || !s8.j.b(this.f876c, c1Var.f876c) || !s8.j.b(this.f877d, c1Var.f877d) || !s8.j.b(this.e, c1Var.e) || !s8.j.b(this.f878f, c1Var.f878f) || !s8.j.b(this.f879g, c1Var.f879g) || !s8.j.b(this.f880h, c1Var.f880h) || this.f881i != c1Var.f881i || this.f882j != c1Var.f882j || !this.f883k.equals(c1Var.f883k)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int i10 = 0;
        String str = this.f874a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f875b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f876c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f877d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f878f;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.f879g;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str8 = this.f880h;
        if (str8 != null) {
            i10 = str8.hashCode();
        }
        return this.f883k.hashCode() + a1.a.c(this.f882j, a1.a.c(this.f881i, (i17 + i10) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder e = s.y.e("ZimMetadata(name=", this.f874a, ", title=", this.f875b, ", summary=");
        a1.a.x(e, this.f876c, ", language=", this.f877d, ", flavour=");
        a1.a.x(e, this.e, ", creator=", this.f878f, ", publisher=");
        a1.a.x(e, this.f879g, ", date=", this.f880h, ", articleCount=");
        e.append(this.f881i);
        e.append(", mediaCount=");
        e.append(this.f882j);
        e.append(", tags=");
        e.append(this.f883k);
        e.append(")");
        return e.toString();
    }
}
