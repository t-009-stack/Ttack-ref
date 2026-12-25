package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: d, reason: collision with root package name */
    public static final i f8574d = new i(f.f8569c, 17, 0);

    /* renamed from: a, reason: collision with root package name */
    public final float f8575a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8576b;

    /* renamed from: c, reason: collision with root package name */
    public final int f8577c;

    public i(float f10, int i10, int i11) {
        this.f8575a = f10;
        this.f8576b = i10;
        this.f8577c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        float f10 = iVar.f8575a;
        float f11 = f.f8568b;
        if (Float.compare(this.f8575a, f10) == 0 && this.f8576b == iVar.f8576b && this.f8577c == iVar.f8577c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        float f10 = f.f8568b;
        return Integer.hashCode(this.f8577c) + a1.a.c(this.f8576b, Float.hashCode(this.f8575a) * 31, 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("LineHeightStyle(alignment=");
        sb2.append((Object) f.b(this.f8575a));
        sb2.append(", trim=");
        String str2 = "Invalid";
        int i10 = this.f8576b;
        if (i10 == 1) {
            str = "LineHeightStyle.Trim.FirstLineTop";
        } else if (i10 == 16) {
            str = "LineHeightStyle.Trim.LastLineBottom";
        } else if (i10 == 17) {
            str = "LineHeightStyle.Trim.Both";
        } else if (i10 != 0) {
            str = "Invalid";
        } else {
            str = "LineHeightStyle.Trim.None";
        }
        sb2.append((Object) str);
        sb2.append(",mode=");
        int i11 = this.f8577c;
        if (i11 == 0) {
            str2 = "LineHeightStyle.Mode.Fixed";
        } else if (i11 == 1) {
            str2 = "LineHeightStyle.Mode.Minimum";
        } else if (i11 == 2) {
            str2 = "LineHeightStyle.Mode.Tight";
        }
        sb2.append((Object) str2);
        sb2.append(')');
        return sb2.toString();
    }
}
