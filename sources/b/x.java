package b;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class x extends u8.b {

    /* renamed from: x, reason: collision with root package name */
    public final w f556x;

    /* renamed from: y, reason: collision with root package name */
    public final androidx.lifecycle.t f557y;

    public x(androidx.lifecycle.t tVar, w wVar) {
        s8.j.f("callback", wVar);
        this.f556x = wVar;
        this.f557y = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (s8.j.b(this.f556x, xVar.f556x) && s8.j.b(this.f557y, xVar.f557y)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f556x.hashCode() * 31;
        androidx.lifecycle.t tVar = this.f557y;
        if (tVar == null) {
            hashCode = 0;
        } else {
            hashCode = tVar.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "OnBackPressedCallbackInfo(callback=" + this.f556x + ", owner=" + this.f557y + ')';
    }
}
