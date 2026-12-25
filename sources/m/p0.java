package m;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public int f6425a;

    /* renamed from: b, reason: collision with root package name */
    public int f6426b;

    /* renamed from: c, reason: collision with root package name */
    public int f6427c;

    /* renamed from: d, reason: collision with root package name */
    public int f6428d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f6429f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f6430g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f6431h;

    public final void a(int i10, int i11) {
        this.f6427c = i10;
        this.f6428d = i11;
        this.f6431h = true;
        if (this.f6430g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f6425a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f6426b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f6425a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f6426b = i11;
        }
    }
}
