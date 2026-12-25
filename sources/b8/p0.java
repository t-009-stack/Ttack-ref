package b8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f977a = System.nanoTime();

    /* renamed from: b, reason: collision with root package name */
    public final long f978b;

    /* renamed from: c, reason: collision with root package name */
    public int f979c;

    public p0(double d10) {
        this.f978b = (long) (d10 * 1.0E9d);
    }

    public final boolean a() {
        int i10 = this.f979c + 1;
        this.f979c = i10;
        if ((i10 & 1023) == 0 && System.nanoTime() - this.f977a > this.f978b) {
            return true;
        }
        return false;
    }
}
