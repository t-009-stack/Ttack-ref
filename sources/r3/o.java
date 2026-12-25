package r3;

import x3.w0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final a f7926a;

    public o(a aVar) {
        this.f7926a = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof o) && this.f7926a.equals(((o) obj).f7926a)) {
            return true;
        }
        return false;
    }

    @Override // x3.w0
    public final y2.q g() {
        return new f(this.f7926a, null);
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        p pVar = (p) qVar;
        a aVar = pVar.f7889e0;
        a aVar2 = this.f7926a;
        if (!s8.j.b(aVar, aVar2)) {
            pVar.f7889e0 = aVar2;
            if (pVar.f7890f0) {
                pVar.Q0();
            }
        }
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f7926a.f7870b * 31);
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f7926a + ", overrideDescendants=false)";
    }
}
