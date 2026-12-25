package f3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class s {

    /* renamed from: b, reason: collision with root package name */
    public static final long f3582b = y.d(4278190080L);

    /* renamed from: c, reason: collision with root package name */
    public static final long f3583c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f3584d;
    public static final long e;

    /* renamed from: f, reason: collision with root package name */
    public static final long f3585f;

    /* renamed from: g, reason: collision with root package name */
    public static final long f3586g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f3587h = 0;

    /* renamed from: a, reason: collision with root package name */
    public final long f3588a;

    static {
        y.d(4282664004L);
        y.d(4287137928L);
        y.d(4291611852L);
        f3583c = y.d(4294967295L);
        f3584d = y.d(4294901760L);
        y.d(4278255360L);
        e = y.d(4278190335L);
        y.d(4294967040L);
        y.d(4278255615L);
        y.d(4294902015L);
        f3585f = y.c(0);
        f3586g = y.b(0.0f, 0.0f, 0.0f, 0.0f, g3.d.f3833u);
    }

    public /* synthetic */ s(long j7) {
        this.f3588a = j7;
    }

    public static final long a(long j7, g3.c cVar) {
        g3.g gVar;
        g3.c f10 = f(j7);
        int i10 = f10.f3813c;
        int i11 = cVar.f3813c;
        if ((i10 | i11) < 0) {
            gVar = g3.j.e(f10, cVar);
        } else {
            y0.w wVar = g3.h.f3844a;
            int i12 = i10 | (i11 << 6);
            Object b10 = wVar.b(i12);
            if (b10 == null) {
                b10 = g3.j.e(f10, cVar);
                wVar.i(i12, b10);
            }
            gVar = (g3.g) b10;
        }
        return gVar.a(j7);
    }

    public static long b(float f10, long j7) {
        return y.b(h(j7), g(j7), e(j7), f10, f(j7));
    }

    public static final boolean c(long j7, long j9) {
        if (j7 == j9) {
            return true;
        }
        return false;
    }

    public static final float d(long j7) {
        float C;
        float f10;
        if ((63 & j7) == 0) {
            C = (float) a.a.C((j7 >>> 56) & 255);
            f10 = 255.0f;
        } else {
            C = (float) a.a.C((j7 >>> 6) & 1023);
            f10 = 1023.0f;
        }
        return C / f10;
    }

    public static final float e(long j7) {
        int i10;
        int i11;
        int i12;
        if ((63 & j7) == 0) {
            return ((float) a.a.C((j7 >>> 32) & 255)) / 255.0f;
        }
        short s10 = (short) ((j7 >>> 16) & 65535);
        int i13 = 32768 & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 == 0) {
            if (i15 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - v.f3591a;
                if (i13 == 0) {
                    return intBitsToFloat;
                }
                return -intBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        } else {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final g3.c f(long j7) {
        float[] fArr = g3.d.f3814a;
        return g3.d.f3837y[(int) (j7 & 63)];
    }

    public static final float g(long j7) {
        int i10;
        int i11;
        int i12;
        if ((63 & j7) == 0) {
            return ((float) a.a.C((j7 >>> 40) & 255)) / 255.0f;
        }
        short s10 = (short) ((j7 >>> 32) & 65535);
        int i13 = 32768 & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 == 0) {
            if (i15 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - v.f3591a;
                if (i13 == 0) {
                    return intBitsToFloat;
                }
                return -intBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        } else {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static final float h(long j7) {
        int i10;
        int i11;
        int i12;
        if ((63 & j7) == 0) {
            return ((float) a.a.C((j7 >>> 48) & 255)) / 255.0f;
        }
        short s10 = (short) ((j7 >>> 48) & 65535);
        int i13 = 32768 & s10;
        int i14 = ((65535 & s10) >>> 10) & 31;
        int i15 = s10 & 1023;
        if (i14 == 0) {
            if (i15 != 0) {
                float intBitsToFloat = Float.intBitsToFloat(i15 + 1056964608) - v.f3591a;
                if (i13 == 0) {
                    return intBitsToFloat;
                }
                return -intBitsToFloat;
            }
            i12 = 0;
            i11 = 0;
        } else {
            int i16 = i15 << 13;
            if (i14 == 31) {
                i10 = 255;
                if (i16 != 0) {
                    i16 |= 4194304;
                }
            } else {
                i10 = i14 + 112;
            }
            int i17 = i10;
            i11 = i16;
            i12 = i17;
        }
        return Float.intBitsToFloat((i12 << 23) | (i13 << 16) | i11);
    }

    public static String i(long j7) {
        StringBuilder sb2 = new StringBuilder("Color(");
        sb2.append(h(j7));
        sb2.append(", ");
        sb2.append(g(j7));
        sb2.append(", ");
        sb2.append(e(j7));
        sb2.append(", ");
        sb2.append(d(j7));
        sb2.append(", ");
        return e2.a.k(sb2, f(j7).f3811a, ')');
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            if (this.f3588a != ((s) obj).f3588a) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3588a);
    }

    public final String toString() {
        return i(this.f3588a);
    }
}
