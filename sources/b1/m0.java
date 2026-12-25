package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public final Float f642a;

    /* renamed from: b, reason: collision with root package name */
    public y f643b;

    public m0(Float f10, y yVar) {
        this.f642a = f10;
        this.f643b = yVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m0) {
            m0 m0Var = (m0) obj;
            if (m0Var.f642a.equals(this.f642a) && s8.j.b(m0Var.f643b, this.f643b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return this.f643b.hashCode() + a1.a.c(0, this.f642a.hashCode() * 31, 31);
    }
}
