package com.oxprobabillity.hardtack;

import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class ii {
    public static final hi Companion = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static final c8.g[] f1788d;

    /* renamed from: a, reason: collision with root package name */
    public final String f1789a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f1790b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f1791c;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, com.oxprobabillity.hardtack.hi] */
    static {
        c8.h hVar = c8.h.P;
        f1788d = new c8.g[]{null, z.c.H(hVar, new pe(25)), z.c.H(hVar, new pe(26))};
    }

    public /* synthetic */ ii(int i10, String str, Map map, Map map2) {
        if (3 == (i10 & 3)) {
            this.f1789a = str;
            this.f1790b = map;
            if ((i10 & 4) == 0) {
                this.f1791c = null;
                return;
            } else {
                this.f1791c = map2;
                return;
            }
        }
        q9.q0.f(i10, 3, gi.f1674a.d());
        throw null;
    }

    public final String a() {
        List list = jb.f1817a;
        if (!jb.f().f1657a.equals("en")) {
            String str = jb.f().f1657a;
            Map map = this.f1790b;
            String str2 = (String) map.get(str);
            if (str2 != null || (str2 = (String) map.get(a9.n.x0(2, jb.f().f1657a))) != null) {
                return str2;
            }
        }
        return this.f1789a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ii)) {
            return false;
        }
        ii iiVar = (ii) obj;
        if (s8.j.b(this.f1789a, iiVar.f1789a) && s8.j.b(this.f1790b, iiVar.f1790b) && s8.j.b(this.f1791c, iiVar.f1791c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f1790b.hashCode() + (this.f1789a.hashCode() * 31)) * 31;
        Map map = this.f1791c;
        if (map == null) {
            hashCode = 0;
        } else {
            hashCode = map.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "Phrase(en=" + this.f1789a + ", tr=" + this.f1790b + ", say=" + this.f1791c + ")";
    }
}
