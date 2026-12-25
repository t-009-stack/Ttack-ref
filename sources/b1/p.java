package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p extends s {

    /* renamed from: a, reason: collision with root package name */
    public float f652a;

    /* renamed from: b, reason: collision with root package name */
    public float f653b;

    public p(float f10, float f11) {
        this.f652a = f10;
        this.f653b = f11;
    }

    @Override // b1.s
    public final float a(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return 0.0f;
            }
            return this.f653b;
        }
        return this.f652a;
    }

    @Override // b1.s
    public final int b() {
        return 2;
    }

    @Override // b1.s
    public final s c() {
        return new p(0.0f, 0.0f);
    }

    @Override // b1.s
    public final void d() {
        this.f652a = 0.0f;
        this.f653b = 0.0f;
    }

    @Override // b1.s
    public final void e(float f10, int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return;
            }
            this.f653b = f10;
            return;
        }
        this.f652a = f10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (pVar.f652a == this.f652a && pVar.f653b == this.f653b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f653b) + (Float.hashCode(this.f652a) * 31);
    }

    public final String toString() {
        return "AnimationVector2D: v1 = " + this.f652a + ", v2 = " + this.f653b;
    }
}
