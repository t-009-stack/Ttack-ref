package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f5657a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5658b;

    public r0(Integer num, Object obj) {
        this.f5657a = num;
        this.f5658b = obj;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof r0) {
                r0 r0Var = (r0) obj;
                if (!this.f5657a.equals(r0Var.f5657a) || !s8.j.b(this.f5658b, r0Var.f5658b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i10;
        int hashCode = this.f5657a.hashCode() * 31;
        Object obj = this.f5658b;
        if (obj instanceof Enum) {
            i10 = ((Enum) obj).ordinal();
        } else if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        return i10 + hashCode;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f5657a + ", right=" + this.f5658b + ')';
    }
}
