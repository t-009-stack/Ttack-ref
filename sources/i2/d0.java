package i2;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f4570a;

    /* renamed from: b, reason: collision with root package name */
    public final char f4571b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4572c;

    public d0(String str, char c10) {
        this.f4570a = str;
        this.f4571b = c10;
        this.f4572c = a9.u.P(str, String.valueOf(c10), BuildConfig.FLAVOR);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        if (s8.j.b(this.f4570a, d0Var.f4570a) && this.f4571b == d0Var.f4571b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Character.hashCode(this.f4571b) + (this.f4570a.hashCode() * 31);
    }

    public final String toString() {
        return "DateInputFormat(patternWithDelimiters=" + this.f4570a + ", delimiter=" + this.f4571b + ')';
    }
}
