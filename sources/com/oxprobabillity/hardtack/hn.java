package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class hn {
    public static final fn Companion = new Object();

    /* renamed from: g, reason: collision with root package name */
    public static final c8.g[] f1764g = {null, null, z.c.H(c8.h.P, new cn(3)), null, null, null};

    /* renamed from: a, reason: collision with root package name */
    public final UUID f1765a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1766b;

    /* renamed from: c, reason: collision with root package name */
    public final gn f1767c;

    /* renamed from: d, reason: collision with root package name */
    public final double f1768d;
    public final double e;

    /* renamed from: f, reason: collision with root package name */
    public final Long f1769f;

    public /* synthetic */ hn(int i10, UUID uuid, String str, gn gnVar, double d10, double d11, Long l10) {
        if ((i10 & 1) == 0) {
            uuid = UUID.randomUUID();
            s8.j.e("randomUUID(...)", uuid);
        }
        this.f1765a = uuid;
        if ((i10 & 2) == 0) {
            this.f1766b = BuildConfig.FLAVOR;
        } else {
            this.f1766b = str;
        }
        if ((i10 & 4) == 0) {
            this.f1767c = gn.S;
        } else {
            this.f1767c = gnVar;
        }
        if ((i10 & 8) == 0) {
            this.f1768d = 1.0d;
        } else {
            this.f1768d = d10;
        }
        if ((i10 & 16) == 0) {
            this.e = 0.0d;
        } else {
            this.e = d11;
        }
        if ((i10 & 32) == 0) {
            this.f1769f = null;
        } else {
            this.f1769f = l10;
        }
    }

    public static hn a(hn hnVar, String str, gn gnVar, double d10, double d11, Long l10, int i10) {
        String str2 = str;
        UUID uuid = hnVar.f1765a;
        if ((i10 & 2) != 0) {
            str2 = hnVar.f1766b;
        }
        if ((i10 & 4) != 0) {
            gnVar = hnVar.f1767c;
        }
        if ((i10 & 8) != 0) {
            d10 = hnVar.f1768d;
        }
        if ((i10 & 16) != 0) {
            d11 = hnVar.e;
        }
        if ((i10 & 32) != 0) {
            l10 = hnVar.f1769f;
        }
        hnVar.getClass();
        s8.j.f("id", uuid);
        s8.j.f("name", str2);
        s8.j.f("kind", gnVar);
        double d12 = d10;
        gn gnVar2 = gnVar;
        return new hn(uuid, str2, gnVar2, d12, d11, l10);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hn)) {
            return false;
        }
        hn hnVar = (hn) obj;
        if (s8.j.b(this.f1765a, hnVar.f1765a) && s8.j.b(this.f1766b, hnVar.f1766b) && this.f1767c == hnVar.f1767c && Double.compare(this.f1768d, hnVar.f1768d) == 0 && Double.compare(this.e, hnVar.e) == 0 && s8.j.b(this.f1769f, hnVar.f1769f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (Double.hashCode(this.e) + ((Double.hashCode(this.f1768d) + ((this.f1767c.hashCode() + a1.a.e(this.f1765a.hashCode() * 31, 31, this.f1766b)) * 31)) * 31)) * 31;
        Long l10 = this.f1769f;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Supply(id=" + this.f1765a + ", name=" + this.f1766b + ", kind=" + this.f1767c + ", quantity=" + this.f1768d + ", each=" + this.e + ", expires=" + this.f1769f + ")";
    }

    public hn(UUID uuid, String str, gn gnVar, double d10, double d11, Long l10) {
        s8.j.f("kind", gnVar);
        this.f1765a = uuid;
        this.f1766b = str;
        this.f1767c = gnVar;
        this.f1768d = d10;
        this.e = d11;
        this.f1769f = l10;
    }
}
