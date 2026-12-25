package n1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t extends x3.w0 {

    /* renamed from: a, reason: collision with root package name */
    public final w f6784a;

    public t(w wVar) {
        this.f6784a = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof t) && s8.j.b(this.f6784a, ((t) obj).f6784a)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [n1.u, y2.q] */
    @Override // x3.w0
    public final y2.q g() {
        ?? qVar = new y2.q();
        qVar.f6788d0 = this.f6784a;
        return qVar;
    }

    @Override // x3.w0
    public final void h(y2.q qVar) {
        u uVar = (u) qVar;
        w wVar = uVar.f6788d0;
        w wVar2 = this.f6784a;
        if (!s8.j.b(wVar, wVar2) && uVar.P.f9666c0) {
            w wVar3 = uVar.f6788d0;
            wVar3.d();
            wVar3.f6794b = null;
            uVar.f6788d0 = wVar2;
        }
    }

    public final int hashCode() {
        return this.f6784a.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.f6784a + ')';
    }
}
