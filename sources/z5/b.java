package z5;

import java.util.LinkedHashMap;
import s8.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f10615a = new LinkedHashMap();

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            if (j.b(this.f10615a, ((b) obj).f10615a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f10615a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f10615a + ')';
    }
}
