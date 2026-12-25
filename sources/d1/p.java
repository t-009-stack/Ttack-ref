package d1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public f3.f f2570a = null;

    /* renamed from: b, reason: collision with root package name */
    public f3.a f2571b = null;

    /* renamed from: c, reason: collision with root package name */
    public h3.b f2572c = null;

    /* renamed from: d, reason: collision with root package name */
    public f3.i f2573d = null;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof p) {
                p pVar = (p) obj;
                if (!s8.j.b(this.f2570a, pVar.f2570a) || !s8.j.b(this.f2571b, pVar.f2571b) || !s8.j.b(this.f2572c, pVar.f2572c) || !s8.j.b(this.f2573d, pVar.f2573d)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        f3.f fVar = this.f2570a;
        int i10 = 0;
        if (fVar == null) {
            hashCode = 0;
        } else {
            hashCode = fVar.hashCode();
        }
        int i11 = hashCode * 31;
        f3.a aVar = this.f2571b;
        if (aVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = aVar.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        h3.b bVar = this.f2572c;
        if (bVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        f3.i iVar = this.f2573d;
        if (iVar != null) {
            i10 = iVar.hashCode();
        }
        return i13 + i10;
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f2570a + ", canvas=" + this.f2571b + ", canvasDrawScope=" + this.f2572c + ", borderPath=" + this.f2573d + ')';
    }
}
