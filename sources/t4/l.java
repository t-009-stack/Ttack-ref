package t4;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    public static final l f8579b = new l(0);

    /* renamed from: c, reason: collision with root package name */
    public static final l f8580c = new l(1);

    /* renamed from: d, reason: collision with root package name */
    public static final l f8581d = new l(2);

    /* renamed from: a, reason: collision with root package name */
    public final int f8582a;

    public l(int i10) {
        this.f8582a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        if (this.f8582a == ((l) obj).f8582a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8582a;
    }

    public final String toString() {
        int i10 = this.f8582a;
        if (i10 == 0) {
            return "TextDecoration.None";
        }
        ArrayList arrayList = new ArrayList();
        if ((i10 & 1) != 0) {
            arrayList.add("Underline");
        }
        if ((i10 & 2) != 0) {
            arrayList.add("LineThrough");
        }
        if (arrayList.size() == 1) {
            return "TextDecoration." + ((String) arrayList.get(0));
        }
        return e2.a.k(new StringBuilder("TextDecoration["), w4.a.a(arrayList, ", ", null, 62), ']');
    }
}
