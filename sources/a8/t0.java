package a8;

import com.github.luben.zstd.BuildConfig;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f251a;

    /* renamed from: b, reason: collision with root package name */
    public int f252b;

    public /* synthetic */ t0(int i10, byte[] bArr) {
        this.f252b = i10;
        this.f251a = bArr;
    }

    public byte[] a() {
        return d((g() << 8) | g());
    }

    public int b() {
        int i10 = this.f252b;
        byte[] bArr = this.f251a;
        if (i10 < bArr.length) {
            this.f252b = i10 + 1;
            return bArr[i10] & 255;
        }
        throw new b8.a1("index value", (Exception) null);
    }

    public int c() {
        return this.f251a.length - this.f252b;
    }

    public byte[] d(int i10) {
        if (i10 >= 0 && i10 <= c()) {
            int i11 = this.f252b + i10;
            this.f252b = i11;
            return d8.l.Z(this.f251a, i11 - i10, i11);
        }
        throw new Exception("short");
    }

    public int e() {
        long h6 = h();
        int length = this.f251a.length;
        int i10 = this.f252b;
        if (h6 <= length - i10) {
            int i11 = (int) h6;
            this.f252b = i10 + i11;
            return i11;
        }
        throw new b8.a1("index text", (Exception) null);
    }

    public long f() {
        long j7 = 0;
        for (int i10 = 0; i10 < 4; i10++) {
            j7 = (j7 << 8) | g();
        }
        return j7;
    }

    public int g() {
        if (c() >= 1) {
            int i10 = this.f252b;
            this.f252b = i10 + 1;
            return this.f251a[i10] & 255;
        }
        throw new Exception("short");
    }

    public long h() {
        long j7 = 0;
        int i10 = 0;
        while (true) {
            int b10 = b();
            if (i10 < 56) {
                j7 |= (b10 & 127) << i10;
                if (b10 < 128) {
                    return j7;
                }
                i10 += 7;
            } else {
                throw new b8.a1("index number", (Exception) null);
            }
        }
    }

    public t0(int i10) {
        if (i10 >= 1 && i10 <= 256) {
            this.f252b = i10;
            this.f251a = new byte[i10];
            return;
        }
        throw new IllegalArgumentException(s.y.c(i10, "Invalid distance: "));
    }

    public t0(byte[] bArr, int i10) {
        this.f251a = bArr;
        this.f252b = i10;
    }

    public t0(int i10, boolean z3, byte[] bArr) {
        switch (i10) {
            case BuildConfig.VERSION_CODE /* 1 */:
                this.f251a = bArr;
                this.f252b = 0;
                return;
            default:
                s8.j.f("d", bArr);
                this.f251a = bArr;
                return;
        }
    }
}
