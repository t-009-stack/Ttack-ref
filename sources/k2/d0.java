package k2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 implements x2 {

    /* renamed from: a, reason: collision with root package name */
    public final r8.c f5547a;

    public d0(r8.c cVar) {
        this.f5547a = cVar;
    }

    @Override // k2.x2
    public final Object a(o1 o1Var) {
        return this.f5547a.g(o1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d0) && s8.j.b(this.f5547a, ((d0) obj).f5547a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f5547a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.f5547a + ')';
    }
}
