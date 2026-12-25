package e3;

import ca.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3037a;

    /* renamed from: b, reason: collision with root package name */
    public float f3038b;

    /* renamed from: c, reason: collision with root package name */
    public float f3039c;

    /* renamed from: d, reason: collision with root package name */
    public float f3040d;
    public float e;

    public a(float f10, float f11) {
        this.f3037a = 1;
        this.f3039c = f10;
        this.f3040d = f11;
    }

    public float a() {
        return this.e;
    }

    public float b() {
        return this.f3039c;
    }

    public float c() {
        return this.f3040d;
    }

    public float d() {
        return this.f3038b;
    }

    public void e(float f10, float f11, float f12, float f13) {
        this.f3038b = Math.max(f10, this.f3038b);
        this.f3039c = Math.max(f11, this.f3039c);
        this.f3040d = Math.min(f12, this.f3040d);
        this.e = Math.min(f13, this.e);
    }

    public boolean f() {
        boolean z3;
        boolean z10 = false;
        if (this.f3038b >= this.f3040d) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f3039c >= this.e) {
            z10 = true;
        }
        return z3 | z10;
    }

    public void g() {
        float f10 = this.f3040d;
        float f11 = this.f3039c;
        float f12 = 1.0f;
        if (1.0f <= f11 && 1.0f >= f10) {
            this.f3038b = 1.0f;
            if (f11 != f10) {
                if (1.0f != f11) {
                    if (1.0f != f10) {
                        float f13 = 1.0f / f10;
                        f12 = (1.0f - f13) / ((1.0f / f11) - f13);
                    }
                }
                this.e = f12;
                return;
            }
            f12 = 0.0f;
            this.e = f12;
            return;
        }
        throw new IllegalArgumentException("Requested zoomRatio 1.0 is not within valid range [" + f10 + " , " + f11 + "]");
    }

    public void h(long j7) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        this.f3038b += intBitsToFloat;
        this.f3039c += intBitsToFloat2;
        this.f3040d += intBitsToFloat;
        this.e += intBitsToFloat2;
    }

    public String toString() {
        switch (this.f3037a) {
            case 0:
                return "MutableRect(" + k.D(this.f3038b) + ", " + k.D(this.f3039c) + ", " + k.D(this.f3040d) + ", " + k.D(this.e) + ')';
            default:
                return super.toString();
        }
    }

    public a() {
        this.f3037a = 0;
        this.f3038b = 0.0f;
        this.f3039c = 0.0f;
        this.f3040d = 0.0f;
        this.e = 0.0f;
    }
}
