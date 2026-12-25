package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q extends s {

    /* renamed from: a, reason: collision with root package name */
    public float f657a;

    /* renamed from: b, reason: collision with root package name */
    public float f658b;

    /* renamed from: c, reason: collision with root package name */
    public float f659c;

    public q(float f10, float f11, float f12) {
        this.f657a = f10;
        this.f658b = f11;
        this.f659c = f12;
    }

    @Override // b1.s
    public final float a(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return 0.0f;
                }
                return this.f659c;
            }
            return this.f658b;
        }
        return this.f657a;
    }

    @Override // b1.s
    public final int b() {
        return 3;
    }

    @Override // b1.s
    public final s c() {
        return new q(0.0f, 0.0f, 0.0f);
    }

    @Override // b1.s
    public final void d() {
        this.f657a = 0.0f;
        this.f658b = 0.0f;
        this.f659c = 0.0f;
    }

    @Override // b1.s
    public final void e(float f10, int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return;
                }
                this.f659c = f10;
                return;
            }
            this.f658b = f10;
            return;
        }
        this.f657a = f10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            q qVar = (q) obj;
            if (qVar.f657a == this.f657a && qVar.f658b == this.f658b && qVar.f659c == this.f659c) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f659c) + a1.a.b(this.f658b, Float.hashCode(this.f657a) * 31, 31);
    }

    public final String toString() {
        return "AnimationVector3D: v1 = " + this.f657a + ", v2 = " + this.f658b + ", v3 = " + this.f659c;
    }
}
