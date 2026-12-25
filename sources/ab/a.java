package ab;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public abstract class a implements Comparable {
    public long P;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j7 = this.P;
        long j9 = ((a) obj).P;
        if (j7 < j9) {
            return 1;
        }
        if (j7 > j9) {
            return -1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof a) && this.P == ((a) obj).P) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.P;
        return (int) (j7 ^ (j7 >>> 32));
    }
}
