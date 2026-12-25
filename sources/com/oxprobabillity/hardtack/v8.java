package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v8 {
    public static final u8 Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final UUID f2299a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2300b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2301c;

    public /* synthetic */ v8(int i10, UUID uuid, String str, String str2) {
        if ((i10 & 1) == 0) {
            uuid = UUID.randomUUID();
            s8.j.e("randomUUID(...)", uuid);
        }
        this.f2299a = uuid;
        if ((i10 & 2) == 0) {
            this.f2300b = BuildConfig.FLAVOR;
        } else {
            this.f2300b = str;
        }
        if ((i10 & 4) == 0) {
            this.f2301c = BuildConfig.FLAVOR;
        } else {
            this.f2301c = str2;
        }
    }

    public static v8 a(v8 v8Var, String str, String str2, int i10) {
        UUID uuid = v8Var.f2299a;
        if ((i10 & 2) != 0) {
            str = v8Var.f2300b;
        }
        if ((i10 & 4) != 0) {
            str2 = v8Var.f2301c;
        }
        s8.j.f("id", uuid);
        s8.j.f("name", str);
        s8.j.f("phone", str2);
        return new v8(uuid, str, str2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v8)) {
            return false;
        }
        v8 v8Var = (v8) obj;
        if (s8.j.b(this.f2299a, v8Var.f2299a) && s8.j.b(this.f2300b, v8Var.f2300b) && s8.j.b(this.f2301c, v8Var.f2301c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2301c.hashCode() + a1.a.e(this.f2299a.hashCode() * 31, 31, this.f2300b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Person(id=");
        sb2.append(this.f2299a);
        sb2.append(", name=");
        sb2.append(this.f2300b);
        sb2.append(", phone=");
        return a1.a.p(sb2, this.f2301c, ")");
    }

    public v8(UUID uuid, String str, String str2) {
        this.f2299a = uuid;
        this.f2300b = str;
        this.f2301c = str2;
    }
}
