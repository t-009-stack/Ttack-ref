package h2;

import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f4163a = new LinkedHashMap();

    public final String a(Long l10, Locale locale, boolean z3) {
        String str;
        if (l10 == null) {
            return null;
        }
        long longValue = l10.longValue();
        if (z3) {
            str = "yMMMMEEEEd";
        } else {
            str = "yMMMd";
        }
        return i2.h.i(longValue, str, locale, this.f4163a);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h1)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 436998964;
    }
}
