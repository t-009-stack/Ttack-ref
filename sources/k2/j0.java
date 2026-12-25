package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class j0 implements x2 {

    /* renamed from: a, reason: collision with root package name */
    public final j1 f5567a;

    public j0(j1 j1Var) {
        this.f5567a = j1Var;
    }

    @Override // k2.x2
    public final Object a(o1 o1Var) {
        return this.f5567a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof j0) || !this.f5567a.equals(((j0) obj).f5567a)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final int hashCode() {
        return this.f5567a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f5567a + ')';
    }
}
