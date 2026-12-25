package c8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements Comparable {
    public final long P;

    public /* synthetic */ v(long j7) {
        this.P = j7;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return s8.j.h(this.P ^ Long.MIN_VALUE, ((v) obj).P ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            if (this.P != ((v) obj).P) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.P);
    }

    public final String toString() {
        long j7 = this.P;
        if (j7 >= 0) {
            z.c.d(10);
            String l10 = Long.toString(j7, 10);
            s8.j.e("toString(...)", l10);
            return l10;
        }
        long j9 = 10;
        long j10 = ((j7 >>> 1) / j9) << 1;
        long j11 = j7 - (j10 * j9);
        if (j11 >= j9) {
            j11 -= j9;
            j10++;
        }
        z.c.d(10);
        String l11 = Long.toString(j10, 10);
        s8.j.e("toString(...)", l11);
        z.c.d(10);
        String l12 = Long.toString(j11, 10);
        s8.j.e("toString(...)", l12);
        return l11.concat(l12);
    }
}
