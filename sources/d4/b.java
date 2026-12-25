package d4;

import android.content.res.Resources;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Resources.Theme f2855a;

    /* renamed from: b, reason: collision with root package name */
    public final int f2856b;

    public b(Resources.Theme theme, int i10) {
        this.f2855a = theme;
        this.f2856b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (j.b(this.f2855a, bVar.f2855a) && this.f2856b == bVar.f2856b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2856b) + (this.f2855a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Key(theme=");
        sb2.append(this.f2855a);
        sb2.append(", id=");
        return a1.a.o(sb2, this.f2856b, ')');
    }
}
