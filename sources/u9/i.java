package u9;

import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class i {

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f8873j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f8874k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f8875l = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f8876m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a, reason: collision with root package name */
    public final String f8877a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8878b;

    /* renamed from: c, reason: collision with root package name */
    public final long f8879c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8880d;
    public final String e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f8881f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8882g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f8883h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f8884i;

    public i(String str, String str2, long j7, String str3, String str4, boolean z3, boolean z10, boolean z11, boolean z12) {
        this.f8877a = str;
        this.f8878b = str2;
        this.f8879c = j7;
        this.f8880d = str3;
        this.e = str4;
        this.f8881f = z3;
        this.f8882g = z10;
        this.f8883h = z11;
        this.f8884i = z12;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (s8.j.b(iVar.f8877a, this.f8877a) && s8.j.b(iVar.f8878b, this.f8878b) && iVar.f8879c == this.f8879c && s8.j.b(iVar.f8880d, this.f8880d) && s8.j.b(iVar.e, this.e) && iVar.f8881f == this.f8881f && iVar.f8882g == this.f8882g && iVar.f8883h == this.f8883h && iVar.f8884i == this.f8884i) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8884i) + a1.a.f(a1.a.f(a1.a.f(a1.a.e(a1.a.e(a1.a.g(this.f8879c, a1.a.e(a1.a.e(527, 31, this.f8877a), 31, this.f8878b), 31), 31, this.f8880d), 31, this.e), 31, this.f8881f), 31, this.f8882g), 31, this.f8883h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f8877a);
        sb2.append('=');
        sb2.append(this.f8878b);
        if (this.f8883h) {
            long j7 = this.f8879c;
            if (j7 == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                String format = ((DateFormat) z9.c.f10718a.get()).format(new Date(j7));
                s8.j.e("STANDARD_DATE_FORMAT.get().format(this)", format);
                sb2.append(format);
            }
        }
        if (!this.f8884i) {
            sb2.append("; domain=");
            sb2.append(this.f8880d);
        }
        sb2.append("; path=");
        sb2.append(this.e);
        if (this.f8881f) {
            sb2.append("; secure");
        }
        if (this.f8882g) {
            sb2.append("; httponly");
        }
        String sb3 = sb2.toString();
        s8.j.e("toString()", sb3);
        return sb3;
    }
}
