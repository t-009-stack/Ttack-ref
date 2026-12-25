package ec;

import com.github.luben.zstd.BuildConfig;
import f2.h;
import org.maplibre.android.log.Logger;

/* compiled from: r8-map-id-abbbf522086e5d01ed55e1f4d5af55fb9e01d9cc1c682b94945e3b4ac5214201 */
/* loaded from: /content/uploads/extracted_apk/classes.dex */
public final class a implements b {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f3109c = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 4, 6, 6, 0, 0, 7, 7, 4, 4, 0, 0, 4, 4, 0, 0};

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3110a;

    /* renamed from: b, reason: collision with root package name */
    public int f3111b;

    public /* synthetic */ a(int i10) {
        this.f3110a = i10;
    }

    @Override // ec.b
    public final int a(byte[] bArr, int i10, int i11) {
        char c10;
        int i12;
        int i13;
        int i14;
        switch (this.f3110a) {
            case 0:
                char c11 = 16;
                int i15 = (i10 + i11) - 16;
                int i16 = i10;
                while (i16 <= i15) {
                    int i17 = f3109c[bArr[i16] & 31];
                    int i18 = 5;
                    int i19 = 0;
                    while (i19 < 3) {
                        if (((i17 >>> i19) & 1) == 0) {
                            c10 = c11;
                            i12 = i18;
                        } else {
                            int i20 = i18 >>> 3;
                            int i21 = i18 & 7;
                            c10 = c11;
                            long j7 = 0;
                            int i22 = 0;
                            while (i22 < 6) {
                                j7 |= (bArr[(i16 + i20) + i22] & 255) << (i22 * 8);
                                i22++;
                                i18 = i18;
                            }
                            i12 = i18;
                            long j9 = j7 >>> i21;
                            if (((j9 >>> 37) & 15) == 5 && ((j9 >>> 9) & 7) == 0) {
                                long j10 = (((((((int) (j9 >>> 36)) & 1) << 20) | ((int) ((j9 >>> 13) & 1048575))) << 4) - ((this.f3111b + i16) - i10)) >>> 4;
                                long j11 = ((((j9 & (-77309403137L)) | ((j10 & 1048575) << 13)) | ((j10 & 1048576) << c10)) << i21) | (((1 << i21) - 1) & j7);
                                for (int i23 = 0; i23 < 6; i23++) {
                                    bArr[i16 + i20 + i23] = (byte) (j11 >>> (i23 * 8));
                                }
                            }
                        }
                        i19++;
                        i18 = i12 + 41;
                        c11 = c10;
                    }
                    i16 += 16;
                }
                int i24 = i16 - i10;
                this.f3111b += i24;
                return i24;
            case BuildConfig.VERSION_CODE /* 1 */:
                int i25 = (i10 + i11) - 4;
                int i26 = i10;
                while (i26 <= i25) {
                    byte b10 = bArr[i26 + 3];
                    if ((b10 & 252) == 148) {
                        h.n0(bArr, i26, ((h.P(i26, bArr) + (-(((this.f3111b + i26) - i10) >>> 2))) & 67108863) | (-1811939328));
                    } else if ((b10 & 159) == 144) {
                        int P = h.P(i26, bArr);
                        int i27 = ((P >>> 29) & 3) | ((P >>> 3) & 2097148);
                        if (((i27 + 131072) & 1835008) == 0) {
                            int i28 = i27 + (-(((this.f3111b + i26) - i10) >>> 12));
                            h.n0(bArr, i26, (P & (-1879048161)) | ((i28 & 3) << 29) | ((262140 & i28) << 3) | ((-(i28 & 131072)) & 14680064));
                        }
                    }
                    i26 += 4;
                }
                int i29 = i26 - i10;
                this.f3111b += i29;
                return i29;
            case Logger.VERBOSE /* 2 */:
                int i30 = (i10 + i11) - 4;
                int i31 = i10;
                while (i31 <= i30) {
                    if ((bArr[i31 + 3] & 255) == 235) {
                        int i32 = i31 + 2;
                        int i33 = i31 + 1;
                        int i34 = (((((bArr[i32] & 255) << 16) | ((bArr[i33] & 255) << 8)) | (bArr[i31] & 255)) << 2) - ((this.f3111b + i31) - i10);
                        bArr[i32] = (byte) (i34 >>> 18);
                        bArr[i33] = (byte) (i34 >>> 10);
                        bArr[i31] = (byte) (i34 >>> 2);
                    }
                    i31 += 4;
                }
                int i35 = i31 - i10;
                this.f3111b += i35;
                return i35;
            case Logger.DEBUG /* 3 */:
                int i36 = (i10 + i11) - 4;
                int i37 = i10;
                while (i37 <= i36) {
                    int i38 = i37 + 1;
                    int i39 = bArr[i38];
                    if ((i39 & 248) == 240) {
                        int i40 = i37 + 3;
                        int i41 = bArr[i40];
                        if ((i41 & 248) == 248) {
                            int i42 = ((i39 & 7) << 19) | ((bArr[i37] & 255) << 11) | ((i41 & 7) << 8);
                            int i43 = i37 + 2;
                            int i44 = ((i42 | (bArr[i43] & 255)) << 1) - ((this.f3111b + i37) - i10);
                            bArr[i38] = (byte) (240 | ((i44 >>> 20) & 7));
                            bArr[i37] = (byte) (i44 >>> 12);
                            bArr[i40] = (byte) (((i44 >>> 9) & 7) | 248);
                            bArr[i43] = (byte) (i44 >>> 1);
                            i37 = i43;
                        }
                    }
                    i37 += 2;
                }
                int i45 = i37 - i10;
                this.f3111b += i45;
                return i45;
            case Logger.INFO /* 4 */:
                int i46 = (i10 + i11) - 4;
                int i47 = i10;
                while (i47 <= i46) {
                    if ((bArr[i47] & 252) == 72 && (bArr[i47 + 3] & 3) == 1) {
                        h.m0(bArr, i47, ((h.O(i47, bArr) + (-((this.f3111b + i47) - i10))) & 67108860) | 1207959553);
                    }
                    i47 += 4;
                }
                int i48 = i47 - i10;
                this.f3111b += i48;
                return i48;
            case 5:
                int i49 = (i10 + i11) - 8;
                int i50 = i10;
                while (i50 <= i49) {
                    int i51 = bArr[i50];
                    int i52 = i51 & 255;
                    if (i52 == 239) {
                        int i53 = i50 + 1;
                        int i54 = bArr[i53];
                        if ((i54 & 13) == 0) {
                            int i55 = i50 + 2;
                            int i56 = i50 + 3;
                            int i57 = ((((i54 & 240) << 13) | ((bArr[i55] & 255) << 9)) | ((bArr[i56] & 255) << 1)) - ((this.f3111b + i50) - i10);
                            bArr[i53] = (byte) ((i54 & 15) | ((i57 >>> 8) & 240));
                            bArr[i55] = (byte) (((i57 >>> 16) & 15) | ((i57 >>> 7) & 16) | ((i57 << 4) & 224));
                            bArr[i56] = (byte) (((i57 >>> 13) & 128) | ((i57 >>> 4) & 127));
                            i50 = i55;
                        }
                    } else if ((i51 & 127) == 23) {
                        int i58 = ((bArr[i50 + 1] & 255) << 8) | i52;
                        int i59 = i50 + 2;
                        int i60 = i58 | ((bArr[i59] & 255) << 16) | ((bArr[i50 + 3] & 255) << 24);
                        if ((i60 & 3712) != 0) {
                            i59 = i50 + 4;
                            int P2 = h.P(i59, bArr);
                            if ((((i60 << 8) ^ P2) & 1015811) == 3) {
                                i13 = (i60 & (-4096)) + (P2 >>> 20);
                                i14 = (P2 << 12) | 279;
                                h.n0(bArr, i50, i14);
                                h.n0(bArr, i50 + 4, i13);
                                i50 += 6;
                            }
                            i50 = i59;
                        } else {
                            int i61 = i60 >>> 27;
                            if (((i60 - 12544) & 16256) < (i61 & 29)) {
                                int O = h.O(i50 + 4, bArr) - ((this.f3111b + i50) - i10);
                                i13 = (i60 >>> 12) | (O << 20);
                                i14 = ((O + 2048) & (-4096)) | 23 | (i61 << 7);
                                h.n0(bArr, i50, i14);
                                h.n0(bArr, i50 + 4, i13);
                                i50 += 6;
                            }
                            i50 = i59;
                        }
                    }
                    i50 += 2;
                }
                int i62 = i50 - i10;
                this.f3111b += i62;
                return i62;
            default:
                int i63 = (i10 + i11) - 4;
                int i64 = i10;
                while (i64 <= i63) {
                    byte b11 = bArr[i64];
                    if ((b11 == 64 && (bArr[i64 + 1] & 192) == 0) || (b11 == Byte.MAX_VALUE && (bArr[i64 + 1] & 192) == 192)) {
                        h.m0(bArr, i64, ((((h.O(i64, bArr) + (-(((this.f3111b + i64) - i10) >>> 2))) << 9) >> 9) & 1073741823) | 1073741824);
                    }
                    i64 += 4;
                }
                int i65 = i64 - i10;
                this.f3111b += i65;
                return i65;
        }
    }
}
