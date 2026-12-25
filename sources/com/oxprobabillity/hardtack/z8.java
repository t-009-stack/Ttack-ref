package com.oxprobabillity.hardtack;

import com.github.luben.zstd.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z8 {
    public static final s8 Companion = new Object();

    /* renamed from: i, reason: collision with root package name */
    public static final c8.g[] f2428i;

    /* renamed from: a, reason: collision with root package name */
    public final String f2429a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2430b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2431c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2432d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2433f;

    /* renamed from: g, reason: collision with root package name */
    public final List f2434g;

    /* renamed from: h, reason: collision with root package name */
    public final List f2435h;

    /* JADX WARN: Type inference failed for: r0v0, types: [com.oxprobabillity.hardtack.s8, java.lang.Object] */
    static {
        c8.h hVar = c8.h.P;
        f2428i = new c8.g[]{null, null, null, null, null, null, z.c.H(hVar, new i3(24)), z.c.H(hVar, new i3(25))};
    }

    public z8(int i10, String str, String str2, String str3, String str4, String str5, String str6, List list, List list2) {
        if ((i10 & 1) == 0) {
            this.f2429a = BuildConfig.FLAVOR;
        } else {
            this.f2429a = str;
        }
        if ((i10 & 2) == 0) {
            this.f2430b = BuildConfig.FLAVOR;
        } else {
            this.f2430b = str2;
        }
        if ((i10 & 4) == 0) {
            this.f2431c = BuildConfig.FLAVOR;
        } else {
            this.f2431c = str3;
        }
        if ((i10 & 8) == 0) {
            this.f2432d = BuildConfig.FLAVOR;
        } else {
            this.f2432d = str4;
        }
        if ((i10 & 16) == 0) {
            this.e = BuildConfig.FLAVOR;
        } else {
            this.e = str5;
        }
        if ((i10 & 32) == 0) {
            this.f2433f = BuildConfig.FLAVOR;
        } else {
            this.f2433f = str6;
        }
        this.f2434g = (i10 & 64) == 0 ? d8.v.P : list;
        if ((i10 & 128) != 0) {
            this.f2435h = list2;
            return;
        }
        List K = z.c.K("Water for two weeks: 4 liters (1 gallon) per person per day", "Food that needs no cooking", "Torch, spare batteries, power bank", "First-aid kit and a month of medicines", "Copies of passports and insurance, on paper", "Cash in small notes", "Radio with batteries or a crank", "Everyone knows both meeting places", "Everyone knows how to shut off gas, water and power", "A plan for pets", "Phone numbers written on paper", "Practised leaving home in ten minutes");
        ArrayList arrayList = new ArrayList(d8.p.T(K, 10));
        Iterator it = K.iterator();
        while (it.hasNext()) {
            arrayList.add(new y8((String) it.next(), false));
        }
        this.f2435h = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v9, types: [java.util.List] */
    public static z8 a(z8 z8Var, String str, String str2, String str3, String str4, String str5, String str6, ArrayList arrayList, ArrayList arrayList2, int i10) {
        ArrayList arrayList3;
        ArrayList arrayList4;
        if ((i10 & 1) != 0) {
            str = z8Var.f2429a;
        }
        String str7 = str;
        if ((i10 & 2) != 0) {
            str2 = z8Var.f2430b;
        }
        String str8 = str2;
        if ((i10 & 4) != 0) {
            str3 = z8Var.f2431c;
        }
        String str9 = str3;
        if ((i10 & 8) != 0) {
            str4 = z8Var.f2432d;
        }
        String str10 = str4;
        if ((i10 & 16) != 0) {
            str5 = z8Var.e;
        }
        String str11 = str5;
        if ((i10 & 32) != 0) {
            str6 = z8Var.f2433f;
        }
        String str12 = str6;
        if ((i10 & 64) != 0) {
            arrayList3 = z8Var.f2434g;
        } else {
            arrayList3 = arrayList;
        }
        if ((i10 & 128) != 0) {
            arrayList4 = z8Var.f2435h;
        } else {
            arrayList4 = arrayList2;
        }
        z8Var.getClass();
        s8.j.f("near", str7);
        s8.j.f("far", str8);
        s8.j.f("outside", str9);
        s8.j.f("outsidePhone", str10);
        s8.j.f("channel", str11);
        s8.j.f("notes", str12);
        s8.j.f("people", arrayList3);
        s8.j.f("tasks", arrayList4);
        return new z8(str7, str8, str9, str10, str11, str12, arrayList3, arrayList4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z8)) {
            return false;
        }
        z8 z8Var = (z8) obj;
        if (s8.j.b(this.f2429a, z8Var.f2429a) && s8.j.b(this.f2430b, z8Var.f2430b) && s8.j.b(this.f2431c, z8Var.f2431c) && s8.j.b(this.f2432d, z8Var.f2432d) && s8.j.b(this.e, z8Var.e) && s8.j.b(this.f2433f, z8Var.f2433f) && s8.j.b(this.f2434g, z8Var.f2434g) && s8.j.b(this.f2435h, z8Var.f2435h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2435h.hashCode() + ((this.f2434g.hashCode() + a1.a.e(a1.a.e(a1.a.e(a1.a.e(a1.a.e(this.f2429a.hashCode() * 31, 31, this.f2430b), 31, this.f2431c), 31, this.f2432d), 31, this.e), 31, this.f2433f)) * 31);
    }

    public final String toString() {
        StringBuilder e = s.y.e("FamilyPlan(near=", this.f2429a, ", far=", this.f2430b, ", outside=");
        a1.a.x(e, this.f2431c, ", outsidePhone=", this.f2432d, ", channel=");
        a1.a.x(e, this.e, ", notes=", this.f2433f, ", people=");
        e.append(this.f2434g);
        e.append(", tasks=");
        e.append(this.f2435h);
        e.append(")");
        return e.toString();
    }

    public z8(String str, String str2, String str3, String str4, String str5, String str6, List list, List list2) {
        s8.j.f("people", list);
        this.f2429a = str;
        this.f2430b = str2;
        this.f2431c = str3;
        this.f2432d = str4;
        this.e = str5;
        this.f2433f = str6;
        this.f2434g = list;
        this.f2435h = list2;
    }
}
