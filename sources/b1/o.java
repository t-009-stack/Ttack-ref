package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class o extends s {

    /* renamed from: a, reason: collision with root package name */
    public float f648a;

    public o(float f10) {
        this.f648a = f10;
    }

    @Override // b1.s
    public final float a(int i10) {
        if (i10 == 0) {
            return this.f648a;
        }
        return 0.0f;
    }

    @Override // b1.s
    public final int b() {
        return 1;
    }

    @Override // b1.s
    public final s c() {
        return new o(0.0f);
    }

    @Override // b1.s
    public final void d() {
        this.f648a = 0.0f;
    }

    @Override // b1.s
    public final void e(float f10, int i10) {
        if (i10 == 0) {
            this.f648a = f10;
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof o) && ((o) obj).f648a == this.f648a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f648a);
    }

    public final String toString() {
        return "AnimationVector1D: value = " + this.f648a;
    }
}
