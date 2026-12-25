package u9;

import java.util.regex.Pattern;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f8905c = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f8906d = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a, reason: collision with root package name */
    public final String f8907a;

    /* renamed from: b, reason: collision with root package name */
    public final String[] f8908b;

    public o(String str, String[] strArr) {
        this.f8907a = str;
        this.f8908b = strArr;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof o) && s8.j.b(((o) obj).f8907a, this.f8907a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8907a.hashCode();
    }

    public final String toString() {
        return this.f8907a;
    }
}
