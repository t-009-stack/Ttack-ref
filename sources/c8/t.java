package c8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t implements Comparable {
    public final int P;

    public /* synthetic */ t(int i10) {
        this.P = i10;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return s8.j.g(this.P ^ Integer.MIN_VALUE, ((t) obj).P ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof t) {
            if (this.P != ((t) obj).P) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.P);
    }

    public final String toString() {
        return String.valueOf(this.P & 4294967295L);
    }
}
