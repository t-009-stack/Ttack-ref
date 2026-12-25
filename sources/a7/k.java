package a7;

import s.y;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class k extends h {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f147c;

    /* renamed from: d, reason: collision with root package name */
    public final int f148d;
    public final int e;

    public k(int i10, int i11, int i12, byte[] bArr, int i13) {
        super(i12, i13);
        if (i12 <= i10 && i13 <= i11) {
            this.f147c = bArr;
            this.f148d = i10;
            this.e = i11;
            return;
        }
        throw new IllegalArgumentException("Crop rectangle does not fit within image data.");
    }

    @Override // a7.h
    public final byte[] a() {
        byte[] bArr = this.f147c;
        int i10 = this.f142a;
        int i11 = this.f143b;
        int i12 = this.f148d;
        if (i10 == i12 && i11 == this.e) {
            return bArr;
        }
        int i13 = i10 * i11;
        byte[] bArr2 = new byte[i13];
        if (i10 == i12) {
            System.arraycopy(bArr, 0, bArr2, 0, i13);
            return bArr2;
        }
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            System.arraycopy(bArr, i14, bArr2, i15 * i10, i10);
            i14 += i12;
        }
        return bArr2;
    }

    @Override // a7.h
    public final byte[] b(int i10, byte[] bArr) {
        if (i10 >= 0 && i10 < this.f143b) {
            int i11 = this.f142a;
            if (bArr == null || bArr.length < i11) {
                bArr = new byte[i11];
            }
            System.arraycopy(this.f147c, i10 * this.f148d, bArr, 0, i11);
            return bArr;
        }
        throw new IllegalArgumentException(y.c(i10, "Requested row is outside the image: "));
    }
}
