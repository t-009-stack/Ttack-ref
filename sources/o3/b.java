package o3;

import r3.t;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final long f7039a;

    /* renamed from: b, reason: collision with root package name */
    public final long f7040b;

    /* renamed from: c, reason: collision with root package name */
    public final long f7041c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f7042d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final long f7043f;

    /* renamed from: g, reason: collision with root package name */
    public final long f7044g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f7045h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f7046i;

    public b(long j7, long j9, long j10, boolean z3, float f10, long j11, long j12, boolean z10) {
        this.f7039a = j7;
        this.f7040b = j9;
        this.f7041c = j10;
        this.f7042d = z3;
        this.e = f10;
        this.f7043f = j11;
        this.f7044g = j12;
        this.f7045h = z10;
    }

    public final String toString() {
        return "IndirectPointerInputChange(id=" + ((Object) t.j(this.f7039a)) + ", uptimeMillis=" + this.f7040b + ", position=" + ((Object) e3.b.h(this.f7041c)) + ", pressed=" + this.f7042d + ", pressure=" + this.e + ", previousUptimeMillis=" + this.f7043f + ", previousPosition=" + ((Object) e3.b.h(this.f7044g)) + ", previousPressed=" + this.f7045h + ", isConsumed=" + this.f7046i + ')';
    }
}
