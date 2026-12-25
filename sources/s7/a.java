package s7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {
    public static final a e = new a();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f8502a = new int[929];

    /* renamed from: b, reason: collision with root package name */
    public final int[] f8503b = new int[929];

    /* renamed from: c, reason: collision with root package name */
    public final l0.a f8504c;

    /* renamed from: d, reason: collision with root package name */
    public final l0.a f8505d;

    public a() {
        int i10 = 1;
        for (int i11 = 0; i11 < 929; i11++) {
            this.f8502a[i11] = i10;
            i10 = (i10 * 3) % 929;
        }
        for (int i12 = 0; i12 < 928; i12++) {
            this.f8503b[this.f8502a[i12]] = i12;
        }
        this.f8504c = new l0.a(this, new int[]{0});
        this.f8505d = new l0.a(this, new int[]{1});
    }

    public final int a(int i10, int i11) {
        return (i10 + i11) % 929;
    }

    public final int b(int i10) {
        if (i10 != 0) {
            return this.f8502a[928 - this.f8503b[i10]];
        }
        throw new ArithmeticException();
    }

    public final int c(int i10, int i11) {
        if (i10 != 0 && i11 != 0) {
            int[] iArr = this.f8503b;
            return this.f8502a[(iArr[i10] + iArr[i11]) % 928];
        }
        return 0;
    }
}
