package org.maplibre.android.style.types;

import h.a;
import java.util.Arrays;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class Formatted {
    private final FormattedSection[] formattedSections;

    public Formatted(FormattedSection... formattedSectionArr) {
        j.f("formattedSections", formattedSectionArr);
        this.formattedSections = formattedSectionArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && Formatted.class.equals(obj.getClass())) {
            return Arrays.equals(this.formattedSections, ((Formatted) obj).formattedSections);
        }
        return false;
    }

    public final FormattedSection[] getFormattedSections() {
        return this.formattedSections;
    }

    public int hashCode() {
        return Arrays.hashCode(this.formattedSections);
    }

    public final Object[] toArray() {
        FormattedSection[] formattedSectionArr = this.formattedSections;
        Object[] objArr = new Object[formattedSectionArr.length];
        int length = formattedSectionArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            objArr[i10] = this.formattedSections[i10].toArray();
        }
        return objArr;
    }

    public String toString() {
        return e2.a.t("Formatted{formattedSections=", Arrays.toString(this.formattedSections), "}");
    }
}
