package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f8 {
    public static final e8 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f1621a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1622b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1623c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1624d;

    public f8() {
        this.f1621a = "112";
        this.f1622b = null;
        this.f1623c = null;
        this.f1624d = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8)) {
            return false;
        }
        f8 f8Var = (f8) obj;
        if (s8.j.b(this.f1621a, f8Var.f1621a) && s8.j.b(this.f1622b, f8Var.f1622b) && s8.j.b(this.f1623c, f8Var.f1623c) && s8.j.b(this.f1624d, f8Var.f1624d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        String str = this.f1621a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f1622b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f1623c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f1624d;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i13 + i10;
    }

    public final String toString() {
        StringBuilder e = s.y.e("Entry(any=", this.f1621a, ", ambulance=", this.f1622b, ", police=");
        e.append(this.f1623c);
        e.append(", fire=");
        e.append(this.f1624d);
        e.append(")");
        return e.toString();
    }

    public /* synthetic */ f8(int i10, String str, String str2, String str3, String str4) {
        if ((i10 & 1) == 0) {
            this.f1621a = null;
        } else {
            this.f1621a = str;
        }
        if ((i10 & 2) == 0) {
            this.f1622b = null;
        } else {
            this.f1622b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f1623c = null;
        } else {
            this.f1623c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f1624d = null;
        } else {
            this.f1624d = str4;
        }
    }
}
