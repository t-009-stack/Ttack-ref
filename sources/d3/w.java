package d3;

import x3.w0;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class w extends w0 {

    /* renamed from: a, reason: collision with root package name */
    public final v f2851a;

    public w(v vVar) {
        this.f2851a = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof w) && s8.j.b(this.f2851a, ((w) obj).f2851a)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [d3.y, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f2852d0 = this.f2851a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        y yVar = (y) qVar;
        yVar.f2852d0.f2850a.j(yVar);
        v vVar = this.f2851a;
        yVar.f2852d0 = vVar;
        vVar.f2850a.b(yVar);
    }

    public final int hashCode() {
        return this.f2851a.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f2851a + ')';
    }
}
