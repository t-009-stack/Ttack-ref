package y7;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class q0 {

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f10146g = new byte[0];

    /* renamed from: a, reason: collision with root package name */
    public byte[] f10147a = f10146g;

    /* renamed from: b, reason: collision with root package name */
    public int f10148b;

    /* renamed from: c, reason: collision with root package name */
    public int f10149c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f10150d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public int f10151f;

    public final void a() {
        long f10 = f();
        if (f10 >= 0) {
            int i10 = this.f10149c;
            int i11 = this.f10148b;
            if (f10 <= i10 - i11) {
                this.e = i11;
                int i12 = i11 + ((int) f10);
                this.f10148b = i12;
                this.f10151f = i12;
                return;
            }
        }
        this.f10150d = true;
        int i13 = this.f10149c;
        this.f10148b = i13;
        this.e = i13;
        this.f10151f = i13;
    }

    public final long b(int i10) {
        int i11 = this.f10149c;
        long j7 = 0;
        if (i11 - this.f10148b < i10) {
            this.f10150d = true;
            this.f10148b = i11;
            return 0L;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            j7 |= (this.f10147a[this.f10148b + i12] & 255) << (i12 * 8);
        }
        this.f10148b += i10;
        return j7;
    }

    public final boolean c() {
        if (this.f10148b < this.f10149c) {
            return true;
        }
        return false;
    }

    public final void d(byte[] bArr, int i10, int i11) {
        s8.j.f("data", bArr);
        this.f10147a = bArr;
        this.f10148b = i10;
        this.f10149c = i11;
        this.f10150d = false;
    }

    public final void e(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 5) {
                        this.f10150d = true;
                        this.f10148b = this.f10149c;
                        return;
                    } else {
                        b(4);
                        return;
                    }
                }
                a();
                return;
            }
            b(8);
            return;
        }
        f();
    }

    public final long f() {
        int i10;
        byte[] bArr = this.f10147a;
        int i11 = 0;
        long j7 = 0;
        while (true) {
            int i12 = this.f10148b;
            i10 = this.f10149c;
            if (i12 >= i10 || i11 >= 64) {
                break;
            }
            this.f10148b = i12 + 1;
            j7 |= (r6 & Byte.MAX_VALUE) << i11;
            if (bArr[i12] >= 0) {
                return j7;
            }
            i11 += 7;
        }
        this.f10150d = true;
        this.f10148b = i10;
        return 0L;
    }
}
