package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f9980a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9981b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9982c;

    /* renamed from: d, reason: collision with root package name */
    public final double f9983d;
    public final double e;

    /* renamed from: f, reason: collision with root package name */
    public final double f9984f;

    /* renamed from: g, reason: collision with root package name */
    public String f9985g;

    /* renamed from: h, reason: collision with root package name */
    public String f9986h;

    /* renamed from: i, reason: collision with root package name */
    public Object f9987i = d8.v.P;

    public d0(int i10, int i11, int i12, double d10, double d11, double d12) {
        this.f9980a = i10;
        this.f9981b = i11;
        this.f9982c = i12;
        this.f9983d = d10;
        this.e = d11;
        this.f9984f = d12;
    }

    public final String a() {
        int i10 = this.f9981b;
        if (i10 != 0 && (i10 != 1 || this.f9985g != null)) {
            String str = this.f9985g;
            if (str == null) {
                return this.f9986h;
            }
            return str;
        }
        String str2 = this.f9986h;
        if (str2 == null) {
            return this.f9985g;
        }
        return str2;
    }

    public final boolean b() {
        if ((this.f9982c & 16) != 0) {
            return true;
        }
        return false;
    }
}
