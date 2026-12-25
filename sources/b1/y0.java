package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class y0 implements b0 {

    /* renamed from: a, reason: collision with root package name */
    public final float f708a;

    /* renamed from: b, reason: collision with root package name */
    public final float f709b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f710c;

    public y0(float f10, float f11, Object obj) {
        this.f708a = f10;
        this.f709b = f11;
        this.f710c = obj;
    }

    @Override // b1.m
    public final a2 a(z1 z1Var) {
        s sVar;
        Object obj = this.f710c;
        if (obj == null) {
            sVar = null;
        } else {
            sVar = (s) z1Var.f716a.g(obj);
        }
        return new a1.p1(this.f708a, this.f709b, sVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y0) {
            y0 y0Var = (y0) obj;
            if (y0Var.f708a == this.f708a && y0Var.f709b == this.f709b && s8.j.b(y0Var.f710c, this.f710c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        Object obj = this.f710c;
        if (obj != null) {
            i10 = obj.hashCode();
        } else {
            i10 = 0;
        }
        return Float.hashCode(this.f709b) + a1.a.b(this.f708a, i10 * 31, 31);
    }

    public /* synthetic */ y0(int i10, Object obj) {
        this(1.0f, 1500.0f, (i10 & 4) != 0 ? null : obj);
    }
}
