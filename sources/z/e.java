package z;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f10443a;

    /* renamed from: b, reason: collision with root package name */
    public final Throwable f10444b;

    public e(int i10, Throwable th) {
        this.f10443a = i10;
        this.f10444b = th;
    }

    public final boolean equals(Object obj) {
        Throwable th;
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            Throwable th2 = eVar.f10444b;
            if (this.f10443a == eVar.f10443a && ((th = this.f10444b) != null ? th.equals(th2) : th2 == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = (this.f10443a ^ 1000003) * 1000003;
        Throwable th = this.f10444b;
        if (th == null) {
            hashCode = 0;
        } else {
            hashCode = th.hashCode();
        }
        return hashCode ^ i10;
    }

    public final String toString() {
        return "StateError{code=" + this.f10443a + ", cause=" + this.f10444b + "}";
    }
}
