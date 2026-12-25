package c;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c extends u8.b {

    /* renamed from: x, reason: collision with root package name */
    public final Object f1164x;

    /* renamed from: y, reason: collision with root package name */
    public final long f1165y;

    public c(long j7, Object obj) {
        this.f1164x = obj;
        this.f1165y = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (s8.j.b(this.f1164x, cVar.f1164x) && this.f1165y == cVar.f1165y) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1165y) + (this.f1164x.hashCode() * 31);
    }

    public final String toString() {
        return "BackHandlerInfo(owner=" + this.f1164x + ", compositeKey=" + this.f1165y + ')';
    }
}
