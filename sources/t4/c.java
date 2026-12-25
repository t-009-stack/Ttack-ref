package t4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c implements o {

    /* renamed from: a, reason: collision with root package name */
    public final long f8564a;

    public c(long j7) {
        this.f8564a = j7;
        if (j7 != 16) {
            return;
        }
        o4.a.a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // t4.o
    public final long a() {
        return this.f8564a;
    }

    @Override // t4.o
    public final f3.p b() {
        return null;
    }

    @Override // t4.o
    public final float c() {
        return f3.s.d(this.f8564a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof c) && f3.s.c(this.f8564a, ((c) obj).f8564a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = f3.s.f3587h;
        return Long.hashCode(this.f8564a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) f3.s.i(this.f8564a)) + ')';
    }
}
