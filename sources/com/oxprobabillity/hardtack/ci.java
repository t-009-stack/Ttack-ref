package com.oxprobabillity.hardtack;

import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ci {
    public static final bi Companion = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final c8.g[] f1534d = {null, null, z.c.H(c8.h.P, new pe(24))};

    /* renamed from: a, reason: collision with root package name */
    public final String f1535a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1536b;

    /* renamed from: c, reason: collision with root package name */
    public final List f1537c;

    public /* synthetic */ ci(int i10, String str, String str2, List list) {
        if (7 == (i10 & 7)) {
            this.f1535a = str;
            this.f1536b = str2;
            this.f1537c = list;
            return;
        }
        q9.q0.f(i10, 7, ai.f1452a.d());
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci)) {
            return false;
        }
        ci ciVar = (ci) obj;
        if (s8.j.b(this.f1535a, ciVar.f1535a) && s8.j.b(this.f1536b, ciVar.f1536b) && s8.j.b(this.f1537c, ciVar.f1537c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1537c.hashCode() + a1.a.e(this.f1535a.hashCode() * 31, 31, this.f1536b);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Group(title=", this.f1535a, ", symbol=", this.f1536b, ", phrases=");
        e.append(this.f1537c);
        e.append(")");
        return e.toString();
    }
}
