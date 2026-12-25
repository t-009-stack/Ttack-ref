package i4;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final x f4815a;

    /* renamed from: b, reason: collision with root package name */
    public final w f4816b;

    public y(x xVar, w wVar) {
        this.f4815a = xVar;
        this.f4816b = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (s8.j.b(this.f4816b, yVar.f4816b) && s8.j.b(this.f4815a, yVar.f4815a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int i11 = 0;
        x xVar = this.f4815a;
        if (xVar != null) {
            i10 = xVar.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        w wVar = this.f4816b;
        if (wVar != null) {
            i11 = wVar.hashCode();
        }
        return i12 + i11;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f4815a + ", paragraphSyle=" + this.f4816b + ')';
    }
}
