package com.oxprobabillity.hardtack;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class qj {
    public static final pj Companion = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final uj f2074a;

    /* renamed from: b, reason: collision with root package name */
    public final uj f2075b;

    public /* synthetic */ qj(int i10, uj ujVar, uj ujVar2) {
        if ((i10 & 1) == 0) {
            this.f2074a = null;
        } else {
            this.f2074a = ujVar;
        }
        if ((i10 & 2) == 0) {
            this.f2075b = null;
        } else {
            this.f2075b = ujVar2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qj)) {
            return false;
        }
        qj qjVar = (qj) obj;
        if (s8.j.b(this.f2074a, qjVar.f2074a) && s8.j.b(this.f2075b, qjVar.f2075b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        uj ujVar = this.f2074a;
        if (ujVar == null) {
            hashCode = 0;
        } else {
            hashCode = ujVar.hashCode();
        }
        int i11 = hashCode * 31;
        uj ujVar2 = this.f2075b;
        if (ujVar2 != null) {
            i10 = ujVar2.hashCode();
        }
        return i11 + i10;
    }

    public final String toString() {
        return "ReleaseFeed(direct=" + this.f2074a + ", play=" + this.f2075b + ")";
    }
}
