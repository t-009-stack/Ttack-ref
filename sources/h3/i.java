package h3;

import f3.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i extends f {

    /* renamed from: a, reason: collision with root package name */
    public final float f4496a;

    /* renamed from: b, reason: collision with root package name */
    public final float f4497b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4498c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4499d;
    public final j e;

    public i(float f10, float f11, int i10, int i11, j jVar, int i12) {
        f11 = (i12 & 2) != 0 ? 4.0f : f11;
        i10 = (i12 & 4) != 0 ? 0 : i10;
        i11 = (i12 & 8) != 0 ? 0 : i11;
        jVar = (i12 & 16) != 0 ? null : jVar;
        this.f4496a = f10;
        this.f4497b = f11;
        this.f4498c = i10;
        this.f4499d = i11;
        this.e = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f4496a == iVar.f4496a && this.f4497b == iVar.f4497b && this.f4498c == iVar.f4498c && this.f4499d == iVar.f4499d && s8.j.b(this.e, iVar.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int c10 = a1.a.c(this.f4499d, a1.a.c(this.f4498c, a1.a.b(this.f4497b, Float.hashCode(this.f4496a) * 31, 31), 31), 31);
        j jVar = this.e;
        if (jVar != null) {
            i10 = jVar.hashCode();
        } else {
            i10 = 0;
        }
        return c10 + i10;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("Stroke(width=");
        sb2.append(this.f4496a);
        sb2.append(", miter=");
        sb2.append(this.f4497b);
        sb2.append(", cap=");
        String str2 = "Unknown";
        int i10 = this.f4498c;
        if (i10 == 0) {
            str = "Butt";
        } else if (i10 == 1) {
            str = "Round";
        } else if (i10 != 2) {
            str = "Unknown";
        } else {
            str = "Square";
        }
        sb2.append((Object) str);
        sb2.append(", join=");
        int i11 = this.f4499d;
        if (i11 == 0) {
            str2 = "Miter";
        } else if (i11 == 1) {
            str2 = "Round";
        } else if (i11 == 2) {
            str2 = "Bevel";
        }
        sb2.append((Object) str2);
        sb2.append(", pathEffect=");
        sb2.append(this.e);
        sb2.append(')');
        return sb2.toString();
    }
}
