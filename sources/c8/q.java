package c8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q implements Comparable {
    public final byte P;

    public /* synthetic */ q(byte b10) {
        this.P = b10;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return s8.j.g(this.P & 255, ((q) obj).P & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            if (this.P != ((q) obj).P) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.P);
    }

    public final String toString() {
        return String.valueOf(this.P & 255);
    }
}
