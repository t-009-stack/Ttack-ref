package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ni {
    public static final mi Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final UUID f1955a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1956b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1957c;

    /* renamed from: d, reason: collision with root package name */
    public final y7.u f1958d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1959f;

    public /* synthetic */ ni(int i10, UUID uuid, String str, String str2, y7.u uVar, String str3, long j7) {
        if (14 != (i10 & 14)) {
            q9.q0.f(i10, 14, li.f1907a.d());
            throw null;
        }
        if ((i10 & 1) == 0) {
            uuid = UUID.randomUUID();
            s8.j.e("randomUUID(...)", uuid);
        }
        this.f1955a = uuid;
        this.f1956b = str;
        this.f1957c = str2;
        this.f1958d = uVar;
        if ((i10 & 16) == 0) {
            this.e = BuildConfig.FLAVOR;
        } else {
            this.e = str3;
        }
        if ((i10 & 32) == 0) {
            this.f1959f = System.currentTimeMillis();
        } else {
            this.f1959f = j7;
        }
    }

    public static ni a(ni niVar, String str, String str2, String str3, int i10) {
        UUID uuid = niVar.f1955a;
        if ((i10 & 2) != 0) {
            str = niVar.f1956b;
        }
        String str4 = str;
        if ((i10 & 4) != 0) {
            str2 = niVar.f1957c;
        }
        String str5 = str2;
        y7.u uVar = niVar.f1958d;
        if ((i10 & 16) != 0) {
            str3 = niVar.e;
        }
        String str6 = str3;
        long j7 = niVar.f1959f;
        niVar.getClass();
        s8.j.f("id", uuid);
        s8.j.f("name", str4);
        s8.j.f("symbol", str5);
        s8.j.f("point", uVar);
        s8.j.f("note", str6);
        return new ni(uuid, str4, str5, uVar, str6, j7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ni)) {
            return false;
        }
        ni niVar = (ni) obj;
        if (s8.j.b(this.f1955a, niVar.f1955a) && s8.j.b(this.f1956b, niVar.f1956b) && s8.j.b(this.f1957c, niVar.f1957c) && s8.j.b(this.f1958d, niVar.f1958d) && s8.j.b(this.e, niVar.e) && this.f1959f == niVar.f1959f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1959f) + a1.a.e((this.f1958d.hashCode() + a1.a.e(a1.a.e(this.f1955a.hashCode() * 31, 31, this.f1956b), 31, this.f1957c)) * 31, 31, this.e);
    }

    public final String toString() {
        return "Pin(id=" + this.f1955a + ", name=" + this.f1956b + ", symbol=" + this.f1957c + ", point=" + this.f1958d + ", note=" + this.e + ", date=" + this.f1959f + ")";
    }

    public ni(UUID uuid, String str, String str2, y7.u uVar, String str3, long j7) {
        s8.j.f("name", str);
        s8.j.f("point", uVar);
        this.f1955a = uuid;
        this.f1956b = str;
        this.f1957c = str2;
        this.f1958d = uVar;
        this.e = str3;
        this.f1959f = j7;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ ni(java.lang.String r9, y7.u r10) {
        /*
            r8 = this;
            java.util.UUID r1 = java.util.UUID.randomUUID()
            java.lang.String r0 = "randomUUID(...)"
            s8.j.e(r0, r1)
            java.lang.String r5 = ""
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.String r3 = "mappin"
            r0 = r8
            r2 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.ni.<init>(java.lang.String, y7.u):void");
    }
}
