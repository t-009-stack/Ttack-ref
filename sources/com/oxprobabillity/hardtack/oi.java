package com.oxprobabillity.hardtack;

import java.io.File;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class oi {

    /* renamed from: a, reason: collision with root package name */
    public final String f2010a;

    /* renamed from: b, reason: collision with root package name */
    public final File f2011b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2012c;

    /* renamed from: d, reason: collision with root package name */
    public final long f2013d;

    public oi(long j7, File file, String str, String str2) {
        s8.j.f("root", file);
        this.f2010a = str;
        this.f2011b = file;
        this.f2012c = str2;
        this.f2013d = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oi)) {
            return false;
        }
        oi oiVar = (oi) obj;
        if (s8.j.b(this.f2010a, oiVar.f2010a) && s8.j.b(this.f2011b, oiVar.f2011b) && s8.j.b(this.f2012c, oiVar.f2012c) && this.f2013d == oiVar.f2013d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2013d) + a1.a.e((this.f2011b.hashCode() + (this.f2010a.hashCode() * 31)) * 31, 31, this.f2012c);
    }

    public final String toString() {
        return "Card(id=" + this.f2010a + ", root=" + this.f2011b + ", name=" + this.f2012c + ", limit=" + this.f2013d + ")";
    }
}
