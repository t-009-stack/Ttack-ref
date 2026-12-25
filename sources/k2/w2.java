package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w2 implements x2 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f5691a;

    public w2(Object obj) {
        this.f5691a = obj;
    }

    @Override // k2.x2
    public final Object a(o1 o1Var) {
        return this.f5691a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof w2) && s8.j.b(this.f5691a, ((w2) obj).f5691a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f5691a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f5691a + ')';
    }
}
