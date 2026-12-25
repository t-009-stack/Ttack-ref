package org.maplibre.android.style.types;

import f2.c;
import h.a;
import java.util.Arrays;
import java.util.HashMap;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
@a
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class FormattedSection {
    private Number fontScale;
    private String[] fontStack;
    private String text;
    private String textColor;

    public FormattedSection(String str) {
        this(str, null, null, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FormattedSection formattedSection = (FormattedSection) obj;
            String str = this.text;
            if (str == null ? formattedSection.text != null : !str.equals(formattedSection.text)) {
                return false;
            }
            Number number = this.fontScale;
            if (number == null ? formattedSection.fontScale != null : !number.equals(formattedSection.fontScale)) {
                return false;
            }
            if (!Arrays.equals(this.fontStack, formattedSection.fontStack)) {
                return false;
            }
            String str2 = this.textColor;
            if (str2 != null) {
                return str2.equals(formattedSection.textColor);
            }
            if (formattedSection.textColor == null) {
                return true;
            }
        }
        return false;
    }

    public Number getFontScale() {
        return this.fontScale;
    }

    public String[] getFontStack() {
        return this.fontStack;
    }

    public String getText() {
        return this.text;
    }

    public String getTextColor() {
        return this.textColor;
    }

    public int hashCode() {
        int i10;
        int i11;
        String str = this.text;
        int i12 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = i10 * 31;
        Number number = this.fontScale;
        if (number != null) {
            i11 = number.hashCode();
        } else {
            i11 = 0;
        }
        int hashCode = (((i13 + i11) * 31) + Arrays.hashCode(this.fontStack)) * 31;
        String str2 = this.textColor;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return hashCode + i12;
    }

    public void setFontScale(Number number) {
        this.fontScale = number;
    }

    public void setFontStack(String[] strArr) {
        this.fontStack = strArr;
    }

    public void setTextColor(String str) {
        this.textColor = str;
    }

    public Object[] toArray() {
        HashMap hashMap = new HashMap();
        hashMap.put("font-scale", this.fontScale);
        hashMap.put("text-font", this.fontStack);
        hashMap.put("text-color", this.textColor);
        return new Object[]{this.text, hashMap};
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("FormattedSection{text='");
        sb2.append(this.text);
        sb2.append("', fontScale=");
        sb2.append(this.fontScale);
        sb2.append(", fontStack=");
        sb2.append(Arrays.toString(this.fontStack));
        sb2.append(", textColor='");
        return a1.a.p(sb2, this.textColor, "'}");
    }

    public FormattedSection(String str, Number number, String[] strArr, String str2) {
        this.text = str;
        this.fontScale = number;
        this.fontStack = strArr;
        this.textColor = str2;
    }

    public void setTextColor(int i10) {
        this.textColor = c.n(i10);
    }

    public void setTextColor(Object obj) {
        setTextColor((String) obj);
    }

    @Deprecated
    public FormattedSection(String str, Number number, String[] strArr) {
        this(str, number, strArr, null);
    }

    @Deprecated
    public FormattedSection(String str, Number number) {
        this(str, number, null, null);
    }

    @Deprecated
    public FormattedSection(String str, String[] strArr) {
        this(str, null, strArr, null);
    }
}
