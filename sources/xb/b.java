package xb;

import java.lang.reflect.Array;
import l5.a0;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class b extends a0 {
    public static final long[][] S = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 4, 256);
    public long R;

    static {
        for (int i10 = 0; i10 < 4; i10++) {
            for (int i11 = 0; i11 < 256; i11++) {
                long j7 = i10 == 0 ? i11 : S[i10 - 1][i11];
                for (int i12 = 0; i12 < 8; i12++) {
                    if ((j7 & 1) == 1) {
                        j7 = (j7 >>> 1) ^ (-3932672073523589310L);
                    } else {
                        j7 >>>= 1;
                    }
                }
                S[i10][i11] = j7;
            }
        }
    }

    @Override // l5.a0
    public final byte[] a() {
        byte[] bArr = {(byte) (~this.R), (byte) (r2 >>> 8), (byte) (r2 >>> 16), (byte) (r2 >>> 24), (byte) (r2 >>> 32), (byte) (r2 >>> 40), (byte) (r2 >>> 48), (byte) (r2 >>> 56)};
        this.R = -1L;
        return bArr;
    }

    @Override // l5.a0
    public final void f(byte[] bArr, int i10, int i11) {
        long[][] jArr;
        int i12 = i11 + i10;
        int i13 = i12 - 3;
        while (true) {
            jArr = S;
            if (i10 >= i13) {
                break;
            }
            long j7 = this.R;
            int i14 = (int) j7;
            this.R = jArr[0][((i14 >>> 24) & 255) ^ (bArr[i10 + 3] & 255)] ^ (((j7 >>> 32) ^ (jArr[3][(i14 & 255) ^ (bArr[i10] & 255)] ^ jArr[2][((i14 >>> 8) & 255) ^ (bArr[i10 + 1] & 255)])) ^ jArr[1][((i14 >>> 16) & 255) ^ (bArr[i10 + 2] & 255)]);
            i10 += 4;
        }
        while (i10 < i12) {
            long[] jArr2 = jArr[0];
            int i15 = i10 + 1;
            int i16 = bArr[i10] & 255;
            long j9 = this.R;
            this.R = (j9 >>> 8) ^ jArr2[i16 ^ (((int) j9) & 255)];
            i10 = i15;
        }
    }
}
