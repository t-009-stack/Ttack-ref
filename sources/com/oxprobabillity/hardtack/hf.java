package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class hf {
    public static final gf Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final UUID f1728a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1729b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1730c;

    /* renamed from: d, reason: collision with root package name */
    public final String f1731d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f1732f;

    /* renamed from: g, reason: collision with root package name */
    public final String f1733g;

    /* renamed from: h, reason: collision with root package name */
    public final String f1734h;

    /* renamed from: i, reason: collision with root package name */
    public final String f1735i;

    /* renamed from: j, reason: collision with root package name */
    public final String f1736j;

    public /* synthetic */ hf(int i10, UUID uuid, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        if ((i10 & 1) == 0) {
            uuid = UUID.randomUUID();
            s8.j.e("randomUUID(...)", uuid);
        }
        this.f1728a = uuid;
        if ((i10 & 2) == 0) {
            this.f1729b = BuildConfig.FLAVOR;
        } else {
            this.f1729b = str;
        }
        if ((i10 & 4) == 0) {
            this.f1730c = BuildConfig.FLAVOR;
        } else {
            this.f1730c = str2;
        }
        if ((i10 & 8) == 0) {
            this.f1731d = BuildConfig.FLAVOR;
        } else {
            this.f1731d = str3;
        }
        if ((i10 & 16) == 0) {
            this.e = BuildConfig.FLAVOR;
        } else {
            this.e = str4;
        }
        if ((i10 & 32) == 0) {
            this.f1732f = BuildConfig.FLAVOR;
        } else {
            this.f1732f = str5;
        }
        if ((i10 & 64) == 0) {
            this.f1733g = BuildConfig.FLAVOR;
        } else {
            this.f1733g = str6;
        }
        if ((i10 & 128) == 0) {
            this.f1734h = BuildConfig.FLAVOR;
        } else {
            this.f1734h = str7;
        }
        if ((i10 & 256) == 0) {
            this.f1735i = BuildConfig.FLAVOR;
        } else {
            this.f1735i = str8;
        }
        if ((i10 & 512) == 0) {
            this.f1736j = BuildConfig.FLAVOR;
        } else {
            this.f1736j = str9;
        }
    }

    public static hf a(hf hfVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10) {
        String str10 = str;
        UUID uuid = hfVar.f1728a;
        if ((i10 & 2) != 0) {
            str10 = hfVar.f1729b;
        }
        if ((i10 & 4) != 0) {
            str2 = hfVar.f1730c;
        }
        if ((i10 & 8) != 0) {
            str3 = hfVar.f1731d;
        }
        if ((i10 & 16) != 0) {
            str4 = hfVar.e;
        }
        if ((i10 & 32) != 0) {
            str5 = hfVar.f1732f;
        }
        if ((i10 & 64) != 0) {
            str6 = hfVar.f1733g;
        }
        if ((i10 & 128) != 0) {
            str7 = hfVar.f1734h;
        }
        if ((i10 & 256) != 0) {
            str8 = hfVar.f1735i;
        }
        if ((i10 & 512) != 0) {
            str9 = hfVar.f1736j;
        }
        String str11 = str9;
        hfVar.getClass();
        s8.j.f("id", uuid);
        s8.j.f("name", str10);
        s8.j.f("born", str2);
        s8.j.f("blood", str3);
        s8.j.f("allergies", str4);
        s8.j.f("conditions", str5);
        s8.j.f("medicines", str6);
        s8.j.f("contact", str7);
        s8.j.f("contactPhone", str8);
        s8.j.f("notes", str11);
        String str12 = str8;
        String str13 = str7;
        String str14 = str6;
        String str15 = str5;
        String str16 = str4;
        String str17 = str3;
        return new hf(uuid, str10, str2, str17, str16, str15, str14, str13, str12, str11);
    }

    public final ArrayList b() {
        c8.j jVar = new c8.j(e9.F1("Born", new Object[0], null, null, 28), this.f1730c);
        c8.j jVar2 = new c8.j(e9.F1("Blood", new Object[0], null, null, 28), this.f1731d);
        c8.j jVar3 = new c8.j(e9.F1("Allergies", new Object[0], null, null, 28), this.e);
        c8.j jVar4 = new c8.j(e9.F1("Conditions", new Object[0], null, null, 28), this.f1732f);
        c8.j jVar5 = new c8.j(e9.F1("Medicines", new Object[0], null, null, 28), this.f1733g);
        String F1 = e9.F1("Contact", new Object[0], null, null, 28);
        List K = z.c.K(this.f1734h, this.f1735i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : K) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        List K2 = z.c.K(jVar, jVar2, jVar3, jVar4, jVar5, new c8.j(F1, d8.o.n0(arrayList, ", ", null, null, null, 62)), new c8.j(e9.F1("Notes", new Object[0], null, null, 28), this.f1736j));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : K2) {
            if (((CharSequence) ((c8.j) obj2).Q).length() > 0) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    public final boolean c() {
        return equals(new hf(this.f1728a, 1022));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf)) {
            return false;
        }
        hf hfVar = (hf) obj;
        if (s8.j.b(this.f1728a, hfVar.f1728a) && s8.j.b(this.f1729b, hfVar.f1729b) && s8.j.b(this.f1730c, hfVar.f1730c) && s8.j.b(this.f1731d, hfVar.f1731d) && s8.j.b(this.e, hfVar.e) && s8.j.b(this.f1732f, hfVar.f1732f) && s8.j.b(this.f1733g, hfVar.f1733g) && s8.j.b(this.f1734h, hfVar.f1734h) && s8.j.b(this.f1735i, hfVar.f1735i) && s8.j.b(this.f1736j, hfVar.f1736j)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1736j.hashCode() + a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(this.f1728a.hashCode() * 31, 31, this.f1729b), 31, this.f1730c), 31, this.f1731d), 31, this.e), 31, this.f1732f), 31, this.f1733g), 31, this.f1734h), 31, this.f1735i);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MedicalCard(id=");
        sb2.append(this.f1728a);
        sb2.append(", name=");
        sb2.append(this.f1729b);
        sb2.append(", born=");
        a1.a.x(sb2, this.f1730c, ", blood=", this.f1731d, ", allergies=");
        a1.a.x(sb2, this.e, ", conditions=", this.f1732f, ", medicines=");
        a1.a.x(sb2, this.f1733g, ", contact=", this.f1734h, ", contactPhone=");
        sb2.append(this.f1735i);
        sb2.append(", notes=");
        sb2.append(this.f1736j);
        sb2.append(")");
        return sb2.toString();
    }

    public hf(UUID uuid, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        s8.j.f("id", uuid);
        this.f1728a = uuid;
        this.f1729b = str;
        this.f1730c = str2;
        this.f1731d = str3;
        this.e = str4;
        this.f1732f = str5;
        this.f1733g = str6;
        this.f1734h = str7;
        this.f1735i = str8;
        this.f1736j = str9;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ hf(java.util.UUID r12, int r13) {
        /*
            r11 = this;
            r13 = r13 & 1
            if (r13 == 0) goto Ld
            java.util.UUID r12 = java.util.UUID.randomUUID()
            java.lang.String r13 = "randomUUID(...)"
            s8.j.e(r13, r12)
        Ld:
            r1 = r12
            java.lang.String r2 = ""
            r3 = r2
            r4 = r2
            r5 = r2
            r6 = r2
            r7 = r2
            r8 = r2
            r9 = r2
            r10 = r2
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oxprobabillity.hardtack.hf.<init>(java.util.UUID, int):void");
    }
}
