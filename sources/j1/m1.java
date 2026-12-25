package j1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public float f5032a = 0.0f;

    /* renamed from: b, reason: collision with root package name */
    public boolean f5033b = true;

    /* renamed from: c, reason: collision with root package name */
    public d f5034c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        if (Float.compare(this.f5032a, m1Var.f5032a) == 0 && this.f5033b == m1Var.f5033b && s8.j.b(this.f5034c, m1Var.f5034c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int f10 = a1.a.f(Float.hashCode(this.f5032a) * 31, 31, this.f5033b);
        d dVar = this.f5034c;
        if (dVar == null) {
            hashCode = 0;
        } else {
            hashCode = dVar.hashCode();
        }
        return (f10 + hashCode) * 31;
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f5032a + ", fill=" + this.f5033b + ", crossAxisAlignment=" + this.f5034c + ", flowLayoutData=null)";
    }
}
