package f9;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends i {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f3736a;

    public h(Throwable th) {
        this.f3736a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (s8.j.b(this.f3736a, ((h) obj).f3736a)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f3736a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // f9.i
    public final String toString() {
        return "Closed(" + this.f3736a + ')';
    }
}
