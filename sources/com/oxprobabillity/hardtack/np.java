package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class np {

    /* renamed from: a, reason: collision with root package name */
    public final String f1970a;

    /* renamed from: b, reason: collision with root package name */
    public final long f1971b;

    /* renamed from: c, reason: collision with root package name */
    public final long f1972c;

    /* renamed from: d, reason: collision with root package name */
    public final long f1973d;
    public final int e;

    public np(String str, long j7, long j9, long j10, int i10) {
        this.f1970a = str;
        this.f1971b = j7;
        this.f1972c = j9;
        this.f1973d = j10;
        this.e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof np)) {
            return false;
        }
        np npVar = (np) obj;
        if (s8.j.b(this.f1970a, npVar.f1970a) && this.f1971b == npVar.f1971b && this.f1972c == npVar.f1972c && this.f1973d == npVar.f1973d && this.e == npVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + a1.a.g(this.f1973d, a1.a.g(this.f1972c, a1.a.g(this.f1971b, this.f1970a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        return "Entry(path=" + this.f1970a + ", offset=" + this.f1971b + ", packed=" + this.f1972c + ", size=" + this.f1973d + ", method=" + this.e + ")";
    }
}
