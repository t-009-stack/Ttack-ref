package ma;

import f2.h;
import wa.e;

/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a {

    /* renamed from: j, reason: collision with root package name */
    public static final int[] f6662j;

    /* renamed from: a, reason: collision with root package name */
    public int f6663a;

    /* renamed from: b, reason: collision with root package name */
    public int f6664b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f6665c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f6666d;
    public byte[] e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f6667f;

    /* renamed from: g, reason: collision with root package name */
    public int f6668g;

    /* renamed from: h, reason: collision with root package name */
    public int f6669h;

    /* renamed from: i, reason: collision with root package name */
    public int f6670i;

    static {
        byte[] a10 = e.a("expand 16-byte kexpand 32-byte k");
        int[] iArr = new int[8];
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            iArr[i11] = h.b0(i10, a10);
            i10 += 4;
        }
        f6662j = iArr;
        e.a("expand 32-byte k");
        e.a("expand 16-byte k");
    }

    public final void a(byte[] bArr) {
        int i10 = this.f6663a;
        int[] iArr = this.f6665c;
        int[] iArr2 = this.f6666d;
        int i11 = 16;
        if (iArr.length == 16) {
            if (iArr2.length == 16) {
                if (i10 % 2 == 0) {
                    int i12 = iArr[0];
                    int i13 = iArr[1];
                    int i14 = iArr[2];
                    char c10 = 3;
                    int i15 = iArr[3];
                    char c11 = 4;
                    int i16 = iArr[4];
                    char c12 = 5;
                    int i17 = iArr[5];
                    int i18 = iArr[6];
                    int i19 = 7;
                    int i20 = iArr[7];
                    int i21 = 8;
                    int i22 = iArr[8];
                    int i23 = iArr[9];
                    int i24 = iArr[10];
                    int i25 = iArr[11];
                    int i26 = 12;
                    int i27 = iArr[12];
                    int i28 = iArr[13];
                    int i29 = iArr[14];
                    int i30 = iArr[15];
                    while (i10 > 0) {
                        int i31 = i12 + i16;
                        char c13 = c10;
                        int rotateLeft = Integer.rotateLeft(i27 ^ i31, i11);
                        int i32 = i22 + rotateLeft;
                        int rotateLeft2 = Integer.rotateLeft(i16 ^ i32, i26);
                        int i33 = i31 + rotateLeft2;
                        int rotateLeft3 = Integer.rotateLeft(rotateLeft ^ i33, i21);
                        int i34 = i32 + rotateLeft3;
                        int rotateLeft4 = Integer.rotateLeft(rotateLeft2 ^ i34, i19);
                        int i35 = i13 + i17;
                        char c14 = c11;
                        int rotateLeft5 = Integer.rotateLeft(i28 ^ i35, i11);
                        int i36 = i23 + rotateLeft5;
                        int rotateLeft6 = Integer.rotateLeft(i17 ^ i36, i26);
                        int i37 = i35 + rotateLeft6;
                        int rotateLeft7 = Integer.rotateLeft(rotateLeft5 ^ i37, i21);
                        int i38 = i36 + rotateLeft7;
                        int rotateLeft8 = Integer.rotateLeft(rotateLeft6 ^ i38, i19);
                        int i39 = i14 + i18;
                        char c15 = c12;
                        int rotateLeft9 = Integer.rotateLeft(i29 ^ i39, i11);
                        int i40 = i24 + rotateLeft9;
                        int rotateLeft10 = Integer.rotateLeft(i18 ^ i40, i26);
                        int i41 = i39 + rotateLeft10;
                        int rotateLeft11 = Integer.rotateLeft(rotateLeft9 ^ i41, i21);
                        int i42 = i40 + rotateLeft11;
                        int rotateLeft12 = Integer.rotateLeft(rotateLeft10 ^ i42, i19);
                        int i43 = i15 + i20;
                        int rotateLeft13 = Integer.rotateLeft(i30 ^ i43, 16);
                        int i44 = i25 + rotateLeft13;
                        int rotateLeft14 = Integer.rotateLeft(i20 ^ i44, i26);
                        int i45 = i43 + rotateLeft14;
                        int rotateLeft15 = Integer.rotateLeft(rotateLeft13 ^ i45, 8);
                        int i46 = i44 + rotateLeft15;
                        int rotateLeft16 = Integer.rotateLeft(rotateLeft14 ^ i46, 7);
                        int i47 = i33 + rotateLeft8;
                        int rotateLeft17 = Integer.rotateLeft(rotateLeft15 ^ i47, 16);
                        int i48 = i42 + rotateLeft17;
                        int rotateLeft18 = Integer.rotateLeft(rotateLeft8 ^ i48, 12);
                        i12 = i47 + rotateLeft18;
                        i30 = Integer.rotateLeft(rotateLeft17 ^ i12, 8);
                        i24 = i48 + i30;
                        i17 = Integer.rotateLeft(rotateLeft18 ^ i24, 7);
                        int i49 = i37 + rotateLeft12;
                        int rotateLeft19 = Integer.rotateLeft(rotateLeft3 ^ i49, 16);
                        int i50 = i46 + rotateLeft19;
                        int rotateLeft20 = Integer.rotateLeft(rotateLeft12 ^ i50, 12);
                        i13 = i49 + rotateLeft20;
                        i27 = Integer.rotateLeft(rotateLeft19 ^ i13, 8);
                        i25 = i50 + i27;
                        i18 = Integer.rotateLeft(rotateLeft20 ^ i25, 7);
                        int i51 = i41 + rotateLeft16;
                        int rotateLeft21 = Integer.rotateLeft(rotateLeft7 ^ i51, 16);
                        int i52 = i34 + rotateLeft21;
                        int rotateLeft22 = Integer.rotateLeft(rotateLeft16 ^ i52, 12);
                        i14 = i51 + rotateLeft22;
                        i28 = Integer.rotateLeft(rotateLeft21 ^ i14, 8);
                        i22 = i52 + i28;
                        i20 = Integer.rotateLeft(rotateLeft22 ^ i22, 7);
                        int i53 = i45 + rotateLeft4;
                        int rotateLeft23 = Integer.rotateLeft(rotateLeft11 ^ i53, 16);
                        int i54 = i38 + rotateLeft23;
                        int rotateLeft24 = Integer.rotateLeft(rotateLeft4 ^ i54, 12);
                        i15 = i53 + rotateLeft24;
                        i29 = Integer.rotateLeft(rotateLeft23 ^ i15, 8);
                        i23 = i54 + i29;
                        i16 = Integer.rotateLeft(rotateLeft24 ^ i23, 7);
                        i10 -= 2;
                        i11 = 16;
                        c10 = c13;
                        c11 = c14;
                        c12 = c15;
                        i19 = 7;
                        i21 = 8;
                        i26 = 12;
                    }
                    char c16 = c10;
                    char c17 = c11;
                    char c18 = c12;
                    iArr2[0] = i12 + iArr[0];
                    iArr2[1] = i13 + iArr[1];
                    iArr2[2] = i14 + iArr[2];
                    iArr2[c16] = i15 + iArr[c16];
                    iArr2[c17] = i16 + iArr[c17];
                    iArr2[c18] = i17 + iArr[c18];
                    iArr2[6] = i18 + iArr[6];
                    iArr2[7] = i20 + iArr[7];
                    iArr2[8] = i22 + iArr[8];
                    iArr2[9] = i23 + iArr[9];
                    iArr2[10] = i24 + iArr[10];
                    iArr2[11] = i25 + iArr[11];
                    iArr2[12] = i27 + iArr[12];
                    iArr2[13] = i28 + iArr[13];
                    iArr2[14] = i29 + iArr[14];
                    iArr2[15] = i30 + iArr[15];
                    int i55 = 0;
                    for (int i56 : iArr2) {
                        h.Z(bArr, i56, i55);
                        i55 += 4;
                    }
                    return;
                }
                throw new IllegalArgumentException("Number of rounds must be even");
            }
            throw new IllegalArgumentException();
        }
        throw new IllegalArgumentException();
    }

    public final int b(int i10, int i11, int i12, byte[] bArr, byte[] bArr2) {
        if (this.f6667f) {
            if (i10 + i11 <= bArr.length) {
                if (i12 + i11 <= bArr2.length) {
                    int i13 = this.f6668g + i11;
                    this.f6668g = i13;
                    if (i13 < i11 && i13 >= 0) {
                        int i14 = this.f6669h + 1;
                        this.f6669h = i14;
                        if (i14 == 0) {
                            int i15 = this.f6670i + 1;
                            this.f6670i = i15;
                            if ((i15 & 32) != 0) {
                                throw new RuntimeException("2^70 byte limit per IV would be exceeded; Change IV");
                            }
                        }
                    }
                    for (int i16 = 0; i16 < i11; i16++) {
                        byte[] bArr3 = this.e;
                        int i17 = this.f6664b;
                        bArr2[i16 + i12] = (byte) (bArr3[i17] ^ bArr[i16 + i10]);
                        int i18 = (i17 + 1) & 63;
                        this.f6664b = i18;
                        if (i18 == 0) {
                            int[] iArr = this.f6665c;
                            int i19 = iArr[12] + 1;
                            iArr[12] = i19;
                            if (i19 != 0) {
                                a(bArr3);
                            } else {
                                throw new IllegalStateException("attempt to increase counter past 2^32.");
                            }
                        }
                    }
                    return i11;
                }
                throw new RuntimeException("output buffer too short");
            }
            throw new RuntimeException("input buffer too short");
        }
        throw new IllegalStateException("ChaCha7539 not initialised");
    }
}
