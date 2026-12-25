package c8;

import java.io.Serializable;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class l implements Serializable {
    public final Throwable P;

    public l(Throwable th) {
        s8.j.f("exception", th);
        this.P = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            if (s8.j.b(this.P, ((l) obj).P)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.P.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.P + ')';
    }
}
