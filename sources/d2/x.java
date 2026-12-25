package d2;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final w f2793a;

    /* renamed from: b, reason: collision with root package name */
    public final w f2794b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f2795c;

    public x(w wVar, w wVar2, boolean z3) {
        this.f2793a = wVar;
        this.f2794b = wVar2;
        this.f2795c = z3;
    }

    public static x a(x xVar, w wVar, w wVar2, boolean z3, int i10) {
        if ((i10 & 1) != 0) {
            wVar = xVar.f2793a;
        }
        if ((i10 & 2) != 0) {
            wVar2 = xVar.f2794b;
        }
        if ((i10 & 4) != 0) {
            z3 = xVar.f2795c;
        }
        xVar.getClass();
        return new x(wVar, wVar2, z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (s8.j.b(this.f2793a, xVar.f2793a) && s8.j.b(this.f2794b, xVar.f2794b) && this.f2795c == xVar.f2795c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2795c) + ((this.f2794b.hashCode() + (this.f2793a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.f2793a + ", end=" + this.f2794b + ", handlesCrossed=" + this.f2795c + ')';
    }
}
