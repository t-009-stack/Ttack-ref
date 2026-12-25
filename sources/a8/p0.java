package a8;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f245a;

    /* renamed from: b, reason: collision with root package name */
    public int f246b;

    /* renamed from: c, reason: collision with root package name */
    public int f247c;

    public p0(byte[] bArr) {
        this.f245a = bArr;
    }

    public void a(byte[] bArr) {
        byte[] bArr2;
        int i10 = this.f247c;
        int length = bArr.length + i10;
        byte[] bArr3 = this.f245a;
        if (length > bArr3.length) {
            int i11 = this.f246b;
            int i12 = i10 - i11;
            if (bArr.length + i12 > bArr3.length / 2) {
                bArr2 = new byte[(bArr.length + i12) * 2];
            } else {
                bArr2 = bArr3;
            }
            d8.l.R(0, i11, i10, bArr3, bArr2);
            this.f245a = bArr2;
            this.f246b = 0;
            this.f247c = i12;
        }
        d8.l.X(bArr, this.f247c, 0, this.f245a, 0, 12);
        this.f247c += bArr.length;
    }

    public int b() {
        return ((this.f245a.length - this.f246b) * 8) - this.f247c;
    }

    public int c(int i10) {
        byte[] bArr = this.f245a;
        if (i10 >= 1 && i10 <= 32 && i10 <= b()) {
            int i11 = this.f247c;
            int i12 = 0;
            if (i11 > 0) {
                int i13 = 8 - i11;
                int min = Math.min(i10, i13);
                int i14 = i13 - min;
                int i15 = this.f246b;
                int i16 = (((255 >> (8 - min)) << i14) & bArr[i15]) >> i14;
                i10 -= min;
                int i17 = this.f247c + min;
                this.f247c = i17;
                if (i17 == 8) {
                    this.f247c = 0;
                    this.f246b = i15 + 1;
                }
                i12 = i16;
            }
            if (i10 > 0) {
                while (i10 >= 8) {
                    int i18 = i12 << 8;
                    int i19 = this.f246b;
                    int i20 = i18 | (bArr[i19] & 255);
                    this.f246b = i19 + 1;
                    i10 -= 8;
                    i12 = i20;
                }
                if (i10 > 0) {
                    int i21 = 8 - i10;
                    int i22 = ((bArr[this.f246b] & ((255 >> i21) << i21)) >> i21) | (i12 << i10);
                    this.f247c += i10;
                    return i22;
                }
            }
            return i12;
        }
        throw new IllegalArgumentException(String.valueOf(i10));
    }

    public void d(int i10) {
        int i11 = this.f246b + i10;
        this.f246b = i11;
        if (i11 >= this.f247c) {
            this.f246b = 0;
            this.f247c = 0;
            if (this.f245a.length > 65536) {
                this.f245a = new byte[1024];
            }
        }
    }

    public p0() {
        this.f245a = new byte[1024];
    }
}
