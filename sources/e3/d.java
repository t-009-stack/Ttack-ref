package e3;

import ca.k;
import d8.h0;
import h0.j;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final float f3046a;

    /* renamed from: b, reason: collision with root package name */
    public final float f3047b;

    /* renamed from: c, reason: collision with root package name */
    public final float f3048c;

    /* renamed from: d, reason: collision with root package name */
    public final float f3049d;
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f3050f;

    /* renamed from: g, reason: collision with root package name */
    public final long f3051g;

    /* renamed from: h, reason: collision with root package name */
    public final long f3052h;

    static {
        j.a(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public d(float f10, float f11, float f12, float f13, long j7, long j9, long j10, long j11) {
        this.f3046a = f10;
        this.f3047b = f11;
        this.f3048c = f12;
        this.f3049d = f13;
        this.e = j7;
        this.f3050f = j9;
        this.f3051g = j10;
        this.f3052h = j11;
    }

    public final float a() {
        return this.f3049d - this.f3047b;
    }

    public final float b() {
        return this.f3048c - this.f3046a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof d) {
                d dVar = (d) obj;
                if (Float.compare(this.f3046a, dVar.f3046a) != 0 || Float.compare(this.f3047b, dVar.f3047b) != 0 || Float.compare(this.f3048c, dVar.f3048c) != 0 || Float.compare(this.f3049d, dVar.f3049d) != 0 || !h0.b(this.e, dVar.e) || !h0.b(this.f3050f, dVar.f3050f) || !h0.b(this.f3051g, dVar.f3051g) || !h0.b(this.f3052h, dVar.f3052h)) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3052h) + a1.a.g(this.f3051g, a1.a.g(this.f3050f, a1.a.g(this.e, a1.a.b(this.f3049d, a1.a.b(this.f3048c, a1.a.b(this.f3047b, Float.hashCode(this.f3046a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        String str = k.D(this.f3046a) + ", " + k.D(this.f3047b) + ", " + k.D(this.f3048c) + ", " + k.D(this.f3049d);
        long j7 = this.e;
        long j9 = this.f3050f;
        boolean b10 = h0.b(j7, j9);
        long j10 = this.f3051g;
        long j11 = this.f3052h;
        if (b10 && h0.b(j9, j10) && h0.b(j10, j11)) {
            int i10 = (int) (j7 >> 32);
            int i11 = (int) (j7 & 4294967295L);
            if (Float.intBitsToFloat(i10) == Float.intBitsToFloat(i11)) {
                StringBuilder m10 = e2.a.m("RoundRect(rect=", str, ", radius=");
                m10.append(k.D(Float.intBitsToFloat(i10)));
                m10.append(')');
                return m10.toString();
            }
            StringBuilder m11 = e2.a.m("RoundRect(rect=", str, ", x=");
            m11.append(k.D(Float.intBitsToFloat(i10)));
            m11.append(", y=");
            m11.append(k.D(Float.intBitsToFloat(i11)));
            m11.append(')');
            return m11.toString();
        }
        StringBuilder m12 = e2.a.m("RoundRect(rect=", str, ", topLeft=");
        m12.append((Object) h0.G(j7));
        m12.append(", topRight=");
        m12.append((Object) h0.G(j9));
        m12.append(", bottomRight=");
        m12.append((Object) h0.G(j10));
        m12.append(", bottomLeft=");
        m12.append((Object) h0.G(j11));
        m12.append(')');
        return m12.toString();
    }
}
