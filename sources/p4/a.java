package p4;

import java.util.Locale;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Locale f7574a;

    public a(Locale locale) {
        this.f7574a = locale;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return j.b(this.f7574a.toLanguageTag(), ((a) obj).f7574a.toLanguageTag());
    }

    public final int hashCode() {
        return this.f7574a.toLanguageTag().hashCode();
    }

    public final String toString() {
        return this.f7574a.toLanguageTag();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(java.lang.String r4) {
        /*
            r3 = this;
            a8.u0 r0 = p4.c.f7575a
            r0.getClass()
            java.util.Locale r0 = java.util.Locale.forLanguageTag(r4)
            java.lang.String r1 = r0.toLanguageTag()
            java.lang.String r2 = "und"
            boolean r1 = s8.j.b(r1, r2)
            if (r1 == 0) goto L2d
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "The language tag "
            r1.<init>(r2)
            r1.append(r4)
            java.lang.String r4 = " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'."
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            java.lang.String r1 = "Locale"
            android.util.Log.e(r1, r4)
        L2d:
            r3.<init>(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p4.a.<init>(java.lang.String):void");
    }
}
