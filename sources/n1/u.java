package n1;

import java.util.ArrayList;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class u extends y2.q implements x3.n {

    /* renamed from: d0, reason: collision with root package name */
    public w f6788d0;

    @Override // y2.q
    public final void G0() {
        this.f6788d0.getClass();
    }

    @Override // y2.q
    public final void H0() {
        w wVar = this.f6788d0;
        wVar.d();
        wVar.f6794b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof u) && s8.j.b(this.f6788d0, ((u) obj).f6788d0)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f6788d0.hashCode();
    }

    @Override // x3.n
    public final void t(x3.h0 h0Var) {
        ArrayList arrayList = this.f6788d0.f6799h;
        if (arrayList.size() <= 0) {
            h0Var.a();
        } else {
            a1.a.w(arrayList.get(0));
            throw null;
        }
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.f6788d0 + ')';
    }
}
