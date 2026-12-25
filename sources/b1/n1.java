package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class n1 implements m1 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f646a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f647b;

    public n1(Object obj, Object obj2) {
        this.f646a = obj;
        this.f647b = obj2;
    }

    @Override // b1.m1
    public final Object b() {
        return this.f646a;
    }

    @Override // b1.m1
    public final Object c() {
        return this.f647b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m1) {
            m1 m1Var = (m1) obj;
            if (s8.j.b(this.f646a, m1Var.b()) && s8.j.b(this.f647b, m1Var.c())) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = 0;
        Object obj = this.f646a;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        Object obj2 = this.f647b;
        if (obj2 != null) {
            i11 = obj2.hashCode();
        }
        return i12 + i11;
    }
}
