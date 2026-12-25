package i2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class v implements Comparable {
    public final int P;
    public final int Q;
    public final int R;
    public final long S;

    public v(int i10, int i11, int i12, long j7) {
        this.P = i10;
        this.Q = i11;
        this.R = i12;
        this.S = j7;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return s8.j.h(this.S, ((v) obj).S);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (this.P == vVar.P && this.Q == vVar.Q && this.R == vVar.R && this.S == vVar.S) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.S) + a1.a.c(this.R, a1.a.c(this.Q, Integer.hashCode(this.P) * 31, 31), 31);
    }

    public final String toString() {
        return "CalendarDate(year=" + this.P + ", month=" + this.Q + ", dayOfMonth=" + this.R + ", utcTimeMillis=" + this.S + ')';
    }
}
