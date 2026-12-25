package g7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: h, reason: collision with root package name */
    public static final a f3913h = new a(4201, 4096, 1);

    /* renamed from: i, reason: collision with root package name */
    public static final a f3914i = new a(1033, 1024, 1);

    /* renamed from: j, reason: collision with root package name */
    public static final a f3915j;

    /* renamed from: k, reason: collision with root package name */
    public static final a f3916k;

    /* renamed from: l, reason: collision with root package name */
    public static final a f3917l;

    /* renamed from: m, reason: collision with root package name */
    public static final a f3918m;

    /* renamed from: n, reason: collision with root package name */
    public static final a f3919n;

    /* renamed from: o, reason: collision with root package name */
    public static final a f3920o;

    /* renamed from: a, reason: collision with root package name */
    public final int[] f3921a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f3922b;

    /* renamed from: c, reason: collision with root package name */
    public final b f3923c;

    /* renamed from: d, reason: collision with root package name */
    public final b f3924d;
    public final int e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3925f;

    /* renamed from: g, reason: collision with root package name */
    public final int f3926g;

    static {
        a aVar = new a(67, 64, 1);
        f3915j = aVar;
        f3916k = new a(19, 16, 1);
        f3917l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        f3918m = aVar2;
        f3919n = aVar2;
        f3920o = aVar;
    }

    public a(int i10, int i11, int i12) {
        this.f3925f = i10;
        this.e = i11;
        this.f3926g = i12;
        this.f3921a = new int[i11];
        this.f3922b = new int[i11];
        int i13 = 1;
        for (int i14 = 0; i14 < i11; i14++) {
            this.f3921a[i14] = i13;
            i13 *= 2;
            if (i13 >= i11) {
                i13 = (i13 ^ i10) & (i11 - 1);
            }
        }
        for (int i15 = 0; i15 < i11 - 1; i15++) {
            this.f3922b[this.f3921a[i15]] = i15;
        }
        this.f3923c = new b(this, new int[]{0});
        this.f3924d = new b(this, new int[]{1});
    }

    public final b a(int i10, int i11) {
        if (i10 >= 0) {
            if (i11 == 0) {
                return this.f3923c;
            }
            int[] iArr = new int[i10 + 1];
            iArr[0] = i11;
            return new b(this, iArr);
        }
        throw new IllegalArgumentException();
    }

    public final int b(int i10) {
        if (i10 != 0) {
            return this.f3921a[(this.e - this.f3922b[i10]) - 1];
        }
        throw new ArithmeticException();
    }

    public final int c(int i10, int i11) {
        if (i10 != 0 && i11 != 0) {
            int[] iArr = this.f3922b;
            return this.f3921a[(iArr[i10] + iArr[i11]) % (this.e - 1)];
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("GF(0x");
        sb2.append(Integer.toHexString(this.f3925f));
        sb2.append(',');
        return a1.a.o(sb2, this.e, ')');
    }
}
