package k3;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class e {

    /* renamed from: k, reason: collision with root package name */
    public static int f5783k;

    /* renamed from: l, reason: collision with root package name */
    public static final e0.g f5784l = new e0.g(14);

    /* renamed from: a, reason: collision with root package name */
    public final String f5785a;

    /* renamed from: b, reason: collision with root package name */
    public final float f5786b;

    /* renamed from: c, reason: collision with root package name */
    public final float f5787c;

    /* renamed from: d, reason: collision with root package name */
    public final float f5788d;
    public final float e;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f5789f;

    /* renamed from: g, reason: collision with root package name */
    public final long f5790g;

    /* renamed from: h, reason: collision with root package name */
    public final int f5791h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f5792i;

    /* renamed from: j, reason: collision with root package name */
    public final int f5793j;

    public e(String str, float f10, float f11, float f12, float f13, f0 f0Var, long j7, int i10, boolean z3) {
        int i11;
        synchronized (f5784l) {
            i11 = f5783k;
            f5783k = i11 + 1;
        }
        this.f5785a = str;
        this.f5786b = f10;
        this.f5787c = f11;
        this.f5788d = f12;
        this.e = f13;
        this.f5789f = f0Var;
        this.f5790g = j7;
        this.f5791h = i10;
        this.f5792i = z3;
        this.f5793j = i11;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e) {
                e eVar = (e) obj;
                if (s8.j.b(this.f5785a, eVar.f5785a) && u4.f.b(this.f5786b, eVar.f5786b) && u4.f.b(this.f5787c, eVar.f5787c) && this.f5788d == eVar.f5788d && this.e == eVar.e && this.f5789f.equals(eVar.f5789f) && f3.s.c(this.f5790g, eVar.f5790g) && this.f5791h == eVar.f5791h && this.f5792i == eVar.f5792i) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = (this.f5789f.hashCode() + a1.a.b(this.e, a1.a.b(this.f5788d, a1.a.b(this.f5787c, a1.a.b(this.f5786b, this.f5785a.hashCode() * 31, 31), 31), 31), 31)) * 31;
        int i10 = f3.s.f3587h;
        return Boolean.hashCode(this.f5792i) + a1.a.c(this.f5791h, a1.a.g(this.f5790g, hashCode, 31), 31);
    }
}
