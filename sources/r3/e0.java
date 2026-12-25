package r3;

import s1.m0;
import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e0 extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final x3.m f7887a;

    public e0(x3.m mVar) {
        this.f7887a = mVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e0) {
                e0 e0Var = (e0) obj;
                a aVar = m0.f8370b;
                if (!aVar.equals(aVar) || !s8.j.b(this.f7887a, e0Var.f7887a)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new f(m0.f8370b, this.f7887a);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        f0 f0Var = (f0) qVar;
        a aVar = m0.f8370b;
        if (!s8.j.b(f0Var.f7889e0, aVar)) {
            f0Var.f7889e0 = aVar;
            if (f0Var.f7890f0) {
                f0Var.Q0();
            }
        }
        f0Var.f7888d0 = this.f7887a;
    }

    public final int hashCode() {
        int i10 = 0;
        int f10 = a1.a.f(1022 * 31, 31, false);
        x3.m mVar = this.f7887a;
        if (mVar != null) {
            i10 = mVar.hashCode();
        }
        return f10 + i10;
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + m0.f8370b + ", overrideDescendants=false, touchBoundsExpansion=" + this.f7887a + ')';
    }
}
