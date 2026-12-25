package ra;

import java.security.SecureRandom;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class h extends f2.f {
    public final byte[] V;

    public h(SecureRandom secureRandom) {
        super(true);
        byte[] bArr = new byte[32];
        this.V = bArr;
        if (bArr.length == 32) {
            secureRandom.nextBytes(bArr);
            if (bArr.length != 32) {
                throw new IllegalArgumentException("k");
            }
            bArr[0] = (byte) (bArr[0] & 248);
            byte b10 = (byte) (bArr[31] & Byte.MAX_VALUE);
            bArr[31] = b10;
            bArr[31] = (byte) (b10 | 64);
            return;
        }
        throw new IllegalArgumentException("k");
    }

    public final i L() {
        byte[] bArr = new byte[32];
        int[] iArr = new int[10];
        int[] iArr2 = new int[10];
        byte[] bArr2 = new byte[32];
        ua.b.t(this.V, bArr2);
        cc.a aVar = new cc.a(11);
        ua.b.v(bArr2, aVar);
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[10];
        int[] iArr5 = new int[10];
        int[] iArr6 = new int[10];
        ta.a.v((int[]) aVar.f1400a, iArr4);
        ta.a.v((int[]) aVar.f1401b, iArr5);
        ta.a.v((int[]) aVar.f1402c, iArr6);
        ta.a.p(iArr4, iArr5, iArr3);
        ta.a.w(iArr4, iArr5, iArr4);
        ta.a.p(iArr4, iArr6, iArr4);
        ta.a.v(iArr6, iArr6);
        ta.a.p(iArr3, ua.b.f8971h, iArr3);
        ta.a.a(iArr3, iArr6, iArr3);
        ta.a.a(iArr3, iArr4, iArr3);
        ta.a.r(iArr3);
        ta.a.r(iArr5);
        ta.a.r(iArr6);
        if ((ta.a.n(iArr3) & (~ta.a.n(iArr5)) & (~ta.a.n(iArr6))) != 0) {
            ta.a.e(0, 0, (int[]) aVar.f1401b, iArr);
            ta.a.e(0, 0, (int[]) aVar.f1402c, iArr2);
            ta.a.b(iArr2, iArr, iArr, iArr2);
            ta.a.m(iArr2, iArr2);
            ta.a.p(iArr, iArr2, iArr);
            ta.a.r(iArr);
            ta.a.j(0, 0, bArr, iArr);
            ta.a.j(5, 16, bArr, iArr);
            return new i(bArr);
        }
        throw new IllegalStateException();
    }

    public final void M(i iVar, byte[] bArr) {
        byte[] bArr2 = new byte[32];
        System.arraycopy(iVar.V, 0, bArr2, 0, 32);
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            int i11 = i10 * 4;
            byte[] bArr3 = this.V;
            iArr[i10] = ((bArr3[i11 + 2] & 255) << 16) | (bArr3[i11] & 255) | ((bArr3[i11 + 1] & 255) << 8) | (bArr3[i11 + 3] << 24);
        }
        iArr[0] = iArr[0] & (-8);
        int i12 = iArr[7] & Integer.MAX_VALUE;
        iArr[7] = i12;
        iArr[7] = i12 | 1073741824;
        int[] iArr2 = new int[10];
        ta.a.g(0, 0, bArr2, iArr2);
        ta.a.g(16, 5, bArr2, iArr2);
        iArr2[9] = iArr2[9] & 16777215;
        int[] iArr3 = new int[10];
        ta.a.e(0, 0, iArr2, iArr3);
        int[] iArr4 = new int[10];
        boolean z3 = true;
        iArr4[0] = 1;
        int[] iArr5 = new int[10];
        iArr5[0] = 1;
        int[] iArr6 = new int[10];
        int[] iArr7 = new int[10];
        int[] iArr8 = new int[10];
        int i13 = 254;
        int i14 = 1;
        while (true) {
            ta.a.b(iArr5, iArr6, iArr7, iArr5);
            ta.a.b(iArr3, iArr4, iArr6, iArr3);
            ta.a.p(iArr7, iArr3, iArr7);
            ta.a.p(iArr5, iArr6, iArr5);
            ta.a.v(iArr6, iArr6);
            ta.a.v(iArr3, iArr3);
            ta.a.w(iArr6, iArr3, iArr8);
            ta.a.o(iArr8, iArr4);
            ta.a.a(iArr4, iArr3, iArr4);
            ta.a.p(iArr4, iArr8, iArr4);
            ta.a.p(iArr3, iArr6, iArr3);
            ta.a.b(iArr7, iArr5, iArr5, iArr6);
            ta.a.v(iArr5, iArr5);
            ta.a.v(iArr6, iArr6);
            ta.a.p(iArr6, iArr2, iArr6);
            boolean z10 = z3;
            int i15 = i13 - 1;
            int i16 = (iArr[i15 >>> 5] >>> (i15 & 31)) & 1;
            int i17 = i14 ^ i16;
            ta.a.f(i17, iArr3, iArr5);
            ta.a.f(i17, iArr4, iArr6);
            if (i15 < 3) {
                break;
            }
            i14 = i16;
            i13 = i15;
            z3 = z10;
        }
        for (int i18 = 0; i18 < 3; i18++) {
            int[] iArr9 = new int[10];
            int[] iArr10 = new int[10];
            ta.a.b(iArr3, iArr4, iArr9, iArr10);
            ta.a.v(iArr9, iArr9);
            ta.a.v(iArr10, iArr10);
            ta.a.p(iArr9, iArr10, iArr3);
            ta.a.w(iArr9, iArr10, iArr9);
            ta.a.o(iArr9, iArr4);
            ta.a.a(iArr4, iArr10, iArr4);
            ta.a.p(iArr4, iArr9, iArr4);
        }
        ta.a.m(iArr4, iArr4);
        ta.a.p(iArr3, iArr4, iArr3);
        ta.a.r(iArr3);
        ta.a.j(0, 0, bArr, iArr3);
        ta.a.j(5, 16, bArr, iArr3);
        int i19 = 0;
        for (int i20 = 0; i20 < 32; i20++) {
            i19 |= bArr[i20];
        }
        if (i19 == 0) {
            throw new IllegalStateException("X25519 agreement failed");
        }
    }

    public h(byte[] bArr) {
        super(true);
        byte[] bArr2 = new byte[32];
        this.V = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, 32);
    }
}
