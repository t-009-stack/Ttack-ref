package y2;

import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f9669a;

    public u(float f10) {
        this.f9669a = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof u) && Float.compare(this.f9669a, ((u) obj).f9669a) == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [y2.v, y2.q] */
    @Override // x3.w0
    public final q g() {
        ?? qVar = new q();
        qVar.f9670d0 = this.f9669a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(q qVar) {
        ((v) qVar).f9670d0 = this.f9669a;
    }

    public final int hashCode() {
        return Float.hashCode(this.f9669a);
    }

    public final String toString() {
        return a1.a.n(new StringBuilder("ZIndexElement(zIndex="), this.f9669a, ')');
    }
}
