package a7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    public final float f156a;

    /* renamed from: b, reason: collision with root package name */
    public final float f157b;

    public p(float f10, float f11) {
        this.f156a = f10;
        this.f157b = f11;
    }

    public static float a(p pVar, p pVar2) {
        return f2.c.s(pVar.f156a, pVar.f157b, pVar2.f156a, pVar2.f157b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (this.f156a == pVar.f156a && this.f157b == pVar.f157b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f157b) + (Float.floatToIntBits(this.f156a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f156a);
        sb2.append(',');
        return a1.a.n(sb2, this.f157b, ')');
    }
}
