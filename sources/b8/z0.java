package b8;

import java.util.Arrays;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f1054a;

    /* renamed from: b, reason: collision with root package name */
    public final String f1055b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1056c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f1057d;

    public z0(String str, String str2, String str3, byte[] bArr) {
        s8.j.f("path", str);
        this.f1054a = str;
        this.f1055b = str2;
        this.f1056c = str3;
        this.f1057d = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z0) {
            z0 z0Var = (z0) obj;
            if (s8.j.b(this.f1054a, z0Var.f1054a) && s8.j.b(this.f1055b, z0Var.f1055b) && s8.j.b(this.f1056c, z0Var.f1056c) && Arrays.equals(this.f1057d, z0Var.f1057d)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f1057d) + (this.f1054a.hashCode() * 31);
    }

    public final String toString() {
        String arrays = Arrays.toString(this.f1057d);
        StringBuilder e = s.y.e("ZimContent(path=", this.f1054a, ", title=", this.f1055b, ", mimeType=");
        e.append(this.f1056c);
        e.append(", data=");
        e.append(arrays);
        e.append(")");
        return e.toString();
    }
}
