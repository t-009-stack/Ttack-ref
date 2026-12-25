package n1;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f6708a;

    /* renamed from: b, reason: collision with root package name */
    public long f6709b;

    public final long a() {
        if (this.f6708a) {
            return Long.MAX_VALUE;
        }
        return Math.max(0L, this.f6709b - System.nanoTime());
    }
}
