package e3;

import ca.k;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class c {
    public static final c e = new c(0.0f, 0.0f, 0.0f, 0.0f);

    /* renamed from: a, reason: collision with root package name */
    public final float f3042a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3043b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3044c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3045d;

    public c(float f10, float f11, float f12, float f13) {
        this.f3042a = f10;
        this.f3043b = f11;
        this.f3044c = f12;
        this.f3045d = f13;
    }

    public static c b(c cVar, float f10, float f11, float f12, int i10) {
        if ((i10 & 1) != 0) {
            f10 = cVar.f3042a;
        }
        float f13 = cVar.f3043b;
        if ((i10 & 4) != 0) {
            f11 = cVar.f3044c;
        }
        if ((i10 & 8) != 0) {
            f12 = cVar.f3045d;
        }
        return new c(f10, f13, f11, f12);
    }

    public final boolean a(long j7) {
        boolean z3;
        boolean z10;
        boolean z11;
        float intBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j7 & 4294967295L));
        boolean z12 = false;
        if (intBitsToFloat >= this.f3042a) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (intBitsToFloat < this.f3044c) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z13 = z3 & z10;
        if (intBitsToFloat2 >= this.f3043b) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z14 = z13 & z11;
        if (intBitsToFloat2 < this.f3045d) {
            z12 = true;
        }
        return z14 & z12;
    }

    public final long c() {
        float f10 = this.f3044c;
        float f11 = this.f3042a;
        float f12 = ((f10 - f11) / 2.0f) + f11;
        float f13 = this.f3045d;
        float f14 = this.f3043b;
        return (Float.floatToRawIntBits(((f13 - f14) / 2.0f) + f14) & 4294967295L) | (Float.floatToRawIntBits(f12) << 32);
    }

    public final long d() {
        float f10 = this.f3044c - this.f3042a;
        float f11 = this.f3045d - this.f3043b;
        return (Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32);
    }

    public final long e() {
        return (Float.floatToRawIntBits(this.f3042a) << 32) | (Float.floatToRawIntBits(this.f3043b) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Float.compare(this.f3042a, cVar.f3042a) == 0 && Float.compare(this.f3043b, cVar.f3043b) == 0 && Float.compare(this.f3044c, cVar.f3044c) == 0 && Float.compare(this.f3045d, cVar.f3045d) == 0) {
            return true;
        }
        return false;
    }

    public final c f(c cVar) {
        return new c(Math.max(this.f3042a, cVar.f3042a), Math.max(this.f3043b, cVar.f3043b), Math.min(this.f3044c, cVar.f3044c), Math.min(this.f3045d, cVar.f3045d));
    }

    public final boolean g() {
        boolean z3;
        boolean z10 = false;
        if (this.f3042a >= this.f3044c) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (this.f3043b >= this.f3045d) {
            z10 = true;
        }
        return z3 | z10;
    }

    public final boolean h(c cVar) {
        boolean z3;
        boolean z10;
        boolean z11;
        boolean z12 = false;
        if (this.f3042a < cVar.f3044c) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (cVar.f3042a < this.f3044c) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z13 = z3 & z10;
        if (this.f3043b < cVar.f3045d) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z14 = z13 & z11;
        if (cVar.f3043b < this.f3045d) {
            z12 = true;
        }
        return z14 & z12;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3045d) + a1.a.b(this.f3044c, a1.a.b(this.f3043b, Float.hashCode(this.f3042a) * 31, 31), 31);
    }

    public final c i(float f10, float f11) {
        return new c(this.f3042a + f10, this.f3043b + f11, this.f3044c + f10, this.f3045d + f11);
    }

    public final c j(long j7) {
        int i10 = (int) (j7 >> 32);
        int i11 = (int) (j7 & 4294967295L);
        return new c(Float.intBitsToFloat(i10) + this.f3042a, Float.intBitsToFloat(i11) + this.f3043b, Float.intBitsToFloat(i10) + this.f3044c, Float.intBitsToFloat(i11) + this.f3045d);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + k.D(this.f3042a) + ", " + k.D(this.f3043b) + ", " + k.D(this.f3044c) + ", " + k.D(this.f3045d) + ')';
    }
}
