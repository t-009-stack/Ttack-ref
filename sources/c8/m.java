package c8;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m implements Serializable {
    public final Object P;

    public static final Throwable a(Object obj) {
        if (obj instanceof l) {
            return ((l) obj).P;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            if (!s8.j.b(this.P, ((m) obj).P)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.P;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.P;
        if (obj instanceof l) {
            return ((l) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
