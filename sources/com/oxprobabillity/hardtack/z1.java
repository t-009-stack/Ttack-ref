package com.oxprobabillity.hardtack;

import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z1 {
    public static final x1 Companion = new Object();

    /* renamed from: i, reason: collision with root package name */
    public static final c8.g[] f2416i = {null, null, null, null, null, null, z.c.H(c8.h.P, new b1.v1(18)), null};

    /* renamed from: a, reason: collision with root package name */
    public final UUID f2417a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2418b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2419c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2420d;
    public final a8.s0 e;

    /* renamed from: f, reason: collision with root package name */
    public final long f2421f;

    /* renamed from: g, reason: collision with root package name */
    public final y1 f2422g;

    /* renamed from: h, reason: collision with root package name */
    public final long f2423h;

    public /* synthetic */ z1(int i10, UUID uuid, String str, String str2, String str3, a8.s0 s0Var, long j7, y1 y1Var, long j9) {
        if (41 != (i10 & 41)) {
            q9.q0.f(i10, 41, w1.f2322a.d());
            throw null;
        }
        this.f2417a = uuid;
        if ((i10 & 2) == 0) {
            this.f2418b = null;
        } else {
            this.f2418b = str;
        }
        if ((i10 & 4) == 0) {
            this.f2419c = null;
        } else {
            this.f2419c = str2;
        }
        this.f2420d = str3;
        if ((i10 & 16) == 0) {
            this.e = null;
        } else {
            this.e = s0Var;
        }
        this.f2421f = j7;
        if ((i10 & 64) == 0) {
            this.f2422g = y1.P;
        } else {
            this.f2422g = y1Var;
        }
        if ((i10 & 128) == 0) {
            this.f2423h = System.currentTimeMillis();
        } else {
            this.f2423h = j9;
        }
    }

    public static z1 a(z1 z1Var, y1 y1Var, long j7, int i10) {
        UUID uuid = z1Var.f2417a;
        String str = z1Var.f2418b;
        String str2 = z1Var.f2419c;
        String str3 = z1Var.f2420d;
        a8.s0 s0Var = z1Var.e;
        long j9 = z1Var.f2421f;
        if ((i10 & 64) != 0) {
            y1Var = z1Var.f2422g;
        }
        y1 y1Var2 = y1Var;
        if ((i10 & 128) != 0) {
            j7 = z1Var.f2423h;
        }
        s8.j.f("id", uuid);
        s8.j.f("text", str3);
        s8.j.f("state", y1Var2);
        return new z1(uuid, str, str2, str3, s0Var, j9, y1Var2, j7);
    }

    public final boolean b() {
        if (this.f2418b == null) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        if (s8.j.b(this.f2417a, z1Var.f2417a) && s8.j.b(this.f2418b, z1Var.f2418b) && s8.j.b(this.f2419c, z1Var.f2419c) && s8.j.b(this.f2420d, z1Var.f2420d) && s8.j.b(this.e, z1Var.e) && this.f2421f == z1Var.f2421f && this.f2422g == z1Var.f2422g && this.f2423h == z1Var.f2423h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.f2417a.hashCode() * 31;
        int i10 = 0;
        String str = this.f2418b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        String str2 = this.f2419c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int e = a1.a.e((i11 + hashCode2) * 31, 31, this.f2420d);
        a8.s0 s0Var = this.e;
        if (s0Var != null) {
            i10 = s0Var.hashCode();
        }
        return Long.hashCode(this.f2423h) + ((this.f2422g.hashCode() + a1.a.g(this.f2421f, (e + i10) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Message(id=");
        sb2.append(this.f2417a);
        sb2.append(", from=");
        sb2.append(this.f2418b);
        sb2.append(", name=");
        a1.a.x(sb2, this.f2419c, ", text=", this.f2420d, ", place=");
        sb2.append(this.e);
        sb2.append(", time=");
        sb2.append(this.f2421f);
        sb2.append(", state=");
        sb2.append(this.f2422g);
        sb2.append(", tried=");
        sb2.append(this.f2423h);
        sb2.append(")");
        return sb2.toString();
    }

    public z1(UUID uuid, String str, String str2, String str3, a8.s0 s0Var, long j7, y1 y1Var, long j9) {
        s8.j.f("id", uuid);
        s8.j.f("text", str3);
        s8.j.f("state", y1Var);
        this.f2417a = uuid;
        this.f2418b = str;
        this.f2419c = str2;
        this.f2420d = str3;
        this.e = s0Var;
        this.f2421f = j7;
        this.f2422g = y1Var;
        this.f2423h = j9;
    }
}
