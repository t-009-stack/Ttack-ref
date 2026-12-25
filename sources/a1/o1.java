package a1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o1 {

    /* renamed from: a, reason: collision with root package name */
    public final s8.k f68a;

    /* renamed from: b, reason: collision with root package name */
    public final b1.b0 f69b;

    /* JADX WARN: Multi-variable type inference failed */
    public o1(r8.c cVar, b1.b0 b0Var) {
        this.f68a = (s8.k) cVar;
        this.f69b = b0Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof o1) {
                o1 o1Var = (o1) obj;
                if (!this.f68a.equals(o1Var.f68a) || !this.f69b.equals(o1Var.f69b)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f69b.hashCode() + (this.f68a.hashCode() * 31);
    }

    public final String toString() {
        return "Slide(slideOffset=" + this.f68a + ", animationSpec=" + this.f69b + ')';
    }
}
