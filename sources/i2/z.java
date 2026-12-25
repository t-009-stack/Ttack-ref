package i2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final int f4636a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4637b;

    /* renamed from: c, reason: collision with root package name */
    public final int f4638c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4639d;
    public final long e;

    public z(int i10, int i11, int i12, int i13, long j7) {
        this.f4636a = i10;
        this.f4637b = i11;
        this.f4638c = i12;
        this.f4639d = i13;
        this.e = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (this.f4636a == zVar.f4636a && this.f4637b == zVar.f4637b && this.f4638c == zVar.f4638c && this.f4639d == zVar.f4639d && this.e == zVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + a1.a.c(this.f4639d, a1.a.c(this.f4638c, a1.a.c(this.f4637b, Integer.hashCode(this.f4636a) * 31, 31), 31), 31);
    }

    public final String toString() {
        return "CalendarMonth(year=" + this.f4636a + ", month=" + this.f4637b + ", numberOfDays=" + this.f4638c + ", daysFromStartOfWeekToFirstOfMonth=" + this.f4639d + ", startUtcTimeMillis=" + this.e + ')';
    }
}
