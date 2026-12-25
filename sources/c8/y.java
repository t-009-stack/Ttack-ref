package c8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y implements Comparable {
    public final short P;

    public /* synthetic */ y(short s10) {
        this.P = s10;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return s8.j.g(this.P & 65535, ((y) obj).P & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y) {
            if (this.P != ((y) obj).P) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.P);
    }

    public final String toString() {
        return String.valueOf(this.P & 65535);
    }
}
