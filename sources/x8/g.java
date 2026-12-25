package x8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class g extends e {
    public static final g S = new e(1, 0);

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            long j7 = this.P;
            long j9 = this.Q;
            if (j7 > j9) {
                g gVar = (g) obj;
                if (gVar.P > gVar.Q) {
                    return true;
                }
            }
            g gVar2 = (g) obj;
            if (j7 == gVar2.P && j9 == gVar2.Q) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        long j7 = this.P;
        long j9 = this.Q;
        if (j7 > j9) {
            return -1;
        }
        return (int) ((31 * (j7 ^ (j7 >>> 32))) + ((j9 >>> 32) ^ j9));
    }

    public final String toString() {
        return this.P + ".." + this.Q;
    }
}
