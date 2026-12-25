package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h2 {

    /* renamed from: a, reason: collision with root package name */
    public final s f617a;

    /* renamed from: b, reason: collision with root package name */
    public final y f618b;

    public h2(s sVar, y yVar) {
        this.f617a = sVar;
        this.f618b = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h2) {
            h2 h2Var = (h2) obj;
            if (s8.j.b(this.f617a, h2Var.f617a) && s8.j.b(this.f618b, h2Var.f618b)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + ((this.f618b.hashCode() + (this.f617a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f617a + ", easing=" + this.f618b + ", arcMode=ArcMode(value=0))";
    }
}
