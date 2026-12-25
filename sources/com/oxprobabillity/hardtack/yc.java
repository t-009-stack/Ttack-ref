package com.oxprobabillity.hardtack;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class yc {

    /* renamed from: a, reason: collision with root package name */
    public final String f2401a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2402b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2403c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f2404d;

    public yc(String str, String str2, String str3, ArrayList arrayList) {
        s8.j.f("title", str);
        this.f2401a = str;
        this.f2402b = str2;
        this.f2403c = str3;
        this.f2404d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof yc) {
                yc ycVar = (yc) obj;
                if (!s8.j.b(this.f2401a, ycVar.f2401a) || !this.f2402b.equals(ycVar.f2402b) || !this.f2403c.equals(ycVar.f2403c) || !this.f2404d.equals(ycVar.f2404d)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f2404d.hashCode() + a1.a.e(a1.a.e(this.f2401a.hashCode() * 31, 31, this.f2402b), 31, this.f2403c);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Item(title=", this.f2401a, ", note=", this.f2402b, ", author=");
        e.append(this.f2403c);
        e.append(", files=");
        e.append(this.f2404d);
        e.append(")");
        return e.toString();
    }
}
