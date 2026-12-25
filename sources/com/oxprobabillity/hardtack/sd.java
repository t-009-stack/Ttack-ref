package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class sd {

    /* renamed from: a, reason: collision with root package name */
    public final y7.g f2174a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2175b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2176c;

    /* renamed from: d, reason: collision with root package name */
    public final long f2177d;
    public final String e;

    public sd(y7.g gVar, boolean z3, long j7, long j9, String str) {
        s8.j.f("region", gVar);
        this.f2174a = gVar;
        this.f2175b = z3;
        this.f2176c = j7;
        this.f2177d = j9;
        this.e = str;
    }

    public static sd a(sd sdVar, long j7, long j9, String str, int i10) {
        y7.g gVar = sdVar.f2174a;
        boolean z3 = sdVar.f2175b;
        if ((i10 & 4) != 0) {
            j7 = sdVar.f2176c;
        }
        long j10 = j7;
        if ((i10 & 8) != 0) {
            j9 = sdVar.f2177d;
        }
        long j11 = j9;
        if ((i10 & 16) != 0) {
            str = sdVar.e;
        }
        s8.j.f("region", gVar);
        return new sd(gVar, z3, j10, j11, str);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof sd) {
                sd sdVar = (sd) obj;
                if (!s8.j.b(this.f2174a, sdVar.f2174a) || this.f2175b != sdVar.f2175b || this.f2176c != sdVar.f2176c || this.f2177d != sdVar.f2177d || !s8.j.b(this.e, sdVar.e)) {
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
        int g5 = a1.a.g(this.f2177d, a1.a.g(this.f2176c, a1.a.f(this.f2174a.hashCode() * 31, 31, this.f2175b), 31), 31);
        String str = this.e;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return g5 + hashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Work(region=");
        sb2.append(this.f2174a);
        sb2.append(", photos=");
        sb2.append(this.f2175b);
        sb2.append(", done=");
        sb2.append(this.f2176c);
        sb2.append(", total=");
        sb2.append(this.f2177d);
        sb2.append(", error=");
        return a1.a.p(sb2, this.e, ")");
    }
}
