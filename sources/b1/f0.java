package b1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class f0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f596a;

    /* renamed from: b, reason: collision with root package name */
    public final y f597b;

    /* renamed from: c, reason: collision with root package name */
    public final long f598c;

    /* renamed from: d, reason: collision with root package name */
    public final long f599d;

    public f0(int i10, int i11, y yVar) {
        this.f596a = i10;
        this.f597b = yVar;
        this.f598c = i10 * 1000000;
        this.f599d = i11 * 1000000;
    }

    @Override // b1.c0
    public final float b(long j7, float f10, float f11, float f12) {
        float f13;
        long j9 = j7 - this.f599d;
        if (j9 < 0) {
            j9 = 0;
        }
        long j10 = this.f598c;
        if (j9 > j10) {
            j9 = j10;
        }
        if (this.f596a == 0) {
            f13 = 1.0f;
        } else {
            f13 = ((float) j9) / ((float) j10);
        }
        float a10 = this.f597b.a(f13);
        return (f11 * a10) + ((1 - a10) * f10);
    }

    @Override // b1.c0
    public final float c(long j7, float f10, float f11, float f12) {
        long j9;
        long j10 = j7 - this.f599d;
        if (j10 < 0) {
            j10 = 0;
        }
        long j11 = this.f598c;
        if (j10 > j11) {
            j9 = j11;
        } else {
            j9 = j10;
        }
        if (j9 == 0) {
            return f12;
        }
        return (b(j9, f10, f11, f12) - b(j9 - 1000000, f10, f11, f12)) * 1000.0f;
    }

    @Override // b1.c0
    public final long d(float f10, float f11, float f12) {
        return this.f599d + this.f598c;
    }
}
