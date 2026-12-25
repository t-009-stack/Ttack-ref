package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class qf {

    /* renamed from: a, reason: collision with root package name */
    public final String f2063a;

    /* renamed from: b, reason: collision with root package name */
    public final long f2064b;

    /* renamed from: c, reason: collision with root package name */
    public final long f2065c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2066d;

    public qf(String str, long j7, long j9, String str2) {
        s8.j.f("to", str);
        this.f2063a = str;
        this.f2064b = j7;
        this.f2065c = j9;
        this.f2066d = str2;
    }

    public static qf a(qf qfVar, long j7, String str, int i10) {
        String str2 = qfVar.f2063a;
        if ((i10 & 2) != 0) {
            j7 = qfVar.f2064b;
        }
        long j9 = j7;
        long j10 = qfVar.f2065c;
        if ((i10 & 8) != 0) {
            str = qfVar.f2066d;
        }
        s8.j.f("to", str2);
        return new qf(str2, j9, j10, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qf)) {
            return false;
        }
        qf qfVar = (qf) obj;
        if (s8.j.b(this.f2063a, qfVar.f2063a) && this.f2064b == qfVar.f2064b && this.f2065c == qfVar.f2065c && s8.j.b(this.f2066d, qfVar.f2066d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int g5 = a1.a.g(this.f2065c, a1.a.g(this.f2064b, this.f2063a.hashCode() * 31, 31), 31);
        String str = this.f2066d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return g5 + hashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Work(to=");
        sb2.append(this.f2063a);
        sb2.append(", done=");
        sb2.append(this.f2064b);
        sb2.append(", total=");
        sb2.append(this.f2065c);
        sb2.append(", error=");
        return a1.a.p(sb2, this.f2066d, ")");
    }
}
