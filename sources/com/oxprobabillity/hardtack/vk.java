package com.oxprobabillity.hardtack;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class vk {

    /* renamed from: a, reason: collision with root package name */
    public final String f2310a;

    /* renamed from: b, reason: collision with root package name */
    public final String f2311b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2312c;

    /* renamed from: d, reason: collision with root package name */
    public final List f2313d;

    public vk(String str, String str2, String str3, List list) {
        this.f2310a = str;
        this.f2311b = str2;
        this.f2312c = str3;
        this.f2313d = list;
    }

    public final c8.j a(String str) {
        s8.j.f("language", str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.f2313d) {
            if (!((ki) obj).a(str).isEmpty()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj2 = arrayList.get(i10);
            i10++;
            if (((ki) obj2).b(str)) {
                arrayList2.add(obj2);
            }
        }
        List u02 = d8.o.u0(arrayList, d8.o.K0(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : u02) {
            if (((ki) obj3).b("eng")) {
                arrayList3.add(obj3);
            }
        }
        return new c8.j(arrayList2, arrayList3);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0006. Please report as an issue. */
    public final h1 b() {
        String str = this.f2310a;
        switch (str.hashCode()) {
            case -1221262756:
                if (!str.equals("health")) {
                    return null;
                }
                return h1.T;
            case -934535283:
                if (!str.equals("repair")) {
                    return null;
                }
                return h1.U;
            case 1190983397:
                if (!str.equals("essentials")) {
                    return null;
                }
                return h1.U;
            case 2136674248:
                if (!str.equals("homestead")) {
                    return null;
                }
                return h1.U;
            default:
                return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk)) {
            return false;
        }
        vk vkVar = (vk) obj;
        if (s8.j.b(this.f2310a, vkVar.f2310a) && s8.j.b(this.f2311b, vkVar.f2311b) && s8.j.b(this.f2312c, vkVar.f2312c) && s8.j.b(this.f2313d, vkVar.f2313d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f2313d.hashCode() + a1.a.e(a1.a.e(this.f2310a.hashCode() * 31, 31, this.f2311b), 31, this.f2312c);
    }

    public final String toString() {
        StringBuilder e = s.y.e("Shelf(id=", this.f2310a, ", titleKey=", this.f2311b, ", symbol=");
        e.append(this.f2312c);
        e.append(", picks=");
        e.append(this.f2313d);
        e.append(")");
        return e.toString();
    }
}
