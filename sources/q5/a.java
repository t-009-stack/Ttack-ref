package q5;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f7682a;

    /* renamed from: b, reason: collision with root package name */
    public int f7683b;

    /* renamed from: c, reason: collision with root package name */
    public float f7684c;

    /* renamed from: d, reason: collision with root package name */
    public float f7685d;
    public long e;

    /* renamed from: f, reason: collision with root package name */
    public long f7686f;

    /* renamed from: g, reason: collision with root package name */
    public long f7687g;

    /* renamed from: h, reason: collision with root package name */
    public float f7688h;

    /* renamed from: i, reason: collision with root package name */
    public int f7689i;

    public final float a(long j7) {
        long j9 = this.e;
        if (j7 < j9) {
            return 0.0f;
        }
        long j10 = this.f7687g;
        if (j10 >= 0 && j7 >= j10) {
            float f10 = this.f7688h;
            return (d.b(((float) (j7 - j10)) / this.f7689i, 0.0f, 1.0f) * f10) + (1.0f - f10);
        }
        return d.b(((float) (j7 - j9)) / this.f7682a, 0.0f, 1.0f) * 0.5f;
    }
}
