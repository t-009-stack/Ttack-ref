package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class r extends s {

    /* renamed from: a, reason: collision with root package name */
    public float f660a;

    /* renamed from: b, reason: collision with root package name */
    public float f661b;

    /* renamed from: c, reason: collision with root package name */
    public float f662c;

    /* renamed from: d, reason: collision with root package name */
    public float f663d;

    public r(float f10, float f11, float f12, float f13) {
        this.f660a = f10;
        this.f661b = f11;
        this.f662c = f12;
        this.f663d = f13;
    }

    @Override // b1.s
    public final float a(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return 0.0f;
                    }
                    return this.f663d;
                }
                return this.f662c;
            }
            return this.f661b;
        }
        return this.f660a;
    }

    @Override // b1.s
    public final int b() {
        return 4;
    }

    @Override // b1.s
    public final s c() {
        return new r(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Override // b1.s
    public final void d() {
        this.f660a = 0.0f;
        this.f661b = 0.0f;
        this.f662c = 0.0f;
        this.f663d = 0.0f;
    }

    @Override // b1.s
    public final void e(float f10, int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return;
                    }
                    this.f663d = f10;
                    return;
                }
                this.f662c = f10;
                return;
            }
            this.f661b = f10;
            return;
        }
        this.f660a = f10;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            if (rVar.f660a == this.f660a && rVar.f661b == this.f661b && rVar.f662c == this.f662c && rVar.f663d == this.f663d) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f663d) + a1.a.b(this.f662c, a1.a.b(this.f661b, Float.hashCode(this.f660a) * 31, 31), 31);
    }

    public final String toString() {
        return "AnimationVector4D: v1 = " + this.f660a + ", v2 = " + this.f661b + ", v3 = " + this.f662c + ", v4 = " + this.f663d;
    }
}
